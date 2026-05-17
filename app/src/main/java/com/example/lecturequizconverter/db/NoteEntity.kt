package com.example.lecturequizconverter.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val content: String,
    val summary: String,
    val keyPoints: String,
    val quizJson: String,
    val date: Long
)
