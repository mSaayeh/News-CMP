package com.msayeh.newsapp.presentation.articles.viewmodel

import com.msayeh.newsapp.domain.model.Article

data class UiArticle(
    val id: Int? = null,
    val title: String,
    val description: String,
    val imageUrl: String,
    val publishedAt: String,
    val isFavorite: Boolean = false
)

fun Article.toUiModel(isFavorite: Boolean = false) = UiArticle(
    id = this.id,
    title = this.title,
    description = this.description,
    imageUrl = this.imgUrl,
    publishedAt = this.date,
    isFavorite = isFavorite
)

fun UiArticle.toDomainModel() = Article(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.publishedAt,
    imgUrl = this.imageUrl
)