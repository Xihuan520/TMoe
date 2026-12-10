package com.xihuan520.tplus.base;

import android.app.Application;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import com.xihuan520.tplus.hook.func.DatabaseCorruptionWarning;
import com.xihuan520.tplus.lifecycle.Parasitics;
import com.xihuan520.tplus.rtti.ProxyFragmentRttiHandler;
import com.xihuan520.tplus.rtti.deobf.ClassLocator;
import com.xihuan520.tplus.util.HostInfo;
import com.xihuan520.tplus.util.Initiator;
import com.xihuan520.tplus.util.MultiProcess;
import com.xihuan520.tplus.util.Utils;

public class MainStartInit {
    public static final MainStartInit INSTANCE = new MainStartInit();

    private MainStartInit() {
    }

    private boolean mPreInitialized = false;
    private boolean mPostInitialized = false;

    public void initForPreStartup() {
        if (mPreInitialized) {
            return;
        }
        // init early hooks
        DynamicHookInit.allowEarlyInit(DatabaseCorruptionWarning.INSTANCE);
        mPreInitialized = true;
    }

    public void initForPostStartup() {
        if (mPostInitialized) {
            return;
        }
        Application app = HostInfo.getApplication();
        if (MultiProcess.isMainProcess()) {
            // init for proxy fragment
            findHostBaseFragmentAndInitForProxy();
            // init lifecycle and resource injection
            Parasitics.injectModuleResources(app.getApplicationContext().getResources());
            Parasitics.initForStubActivity(app);
            // init functional hooks
            DynamicHookInit.loadHooks();
        }
        mPostInitialized = true;
        // auxiliary init
        initForClassLocator();
    }

    private static void findHostBaseFragmentAndInitForProxy() {
        // find host base fragment
        Class<?> kBaseFragment = Initiator.load("org.telegram.ui.ActionBar.BaseFragment");
        if (kBaseFragment == null) {
            StringBuilder triedWays = new StringBuilder();
            // maybe obfuscated
            Class<?> kAppBarLayout = Initiator.load("org.telegram.ui.ActionBar.ActionBarLayout");
            if (kAppBarLayout == null) {
                triedWays.append("can not find class ActionBarLayout");
            } else {
                try {
                    Field newFragment = kAppBarLayout.getDeclaredField("newFragment");
                    kBaseFragment = newFragment.getType();
                } catch (NoSuchFieldException e) {
                    triedWays.append("can not find field ActionBarLayout.newFragment; ");
                }
                if (kBaseFragment == null) {
                    try {
                        Method getLastFragment = kAppBarLayout.getDeclaredMethod("getLastFragment");
                        kBaseFragment = getLastFragment.getReturnType();
                    } catch (NoSuchMethodException e) {
                        triedWays.append("can not find method ActionBarLayout.getLastFragment.");
                    }
                }
            }
            if (kBaseFragment == null) {
                throw new RuntimeException("kBaseFragment is null, tried: " + triedWays);
            }
        }
        // init for proxy
        try {
            ProxyFragmentRttiHandler.initProxyFragmentClass(kBaseFragment);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }

    private static void initForClassLocator() {
        Class<?> kTheme = ClassLocator.getThemeClass();
        if (kTheme == null) {
            Utils.loge("can not find class Theme");
            // maybe obfuscated
            Utils.async(() -> {
                Class<?> k = ClassLocator.findThemeClass();
                if (k != null) {
                    Utils.logd("find class Theme: " + k.getName());
                } else {
                    Utils.loge("can not find class Theme");
                }
            });
        }
    }
}
