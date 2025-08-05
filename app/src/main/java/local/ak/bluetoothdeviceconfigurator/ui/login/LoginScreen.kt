package local.ak.bluetoothdeviceconfigurator.ui.login

import android.widget.Space
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import local.ak.bluetoothdeviceconfigurator.ui.nav.Screen

@Preview
@Composable
fun PreLoginScreen(){

    LoginScreen(navController = NavController(LocalContext.current))
}


@Composable
fun LoginScreen(navController: NavController){

    var username by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("")}
    var error by remember { mutableStateOf<String?>(null) }


    Column (
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text("Login Screen", style = MaterialTheme.typography.headlineLarge)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = username,
            onValueChange = {username = it},
            label = { Text("Username")},
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(15.dp))

        OutlinedTextField(
            value = password,
            onValueChange = {password = it},
            label = { Text("Password")},
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )

        if (error != null) {
            Spacer(modifier = Modifier.height(15.dp))
            Text(error?:"", color = Color.Red)

        }

        Spacer(modifier = Modifier.height(24.dp))


        Button(
            onClick = {
                if(username.isBlank() || password.isBlank()){
                    error = "Username & Password can't be empty"
                }
                else{
                    error = null
                    navController.navigate(Screen.Bluetooth.route)
                }
            },


        ) {
            Text("Login")
        }
    }
}