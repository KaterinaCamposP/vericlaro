package com.example.vericlaro

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.vericlaro.ui.theme.VeriClaroTheme
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        var firebaseStatus = "Probando Firebase..."

        val db = FirebaseFirestore.getInstance()
        val test = hashMapOf(
            "mensaje" to "Hola Firebase!",
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("prueba")
            .add(test)
            .addOnSuccessListener { documentReference ->
                Log.d("Firebase", "✅ Documento agregado con ID: ${documentReference.id}")
                firebaseStatus = "✅ Firebase CONECTADO - ID: ${documentReference.id}"
            }
            .addOnFailureListener { e ->
                Log.w("Firebase", "❌ Error agregando documento", e)
                firebaseStatus = "❌ Firebase ERROR: ${e.message}"
            }

        setContent {
            VeriClaroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = firebaseStatus, // ← Muestra el estado
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    VeriClaroTheme {
        Greeting("Android")
    }
}