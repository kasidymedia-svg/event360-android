package com.event360

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import com.event360.ui.AppNavGraph
import com.event360.ui.theme.Event360Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Event360Theme {
                Event360App()
            }
        }
    }
}

@Composable
fun Event360App() {
    val navController = rememberNavController()

    Surface {
        AppNavGraph(navController = navController)
    }
}
