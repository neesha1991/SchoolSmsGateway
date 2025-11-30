package com.schoolsms

import fi.iki.elonen.NanoHTTPD
import android.content.Context
import java.net.URLDecoder
import android.telephony.SmsManager

class SmsHttpServer(port:Int,val ctx:Context):NanoHTTPD(port){
    override fun serve(session:IHTTPSession):Response{
        if(session.uri=="/send"){
            val p=session.parameters
            val to=p["to"]?.get(0)?:""
            val msg=URLDecoder.decode(p["message"]?.get(0)?:"","UTF-8")
            val sim=(p["sim"]?.get(0)?:"1").toInt()
            val sub=SimUtils.getSubscriptionIdForSlot(ctx,sim-1)
            val m= if(sub!=-1) SmsManager.getSmsManagerForSubscriptionId(sub) else SmsManager.getDefault()
            m.sendTextMessage(to,null,msg,null,null)
            return newFixedLengthResponse("SENT")
        }
        return newFixedLengthResponse("NOT FOUND")
    }
}
