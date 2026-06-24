package com.msayeh.newsapp.data.repository

import com.msayeh.newsapp.data.local.dao.ArticlesDao
import com.msayeh.newsapp.data.mappers.toDomainModel
import com.msayeh.newsapp.data.mappers.toEntity
import com.msayeh.newsapp.data.remote.service.ArticleService
import com.msayeh.newsapp.domain.model.Article
import com.msayeh.newsapp.domain.repository.ArticlesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ArticlesRepositoryImpl(
    private val service: ArticleService,
    private val articlesDao: ArticlesDao
) : ArticlesRepository {
    override suspend fun getArticles(): List<Article> =
        service.getArticles().map { it.toDomainModel() }

    override suspend fun addArticleToFavorites(article: Article) {
        articlesDao.insertArticle(article.toEntity())
    }

    override suspend fun removeArticleFromFavorites(article: Article) {
        article.id?.let { articlesDao.deleteArticle(it) }
    }

    override fun getFavoriteArticles(): Flow<List<Article>> {
        return articlesDao.getArticles().map { list ->
            list.map { it.toDomainModel() }
        }
    }
}