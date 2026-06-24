package com.msayeh.newsapp.domain.repository

import com.msayeh.newsapp.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface ArticlesRepository {
    suspend fun getArticles(): List<Article>
    suspend fun addArticleToFavorites(article: Article)
    suspend fun removeArticleFromFavorites(article: Article)
    fun getFavoriteArticles(): Flow<List<Article>>
}