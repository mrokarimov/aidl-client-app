package com.ozodbek.aidlclientapp.ipc

import android.content.*
import android.os.IBinder
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.ozodbek.aidlserverapp.IAppService

class AppServiceConnection(
    private val context: Context
) {

    var service by mutableStateOf<IAppService?>(null)
        private set

    private val connection = object : ServiceConnection {

        override fun onServiceConnected(name: ComponentName?, binder: IBinder?) {
            service = IAppService.Stub.asInterface(binder)
            service?.connect("ClientApp-001")
        }

        override fun onServiceDisconnected(name: ComponentName?) {
            service = null
        }
    }

    fun bind() {
        val intent = Intent("com.ozodbek.aidlserverapp.IAppService").apply {
            setPackage("com.ozodbek.aidlserverapp")
        }
        context.bindService(intent, connection, Context.BIND_AUTO_CREATE)
    }

    fun unbind() {
        context.unbindService(connection)
    }
}
