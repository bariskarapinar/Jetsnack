package com.myapp.jetsnack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.myapp.jetsnack.ui.JetsnackApp

/**
 * Main activity for the Jetsnack application.
 *
 * Serves as the single-activity entry point of the app, initializing edge-to-edge layout display
 * and rendering the root Jetpack Compose tree via [JetsnackApp].
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Enables edge-to-edge drawing so app content extends behind status and navigation bars
        enableEdgeToEdge()
        
        // Set the root Jetpack Compose composition
        setContent {
            JetsnackApp()
        }
    }
}

