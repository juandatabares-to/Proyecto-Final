package com.example.spaceshooter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import com.example.spaceshooter.ui.GameViewModel
import com.example.spaceshooter.ui.SpaceShooterApp
import com.example.spaceshooter.ui.theme.SpaceShooterTheme

/** Punto de entrada: inicia la app con Jetpack Compose y avisa los cambios de ciclo de vida. */
class MainActivity : ComponentActivity() {

    private val viewModel: GameViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpaceShooterTheme {
                SpaceShooterApp(viewModel)
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.onAppResumed()
    }

    override fun onPause() {
        viewModel.onAppPaused()
        super.onPause()
    }
}
