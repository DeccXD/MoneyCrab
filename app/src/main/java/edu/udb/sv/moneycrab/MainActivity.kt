package edu.udb.sv.moneycrab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.google.firebase.auth.FirebaseAuth
import edu.udb.sv.moneycrab.ui.screens.LoginScreen
import edu.udb.sv.moneycrab.ui.screens.RegisterScreen
import edu.udb.sv.moneycrab.ui.screens.HomeScreen
import edu.udb.sv.moneycrab.viewmodel.AuthViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val authViewModel: AuthViewModel = viewModel()

            val startDestination = if (FirebaseAuth.getInstance().currentUser != null) {
                "home"
            } else {
                "login"
            }

            Surface(color = MaterialTheme.colorScheme.background) {
                NavHost(navController = navController, startDestination = startDestination) {
                    composable("login") {
                        LoginScreen(navController, authViewModel)
                    }
                    composable("register") {
                        RegisterScreen(navController, authViewModel)
                    }
                    composable("home") {
                        HomeScreen(navController, authViewModel)
                    }
                }
            }
        }
    }
}
