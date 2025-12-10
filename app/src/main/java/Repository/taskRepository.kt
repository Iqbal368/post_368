package com.iqbal_368.post_368.Repository

import com.iqbal_368.post_368.Model.Task
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class TaskRepository {
    private val _tasks = MutableStateFlow<List<Task>>(emptyList())
    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun addTask(task: Task) { _tasks.value = _tasks.value + task }
    fun updateTask(task: Task) { _tasks.value = _tasks.value.map { if (it.id == task.id) task else it } }
    fun toggleComplete(id: String) {
        _tasks.value = _tasks.value.map { if (it.id == id) it.copy(isCompleted = !it.isCompleted) else it }
    }
    fun deleteTask(id: String) { _tasks.value = _tasks.value.filter { it.id != id } }
}