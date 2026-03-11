package com.example.taskapp.model

data class Task(
    val name: String,
    val description: String,
    var isCompleted: Boolean = false
)