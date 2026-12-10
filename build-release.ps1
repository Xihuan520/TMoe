#requires -Version 5.1
<#
.SYNOPSIS
    一键打出 TPlus 的 Release 签名包。

.DESCRIPTION
    流程：检查/生成 keystore → 调 Gradle 编译 assembleRelease → 把签名好的 APK 拷到 dist/ 目录。

.EXAMPLE
    .\build-release.ps1
    .\build-release.ps1 -KeystorePath D:\keys\tmoe.jks -StorePassword 你的密码 -KeyAlias tmoe

.NOTES
    生成后的 keystore 请务必备份：换签名的包无法覆盖安装，只能卸载重装。
#>
[CmdletBinding()]
param(
    [string]$KeystorePath = (Join-Path $PSScriptRoot '.signing\tmoe-release.jks'),
    [string]$StorePassword = 'tmoe-xihuan-2026',
    [string]$KeyAlias = 'tmoe',
    [string]$KeyPassword,
    [switch]$SkipBuild
)

$ErrorActionPreference = 'Stop'
$root = $PSScriptRoot

function Get-ProjectVersion {
    $versionsFile = Join-Path $root 'build-logic\convention\src\main\kotlin\Versions.kt'
    $m = Select-String -Path $versionsFile -Pattern 'versionName\s*=\s*"([^"]+)"'
    if ($m) { return $m.Matches[0].Groups[1].Value }
    return 'dev'
}

# 1. 准备 keystore
if (-not (Test-Path -LiteralPath $KeystorePath)) {
    Write-Host "[1/4] keystore 不存在，正在生成：$KeystorePath"
    $dir = Split-Path -Parent $KeystorePath
    if ($dir -and -not (Test-Path -LiteralPath $dir)) { New-Item -ItemType Directory -Force -Path $dir | Out-Null }
    $jksPass = $StorePassword
    & keytool -genkeypair -v `
        -keystore $KeystorePath `
        -alias $KeyAlias `
        -keyalg RSA -keysize 2048 -validity 36500 `
        -storepass $jksPass -keypass $jksPass `
        -dname "CN=Xihuan520, OU=TPlus, O=Xihuan520, C=CN" 2>&1 | Out-Null
    if ($LASTEXITCODE -ne 0) { throw "keytool 生成 keystore 失败，请确认 JDK 已在 PATH 中。" }
} else {
    Write-Host "[1/4] 复用已有 keystore：$KeystorePath"
}

$KeystorePath = (Resolve-Path -LiteralPath $KeystorePath).Path
if ([string]::IsNullOrEmpty($KeyPassword)) { $KeyPassword = $StorePassword }

# 2. 环境变量（app/build.gradle.kts 检测到 KEYSTORE_PATH 才会启用 release 签名）
$env:KEYSTORE_PATH = $KeystorePath
$env:KEYSTORE_PASSWORD = $StorePassword
$env:KEY_ALIAS = $KeyAlias
$env:KEY_PASSWORD = $KeyPassword

$version = Get-ProjectVersion
Write-Host "[2/4] 项目版本：$version"

# 3. 编译
if (-not $SkipBuild) {
    Write-Host '[3/4] 开始编译 release ...'
    Push-Location $root
    try {
        & (Join-Path $root 'gradlew.bat') --console=plain :app:assembleRelease
        if ($LASTEXITCODE -ne 0) { throw "Gradle 编译失败（exit $LASTEXITCODE）" }
    } finally {
        Pop-Location
    }
} else {
    Write-Host '[3/4] -SkipBuild：跳过编译，直接收集产物'
}

# 4. 收集产物
$apk = Join-Path $root 'app\build\outputs\apk\release\app-release.apk'
if (-not (Test-Path -LiteralPath $apk)) { throw "未找到 release APK：$apk" }

$dist = Join-Path $root 'dist'
if (-not (Test-Path -LiteralPath $dist)) { New-Item -ItemType Directory -Force -Path $dist | Out-Null }
$target = Join-Path $dist ("TPlus-v{0}.apk" -f $version)
Copy-Item -LiteralPath $apk -Destination $target -Force

$size = '{0:N1} MB' -f ((Get-Item -LiteralPath $target).Length / 1MB)
Write-Host "[4/4] 完成：$target ($size)"
Write-Host "      签名：$KeyAlias @ $KeystorePath"