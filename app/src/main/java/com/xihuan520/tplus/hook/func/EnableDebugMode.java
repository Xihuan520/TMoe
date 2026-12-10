package com.xihuan520.tplus.hook.func;

import com.xihuan520.tplus.base.annotation.FunctionHookEntry;
import com.xihuan520.tplus.hook.base.CommonDynamicHook;
import com.xihuan520.tplus.util.Initiator;
import com.xihuan520.tplus.util.Reflex;

@FunctionHookEntry
public class EnableDebugMode extends CommonDynamicHook {
    public static final EnableDebugMode INSTANCE = new EnableDebugMode();

    private EnableDebugMode() {
    }

    @Override
    public boolean initOnce() throws Exception {
        if (isEnabledByUser()) {
            updateValue(true);
        }
        return true;
    }

    @Override
    public void setEnabledByUser(boolean enabled) {
        super.setEnabledByUser(enabled);
        try {
            updateValue(enabled);
        } catch (NoSuchFieldException e) {
            loge(e);
        }
    }

    private void updateValue(boolean value) throws NoSuchFieldException {
        Reflex.setStaticObject(Initiator.load("org.telegram.messenger.BuildVars"), "DEBUG_VERSION", value);
        Reflex.setStaticObjectSilently(Initiator.load("org.telegram.messenger.BuildVars"), "DEBUG_PRIVATE_VERSION", value);
    }
}
