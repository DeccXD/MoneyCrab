package edu.udb.sv.moneycrab.viewmodel

import androidx.lifecycle.ViewModel
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import edu.udb.sv.moneycrab.model.Gastos
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class HomeViewModel : ViewModel() {

    private val db = FirebaseFirestore.getInstance()
    private val auth = FirebaseAuth.getInstance()

    private val _expenses = MutableStateFlow<List<Gastos>>(emptyList())
    val expenses: StateFlow<List<Gastos>> get() = _expenses

    init {
        loadExpenses()
    }

    fun loadExpenses() {
        val user = auth.currentUser ?: return
        db.collection("gastos")
            .whereEqualTo("userId", user.uid)
            .addSnapshotListener { snapshot, e ->
                if (e != null) return@addSnapshotListener
                val list = snapshot?.documents?.mapNotNull {
                    it.toObject(Gastos::class.java)
                } ?: emptyList()
                _expenses.value = list
            }
    }

    // Nuevo gasto
    fun addExpense(
        nombre: String,
        monto: Double,
        categoria: String,
        onResult: (Boolean, String?) -> Unit
    ) {
        val user = auth.currentUser ?: return

        val gasto = hashMapOf(
            "userId" to user.uid,
            "nombre" to nombre,
            "monto" to monto,
            "categoria" to categoria
        )

        db.collection("gastos")
            .add(gasto)
            .addOnSuccessListener { onResult(true, null) }
            .addOnFailureListener { e -> onResult(false, e.message) }
    }

    // Calcular el total
    fun getTotal(): Double {
        return _expenses.value.sumOf { it.monto }
    }
    fun clearAllGastos() {
        val user = auth.currentUser ?: return
        db.collection("gastos")
            .whereEqualTo("userId", user.uid)
            .get()
            .addOnSuccessListener { snapshot ->
                for (doc in snapshot.documents) {
                    db.collection("gastos").document(doc.id).delete()
                }
                _expenses.value = emptyList()
            }
    }

}
