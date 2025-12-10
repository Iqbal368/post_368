package com.iqbal_368.post_368.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.iqbal_368.post_368.Model.Task
import com.iqbal_368.post_368.Repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {
    private val repo = TaskRepository()

    val tasks = repo.tasks

    private val _showAddDialog = MutableStateFlow(false)
    val showAddDialog: StateFlow<Boolean> = _showAddDialog.asStateFlow()

    private val _showEditDialog = MutableStateFlow(false)
    val showEditDialog: StateFlow<Boolean> = _showEditDialog.asStateFlow()

    private val _selectedTask = MutableStateFlow<Task?>(null)
    val selectedTask: StateFlow<Task?> = _selectedTask.asStateFlow()

    private val _showDeleteSnackbar = MutableStateFlow(false)
    val showDeleteSnackbar: StateFlow<Boolean> = _showDeleteSnackbar.asStateFlow()

    // FUNGSI YANG KAMU BUTUHKAN DI TASKSCREEN
    fun showAdd() = _showAddDialog.value = true
    fun hideAdd() = _showAddDialog.value = false

    fun showEdit(task: Task) {
        _selectedTask.value = task
        _showEditDialog.value = true
    }
    fun hideEdit() {
        _showEditDialog.value = false
        _selectedTask.value = null
    }

    fun toggle(taskId: String) {
        viewModelScope.launch { repo.toggleComplete(taskId) }
    }

    fun delete(taskId: String) {
        viewModelScope.launch {
            repo.deleteTask(taskId)
            _showDeleteSnackbar.value = true
            kotlinx.coroutines.delay(2500)
            _showDeleteSnackbar.value = false
        }
    }

    fun addTask(title: String, desc: String, deadline: String) {
        viewModelScope.launch {
            repo.addTask(Task(title = title, description = desc, deadline = deadline))
        }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repo.updateTask(task) }
    }
}