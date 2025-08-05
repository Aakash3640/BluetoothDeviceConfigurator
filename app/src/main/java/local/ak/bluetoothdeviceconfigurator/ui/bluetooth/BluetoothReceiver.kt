package local.ak.bluetoothdeviceconfigurator.ui.bluetooth

import android.bluetooth.BluetoothDevice
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import local.ak.bluetoothdeviceconfigurator.ui.nav.Screen

class BluetoothReceiver (private val onDeviceFound : (BluetoothDevice)-> Unit): BroadcastReceiver() {
    override fun onReceive(p0: Context?, p1: Intent?) {
        if(p1?.action == BluetoothDevice.ACTION_FOUND){
            val device : BluetoothDevice ? = p1.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
            device?.let{onDeviceFound(it)}
        }

    }


}


