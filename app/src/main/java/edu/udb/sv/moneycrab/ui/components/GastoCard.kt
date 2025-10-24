package edu.udb.sv.moneycrab.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import edu.udb.sv.moneycrab.model.Gastos
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun GastoCard(gasto: Gastos) {
    val formato = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(gasto.nombre, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(4.dp))
            Text("Categoría: ${gasto.categoria}")
            Text("Monto: $${String.format("%.2f", gasto.monto)}")
            Text("Fecha: ${formato.format(gasto.fecha.toDate())}")
        }
    }
}
