package com.ogen.moodtracker

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.ogen.moodtracker.ads.AdBanner
import com.ogen.moodtracker.ui.MoodNavGraph
import com.ogen.moodtracker.ui.MoodBottomBar
import com.ogen.moodtracker.ui.theme.MoodTrackerTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoodTrackerTheme {
                MoodTrackerRoot()
            }
        }
    }
}

@Composable
private fun MoodTrackerRoot() {
    val navController = rememberNavController()
    Scaffold(
        bottomBar = {
            Column {
                MoodBottomBar(navController = navController)
                AdBanner()
            }
        },
        modifier = Modifier.fillMaxSize()
    ) { padding ->
        MoodNavGraph(navController = navController, modifier = Modifier.padding(padding))
    }
}
