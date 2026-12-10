package com.xihuan520.tplus.hook.func

import com.xihuan520.tplus.base.annotation.FunctionHookEntry
import com.xihuan520.tplus.hook.base.CommonDynamicHook
import com.xihuan520.tplus.util.HookUtils
import com.xihuan520.tplus.util.Initiator

@FunctionHookEntry
object TgnetLogControlStartupApplyHelper : CommonDynamicHook() {

    override fun initOnce(): Boolean {
        TgnetLogController.setupClientLogPreferenceForStartup()
        val method = Initiator.loadClass("org.telegram.messenger.FileLog").getDeclaredMethod("getNetworkLogPath")
        HookUtils.hookBeforeIfEnabled(this, method) { param ->
            param.result = ""
        }
        return true
    }

}
