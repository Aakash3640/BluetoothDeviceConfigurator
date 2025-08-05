package local.ak.bluetoothdeviceconfigurator.ui.network


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class NetworkDevice(
    val name: String,
    val ip: String,
    val mac: String
)

val mockDevices = listOf(
    NetworkDevice("Phone", "192.168.0.101", "AA:BB:CC:DD:EE:01"),
    NetworkDevice("Laptop", "192.168.0.102", "AA:BB:CC:DD:EE:02"),
    NetworkDevice("Smart TV", "192.168.0.103", "AA:BB:CC:DD:EE:03"),
    NetworkDevice("Tablet", "192.168.0.104", "AA:BB:CC:DD:EE:04")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NetworkDevicesScreen(navController: NavController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Connected Devices") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            Text("Devices on Same WiFi Network", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(12.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(mockDevices) { device ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("Name: ${device.name}", style = MaterialTheme.typography.bodyLarge)
                            Text("IP: ${device.ip}", style = MaterialTheme.typography.bodyMedium)
                            Text("MAC: ${device.mac}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}
