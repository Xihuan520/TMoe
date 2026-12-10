package com.xihuan520.tplus.hook.func

import com.xihuan520.tplus.base.annotation.FunctionHookEntry
import com.xihuan520.tplus.hook.base.CommonDynamicHook
import com.github.kyuubiran.ezxhelper.utils.findMethod
import com.github.kyuubiran.ezxhelper.utils.hookReturnConstant
import com.github.kyuubiran.ezxhelper.utils.loadClass
import com.github.kyuubiran.ezxhelper.utils.tryOrLogFalse

@FunctionHookEntry
object FuckTrackingHook : CommonDynamicHook() {
    override fun initOnce(): Boolean = tryOrLogFalse {
        if (!isEnabled) return@tryOrLogFalse

        findMethod(loadClass("org.telegram.ui.ChatActivity")) {
            name == "logSponsoredClicked"
        }.hookReturnConstant(null)
    }
}
