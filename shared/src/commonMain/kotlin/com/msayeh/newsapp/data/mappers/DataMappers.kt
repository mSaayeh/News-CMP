package com.msayeh.newsapp.data.mappers

import com.msayeh.newsapp.data.local.entity.ArticleEntity
import com.msayeh.newsapp.data.remote.dto.ArticleDto
import com.msayeh.newsapp.domain.model.Article

fun ArticleDto.toDomainModel() = Article(
    title = this.title ?: "",
    description = this.description ?: "",
    date = this.date ?: "",
    imgUrl = this.imgUrl ?: ""
)

fun ArticleEntity.toDomainModel() = Article(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.date,
    imgUrl = this.imgUrl
)

fun Article.toEntity() = ArticleEntity(
    id = this.id,
    title = this.title,
    description = this.description,
    date = this.date,
    imgUrl = this.imgUrl
)