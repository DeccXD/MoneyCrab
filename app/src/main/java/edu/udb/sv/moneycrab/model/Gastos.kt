package edu.udb.sv.moneycrab.model

import com.google.firebase.Timestamp

data class Gastos(
    val userId: String = "",
    val nombre: String = "",
    val monto: Double = 0.0,
    val categoria: String = "",
    val fecha: Timestamp = Timestamp.now()
)
