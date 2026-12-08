package com.example.beacon

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.beacon.ui.theme.BeaconTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BeaconTheme {
                // TODO(T1.1): replace with navigation host (see docs/14-screens.md)
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Beacon", style = MaterialTheme.typography.headlineLarge)
                }
            }
        }
    }
}
