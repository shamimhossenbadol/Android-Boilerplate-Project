package com.example.structure.data.model.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quiz-questions",)
data class QuestionModel(
    @PrimaryKey(autoGenerate = true)
    val id: Int,
    val question: String,
    val option1: String,
    val option2: String,
    val option3: String,
    val option4: String,
    val answer: String,
    val year : Int
)