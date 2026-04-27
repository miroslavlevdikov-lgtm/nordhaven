package com.nordhaven.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.toArgb
import com.nordhaven.app.ui.composable.approot.AppRoot
import com.nordhaven.app.ui.theme.NRDHPrimary
import com.nordhaven.app.ui.theme.ProductAppNRDHTheme

class NRDHMainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(NRDHPrimary.toArgb()))
        setContent {
            ProductAppNRDHTheme {
                AppRoot()
            }
        }
    }
}