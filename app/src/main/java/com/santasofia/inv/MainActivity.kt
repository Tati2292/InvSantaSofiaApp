package com.santasofia.inv

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize   // <- ESTE IMPORT
import androidx.compose.material3.MaterialTheme       // Material3
import androidx.compose.material3.Surface             // Material3
import androidx.compose.ui.Modifier
import com.santasofia.inv.navigation.AppNavHost
import com.santasofia.inv.ui.theme.InvSantaSofiaAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            InvSantaSofiaAppTheme {                                // aplica tu tema 1 sola vez
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavHost()                                    // sin parámetros
                }
            }
        }
    }
}
