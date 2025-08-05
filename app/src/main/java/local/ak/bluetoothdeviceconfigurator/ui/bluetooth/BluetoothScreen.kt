        package local.ak.bluetoothdeviceconfigurator.ui.bluetooth

        import android.Manifest
        import android.bluetooth.BluetoothAdapter
        import android.bluetooth.BluetoothDevice
        import android.content.BroadcastReceiver
        import android.content.Context
        import android.content.Intent
        import android.content.IntentFilter
        import android.content.pm.PackageManager
        import android.os.Build
        import android.widget.RadioButton
        import android.widget.Toast
        import androidx.activity.compose.rememberLauncherForActivityResult
        import androidx.activity.result.contract.ActivityResultContract
        import androidx.activity.result.contract.ActivityResultContracts
        import androidx.annotation.RequiresApi
        import androidx.compose.foundation.clickable
        import androidx.compose.foundation.layout.Column
        import androidx.compose.foundation.layout.Row
        import androidx.compose.foundation.layout.Spacer
        import androidx.compose.foundation.layout.fillMaxSize
        import androidx.compose.foundation.layout.fillMaxWidth
        import androidx.compose.foundation.layout.height
        import androidx.compose.foundation.layout.padding
        import androidx.compose.material3.Button
        import androidx.compose.material3.MaterialTheme
        import androidx.compose.material3.OutlinedTextField
        import androidx.compose.material3.RadioButton
        import androidx.compose.material3.RadioButtonDefaults
        import androidx.compose.material3.Scaffold
        import androidx.compose.material3.Text
        import androidx.compose.runtime.Composable
        import androidx.compose.runtime.DisposableEffect
        import androidx.compose.runtime.LaunchedEffect
        import androidx.compose.runtime.getValue
        import androidx.compose.runtime.mutableStateListOf
        import androidx.compose.runtime.mutableStateOf
        import androidx.compose.runtime.remember
        import androidx.compose.runtime.setValue
        import androidx.compose.ui.Alignment
        import androidx.compose.ui.Modifier

        import androidx.compose.ui.platform.LocalContext
        import androidx.compose.ui.text.input.PasswordVisualTransformation
        import androidx.compose.ui.unit.dp
        import androidx.core.content.ContextCompat
        import androidx.navigation.NavController
        import com.google.accompanist.permissions.ExperimentalPermissionsApi
        import local.ak.bluetoothdeviceconfigurator.ui.nav.Screen


        @RequiresApi(Build.VERSION_CODES.S)
        @OptIn(ExperimentalPermissionsApi::class)
        @Composable
        fun BluetoothScreen(navController: NavController) {

            val context = LocalContext.current
            val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

            var selectedDevice by remember { mutableStateOf("") }
            val foundDevices = remember { mutableStateListOf<BluetoothDevice>() }

            var ssid by remember { mutableStateOf("") }
            var password by remember { mutableStateOf("") }
            var ipAddress by remember { mutableStateOf("") }

            var permissionsGranted by remember { mutableStateOf(false) }

            if (!permissionsGranted) {
                RequestBluetoothPermissions {
                    permissionsGranted = true
                }
                return
            }

            // Register Receiver once
            val receiver = remember {
                object : BroadcastReceiver() {
                    override fun onReceive(context: Context?, intent: Intent?) {
                        when (intent?.action) {
                            BluetoothDevice.ACTION_FOUND -> {
                                val device: BluetoothDevice? =
                                    intent.getParcelableExtra(BluetoothDevice.EXTRA_DEVICE)
                                device?.let {
                                    if (!foundDevices.contains(it)) {
                                        foundDevices.add(it)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            DisposableEffect(Unit) {
                val filter = IntentFilter(BluetoothDevice.ACTION_FOUND)
                context.registerReceiver(receiver, filter)
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.BLUETOOTH_SCAN
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    bluetoothAdapter?.startDiscovery()
                }

                onDispose {
                    if (ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.BLUETOOTH_SCAN
                        ) == PackageManager.PERMISSION_GRANTED
                    ) {
                        bluetoothAdapter?.cancelDiscovery()
                    }
                    context.unregisterReceiver(receiver)
                }
            }
            Scaffold { paddingValues ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(paddingValues)
                        .padding(16.dp)
                ) {
                    Text("Available Bluetooth Devices", style = MaterialTheme.typography.titleLarge)
                    Spacer(Modifier.height(8.dp))

                    if(foundDevices.isEmpty()){
                        Text("Please turn on Bluetooth & Location")
                    } else{
                    foundDevices.forEach { device ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .clickable { selectedDevice = device.name ?: device.address }
                                .padding(8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = selectedDevice == (device.name ?: device.address),
                                onClick = { selectedDevice = device.name ?: device.address }
                            )
                            Text(
                                text = device.name ?: device.address ?: "Unknown",
                                modifier = Modifier.padding(start = 8.dp)
                            )
                        }
                    }}

                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        value = ssid,
                        onValueChange = { ssid = it },
                        label = { Text("WiFi SSID") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("WiFi Password") },
                        visualTransformation = PasswordVisualTransformation(),
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = ipAddress,
                        onValueChange = { ipAddress = it },
                        label = { Text("IP Address") },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(Modifier.height(16.dp))

                    Button(
                        onClick = {
                            if (selectedDevice.isNotEmpty() && ssid.isNotEmpty() && password.isNotEmpty() && ipAddress.isNotEmpty()) {
                                Toast.makeText(
                                    context,
                                    "Sent data to $selectedDevice\nSSID: $ssid\nIP: $ipAddress",
                                    Toast.LENGTH_LONG
                                ).show()
                            } else {
                                Toast.makeText(
                                    context,
                                    "Please fill all fields and select a device.",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Send Configuration")


                    }

                    Spacer(Modifier.height(20.dp))

                    Text("Device: $selectedDevice\n" +
                            "SSID: $ssid\n" +
                            "IP: $ipAddress\n" +
                            "Password: $password")

                    Spacer(Modifier.height(20.dp))

                    Button(onClick = { navController.navigate(Screen.NetworkDevices.route) }) {
                        Text("Scan WiFi Devices")
                    }
                }
            }
        }

        @RequiresApi(Build.VERSION_CODES.S)
        @Composable
        fun RequestBluetoothPermissions(onPermissionsGranted: () -> Unit) {
            val context = LocalContext.current
            val permissionLauncher = rememberLauncherForActivityResult(
                contract = ActivityResultContracts.RequestMultiplePermissions()
            ) { permissions ->
                if (permissions.values.all { it }) {
                    onPermissionsGranted()
                } else {
                    Toast.makeText(context, "Permissions required to scan devices", Toast.LENGTH_SHORT)
                        .show()
                }
            }

            LaunchedEffect(Unit) {
                val permissions = listOf(
                    android.Manifest.permission.BLUETOOTH_SCAN,
                    android.Manifest.permission.BLUETOOTH_CONNECT,
                    android.Manifest.permission.ACCESS_FINE_LOCATION
                )
                permissionLauncher.launch(permissions.toTypedArray())
            }
        }
