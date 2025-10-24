package edu.udb.sv.moneycrab.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import edu.udb.sv.moneycrab.R
import edu.udb.sv.moneycrab.ui.components.AddGastoDialog
import edu.udb.sv.moneycrab.ui.components.GastoCard
import edu.udb.sv.moneycrab.viewmodel.AuthViewModel
import edu.udb.sv.moneycrab.viewmodel.HomeViewModel

@Composable
fun HomeScreen(
    navController: NavController,
    authViewModel: AuthViewModel,
    homeViewModel: HomeViewModel = viewModel()
) {
    val gastos by homeViewModel.expenses.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    val total = homeViewModel.getTotal()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF5E1)) // 🌕 Fondo amarillo suave
            .padding(16.dp)
    ) {

        Button(
            onClick = {
                authViewModel.logout()
                navController.navigate("login") {
                    popUpTo("home") { inclusive = true }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF55422)),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .height(36.dp)
        ) {
            Text("Cerrar", color = Color.White, style = MaterialTheme.typography.labelSmall)
        }


        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center)
                .padding(top = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo
            Image(
                painter = painterResource(id = R.drawable.logomoneycrab),
                contentDescription = "Logo MoneyCrab",
                modifier = Modifier.size(120.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))


            Text(
                text = "MoneyCrab",
                style = MaterialTheme.typography.headlineSmall,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            //Total
            Text(
                text = "Total de gastos:",
                style = MaterialTheme.typography.titleLarge,
                color = Color.Black
            )
            Text(
                text = "$${String.format("%.2f", total)}",
                style = MaterialTheme.typography.headlineMedium,
                color = Color(0xFFF55422),
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))


            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = { showDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF55422)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Agregar Gasto", color = Color.White)
                }

                Button(
                    onClick = { homeViewModel.clearAllGastos() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF888888)),
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Limpiar", color = Color.White)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Lista
            Text("Historial de gastos", style = MaterialTheme.typography.titleMedium, color = Color.Black)
            Spacer(modifier = Modifier.height(8.dp))

            if (gastos.isEmpty()) {
                Text("No hay gastos registrados aún.", color = Color.DarkGray)
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize()) {
                    items(gastos) { gasto ->
                        GastoCard(gasto = gasto)
                    }
                }
            }
        }
    }

    // Agregar nuevo gasto
    if (showDialog) {
        AddGastoDialog(
            onDismiss = { showDialog = false },
            onSave = { nombre, monto, categoria ->
                homeViewModel.addExpense(nombre, monto, categoria) { success, _ ->
                    if (success) showDialog = false
                }
            }
        )
    }
}
