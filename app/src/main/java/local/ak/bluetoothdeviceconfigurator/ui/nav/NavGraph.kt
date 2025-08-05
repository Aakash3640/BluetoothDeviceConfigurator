package local.ak.bluetoothdeviceconfigurator.ui.nav

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.compiler.plugins.kotlin.EmptyFunctionMetrics.composable
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import local.ak.bluetoothdeviceconfigurator.ui.bluetooth.BluetoothScreen
import local.ak.bluetoothdeviceconfigurator.ui.login.LoginScreen
import local.ak.bluetoothdeviceconfigurator.ui.network.NetworkDevicesScreen


sealed class Screen(val route : String){
    object Login : Screen("Login")
    object Bluetooth : Screen("Bluetooth")
    object NetworkDevices : Screen("network_devices")
}


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun NavGraph(navController: NavHostController = rememberNavController()) {
    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {
        composable(route = Screen.Login.route) {
            LoginScreen(navController)
        }

        composable(route = Screen.Bluetooth.route) {
            BluetoothScreen(navController)
        }
        composable(route = Screen.NetworkDevices.route) {
            NetworkDevicesScreen(navController)
        }
    }
}
