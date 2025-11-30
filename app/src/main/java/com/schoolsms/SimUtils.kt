package com.schoolsms
import android.content.Context
import android.telephony.SubscriptionManager

object SimUtils{
    fun getSubscriptionIdForSlot(ctx:Context,slot:Int):Int{
        try {
            val sm = ctx.getSystemService(SubscriptionManager::class.java)
            val list = sm.activeSubscriptionInfoList ?: return -1
            for (s in list) if (s.simSlotIndex == slot) return s.subscriptionId
        } catch (e: Exception) { }
        return -1
    }
}
