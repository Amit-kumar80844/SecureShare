package com.example.nearbyfilesharing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.nearbyfilesharing.presentation.practice.PracticeScreen
import com.example.nearbyfilesharing.ui.theme.NearbyFileSharingTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NearbyFileSharingTheme {
                PracticeScreen()
            }
        }
    }
}

