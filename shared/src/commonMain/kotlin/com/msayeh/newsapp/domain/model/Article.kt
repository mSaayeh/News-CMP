package com.msayeh.newsapp.domain.model

data class Article(
    val id: Int? = null,
    val title: String,
    val description: String,
    val date: String,
    val imgUrl: String
)
