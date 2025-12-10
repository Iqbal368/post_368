package com.example.mytasks

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mytasks.ui.screen.TaskScreen
import com.example.mytasks.ui.theme.MyTasksTheme
import com.example.mytasks.Model.TaskViewModel

/**
 * Activity utama aplikasi
 * Entry point aplikasi
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyTasksTheme {
                val viewModel: TaskViewModel = viewModel()
                TaskScreen(viewModel = viewModel)
            }
        }
    }
}