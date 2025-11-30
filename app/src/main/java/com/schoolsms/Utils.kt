package com.schoolsms
import android.content.Context
import android.net.wifi.WifiManager
import android.text.format.Formatter

object Utils{
    fun getLocalIpAddress(ctx:Context):String{
        val wm=ctx.getSystemService(Context.WIFI_SERVICE) as WifiManager
        return Formatter.formatIpAddress(wm.connectionInfo.ipAddress)
    }
}
