package com.example.structure.domain.model

data class BookModel(
    val title: String,
    val author: String,
    val pages: Int,
    val publishDate: Long,
    val publisher: String,
    val coverUrl: String,
    val description: String,
    val avgRating: Float,
    val reviewCount: Int,
    val likes: Int,
    val buyUrl: String,
    val pdfUrl: String
)