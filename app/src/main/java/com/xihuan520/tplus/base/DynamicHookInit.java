package com.xihuan520.tplus.base;

import java.util.List;

import com.xihuan520.tplus.hook.base.DynamicHook;
import com.xihuan520.tplus.hook.core.Initializable;
import com.xihuan520.tplus.hook.core.InvalidationHook;
import com.xihuan520.tplus.hook.core.ProfileActivityRowHook;
import com.xihuan520.tplus.hook.core.SettingEntryHook;
import com.xihuan520.tplus.hook.func.HideUserAvatar;
import com.xihuan520.tplus.util.Utils;

/**
 * @author cinit
 */
public class DynamicHookInit {

    public static void loadHooks() {
        initializeCoreHooks();
        initializeFunctionHooks();
    }

    private static void initializeCoreHooks() {
        Initializable[] coreHooks = new Initializable[]{
                InvalidationHook.INSTANCE,
                ProfileActivityRowHook.INSTANCE,
                SettingEntryHook.INSTANCE,
                HideUserAvatar.INSTANCE
        };
        for (Initializable hook : coreHooks) {
            try {
                if (!hook.initialize()) {
                    Utils.loge("initialize failed: " + hook.getClass().getName());
                }
            } catch (Exception | LinkageError e) {
                Utils.loge(e);
            }
        }
    }

    private static DynamicHook[] sAllFunctionHooks = null;

    public static DynamicHook[] queryAllFunctionHooks() {
        if (sAllFunctionHooks == null) {
            sAllFunctionHooks = com.xihuan520.tplus.gen.AnnotatedFunctionHookEntryList.getAnnotatedFunctionHookEntryList();
        }
        return sAllFunctionHooks;
    }

    private static void initializeFunctionHooks() {
        DynamicHook[] hooks = queryAllFunctionHooks();
        for (DynamicHook hook : hooks) {
            try {
                if (hook.isAvailable() && hook.isEnabledByUser()
                        && !hook.isPreparationRequired() && !hook.isInitialized()) {
                    // initialize hook
                    if (!hook.initialize()) {
                        Utils.logw("initialize failed: " + hook.getClass().getName());
                        List<Throwable> errors = hook.getErrors();
                        if (errors != null && !errors.isEmpty()) {
                            for (Throwable error : errors) {
                                Utils.loge(error);
                            }
                        }
                    }
                }
            } catch (Exception | LinkageError e) {
                Utils.loge(e);
            }
        }
    }

    public static void allowEarlyInit(DynamicHook hook) {
        try {
            if (hook.isAvailable() && hook.isEnabledByUser()
                    && !hook.isPreparationRequired() && !hook.isInitialized()) {
                // initialize hook
                if (!hook.initialize()) {
                    Utils.logw("initialize failed: " + hook.getClass().getName());
                    List<Throwable> errors = hook.getErrors();
                    if (errors != null && !errors.isEmpty()) {
                        for (Throwable error : errors) {
                            Utils.loge(error);
                        }
                    }
                }
            }
        } catch (Exception | LinkageError e) {
            Utils.loge(e);
        }
    }
}
