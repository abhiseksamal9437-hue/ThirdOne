package com.example.feederwatch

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
import com.example.feederwatch.ui.theme.FeederwatchTheme
import com.google.firebase.FirebaseApp
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ Initialize Firebase
        FirebaseApp.initializeApp(this)
        Log.d("FirebaseInit", "✅ Firebase initialized successfully")

        // ✅ Quick Firestore test
        val db = FirebaseFirestore.getInstance()
        val testDoc = hashMapOf("hello" to "world")

        db.collection("test")
            .add(testDoc)
            .addOnSuccessListener { docRef ->
                Log.d("FirestoreTest", "Document written with ID: ${docRef.id}")
            }
            .addOnFailureListener { e ->
                Log.e("FirestoreTest", "Error adding document", e)
            }

        enableEdgeToEdge()
        setContent {
            FeederwatchTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Android",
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
    FeederwatchTheme {
        Greeting("Android")
    }
}
