package com.iqbal_368.post_368.ui.screen

import TaskCard
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.iqbal_368.post_368.ui.components.*
import com.iqbal_368.post_368.ui.theme.*
import com.iqbal_368.post_368.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.tasks.collectAsState()
    val showAdd by viewModel.showAddDialog.collectAsState()
    val showEdit by viewModel.showEditDialog.collectAsState()
    val selectedTask by viewModel.selectedTask.collectAsState()
    val showSnackbar by viewModel.showDeleteSnackbar.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BackgroundGray)
                .padding(24.dp)
        ) {
            Text("My Tasks", fontSize = 32.sp, fontWeight = FontWeight.Bold)
            Text("HARI INI", fontSize = 13.sp, color = Color.Gray, modifier = Modifier.padding(top = 4.dp))

            Spacer(Modifier.height(32.dp))

            if (tasks.isEmpty()) {
                EmptyState()
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(tasks) { task ->
                        TaskCard(
                            task = task,
                            onClick = { viewModel.showEdit(task) },
                            onCheckedChange = { viewModel.toggle(task.id) },
                            onDelete = { viewModel.delete(task.id) }
                        )
                    }
                }
            }
        }

        // FAB
        FloatingActionButton(
            onClick = { viewModel.showAdd() },
            containerColor = PrimaryPurple,
            shape = CircleShape,
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(24.dp)
                .size(60.dp)
        ) {
            Icon(Icons.Default.Add, contentDescription = null, tint = Color.White)
        }

        // Snackbar
        if (showSnackbar) {
            Snackbar(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(24.dp),
                containerColor = SuccessGreen,
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CheckCircle, null, tint = Color.White)
                    Spacer(Modifier.width(12.dp))
                    Text("Tugas dihapus", color = Color.White, fontWeight = FontWeight.Medium)
                }
            }
        }
    }

    if (showAdd) {
        TaskDialog(
            title = "Tambah Tugas Baru",
            task = null,
            onDismiss = { viewModel.hideAdd() },
            onSave = {
                viewModel.addTask(it.title, it.description, it.deadline)
                viewModel.hideAdd()
            }
        )
    }

    if (showEdit && selectedTask != null) {
        TaskDialog(
            title = "Edit Tugas",
            task = selectedTask,
            onDismiss = { viewModel.hideEdit() },
            onSave = {
                viewModel.updateTask(it)
                viewModel.hideEdit()
            }
        )
    }
}