package com.example.todolist.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "todo_table")
data class Todo(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String = "",
    val description: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val priority: Priority = Priority.Low
)

enum class Priority(val value: Int) {

    High(3),

    Medium(2),

    Low(1)
}