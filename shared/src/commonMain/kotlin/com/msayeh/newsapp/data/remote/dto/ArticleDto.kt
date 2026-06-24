package com.msayeh.newsapp.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ArticleDto(
    @SerialName("title")
    val title: String?,
    @SerialName("description")
    val description: String?,
    @SerialName("publishedAt")
    val date: String?,
    @SerialName("urlToImage")
    val imgUrl: String?
)
