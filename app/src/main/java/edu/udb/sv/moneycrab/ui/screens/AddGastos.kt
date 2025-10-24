package edu.udb.sv.moneycrab.ui.screens

import android.app.DatePickerDialog
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.google.firebase.Timestamp
import java.util.Calendar
import java.util.Locale
import androidx.compose.ui.text.input.KeyboardType


@Composable
fun AddExpenseDialog(
    onDismiss: () -> Unit,
    onSave: (nombre: String, monto: Double, categoria: String, fecha: Timestamp) -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var montoText by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("") }
    var fechaMs by remember { mutableStateOf(System.currentTimeMillis()) }

    val context = LocalContext.current
    val cal = Calendar.getInstance()

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Agregar Gasto") },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                OutlinedTextField(
                    value = nombre,
                    onValueChange = { nombre = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = montoText,
                    onValueChange = { montoText = it },
                    label = { Text("Monto") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)

                )
                Spacer(Modifier.height(8.dp))
                OutlinedTextField(
                    value = categoria,
                    onValueChange = { categoria = it },
                    label = { Text("Categoría") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(8.dp))
                Button(onClick = {
                    val dpd = DatePickerDialog(
                        context,
                        { _, year, month, dayOfMonth ->
                            cal.set(year, month, dayOfMonth)
                            fechaMs = cal.timeInMillis
                        },
                        cal.get(Calendar.YEAR),
                        cal.get(Calendar.MONTH),
                        cal.get(Calendar.DAY_OF_MONTH)
                    )
                    dpd.show()
                }) {
                    Text("Seleccionar fecha")
                }
                Spacer(Modifier.height(4.dp))
                val sdf = java.text.SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                Text("Fecha seleccionada: ${sdf.format(java.util.Date(fechaMs))}")
            }
        },
        confirmButton = {
            Button(onClick = {
                val monto = montoText.toDoubleOrNull() ?: -1.0
                if (nombre.isBlank()) {

                    return@Button
                }
                if (monto <= 0.0) {

                    return@Button
                }
                onSave(nombre.trim(), monto, categoria.trim(), Timestamp(java.util.Date(fechaMs)))
            }) {
                Text("Guardar")
            }
        },
        dismissButton = {
            Button(onClick = onDismiss) { Text("Cancelar") }
        }
    )
}
