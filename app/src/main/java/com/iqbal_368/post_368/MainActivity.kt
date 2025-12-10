package com.iqbal_368.post_368

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.iqbal_368.post_368.ui.screen.TaskScreen
import com.iqbal_368.post_368.ui.theme.MyTasksTheme
import com.iqbal_368.post_368.viewmodel.TaskViewModel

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