package com.blackhito.todogrokhotov

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.blackhito.ui.navigation.TodoNavigation
import com.blackhito.ui.theme.ToDoGrokhotovTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ToDoGrokhotovTheme {
                TodoNavigation()
            }
        }
    }
}
