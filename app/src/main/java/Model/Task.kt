package com.iqbal_368.post_368.Model

import java.util.UUID

data class Task(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String = "",
    val deadline: String = "",
    val isCompleted: Boolean = false
)