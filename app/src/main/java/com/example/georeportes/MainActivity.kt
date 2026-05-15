package com.example.georeportes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.georeportes.ui.navigation.AppNavigation
import com.example.georeportes.ui.theme.GeoReportesAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeoReportesAppTheme {
                AppNavigation()
            }
        }
    }
}
