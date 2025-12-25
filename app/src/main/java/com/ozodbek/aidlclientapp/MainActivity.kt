package com.ozodbek.aidlclientapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ozodbek.aidlclientapp.ipc.AppServiceConnection

class MainActivity : ComponentActivity() {

    private lateinit var serviceConnection: AppServiceConnection

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        serviceConnection = AppServiceConnection(this)

        setContent {
            ClientScreen(serviceConnection)
        }
    }

    override fun onStart() {
        super.onStart()
        serviceConnection.bind()
    }

    override fun onStop() {
        super.onStop()
        serviceConnection.unbind()
    }
}
