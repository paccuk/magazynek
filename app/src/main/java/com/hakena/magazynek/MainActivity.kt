package com.hakena.magazynek

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import com.hakena.magazynek.ui.theme.MagazynekTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompositionLocalProvider(
                LocalTimeZone provides currentTimeZone,
            ) {
                MagazynekTheme {
                    MagazynekApp()
                }
            }
        }
    }
}

