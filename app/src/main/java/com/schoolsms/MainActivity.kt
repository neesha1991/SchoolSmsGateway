package com.schoolsms

import android.Manifest
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import android.widget.Toast

class MainActivity: AppCompatActivity() {
    private lateinit var server: SmsHttpServer
    private val perms = arrayOf(Manifest.permission.SEND_SMS, Manifest.permission.READ_PHONE_STATE)

    private val req = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()){
        startSrv()
    }

    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        setContentView(R.layout.activity_main)
        val btnStart = findViewById<Button>(R.id.btnStart)
        val btnStop = findViewById<Button>(R.id.btnStop)
        val info = findViewById<TextView>(R.id.txtInfo)

        btnStart.setOnClickListener{
            req.launch(perms)
        }
        btnStop.setOnClickListener{
            try {
                server.stop()
                info.text = "Server stopped"
            } catch (e: Exception) {
                Toast.makeText(this, "Server not running", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun startSrv(){
        server = SmsHttpServer(8080,this)
        server.start()
        findViewById<TextView>(R.id.txtInfo).text="Server: "+Utils.getLocalIpAddress(this)+":8080"
    }
}
