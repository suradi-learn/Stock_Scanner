package com.suradi.stockscanner

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.suradi.stockscanner.ui.screen.HomeScreen
import com.suradi.stockscanner.ui.theme.StockScannerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            StockScannerTheme {
                HomeScreen()
                }
            }
        }
    }
