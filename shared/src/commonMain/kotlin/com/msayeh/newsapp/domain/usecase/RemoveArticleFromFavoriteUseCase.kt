package com.msayeh.newsapp.domain.usecase

import com.msayeh.newsapp.domain.model.Article
import com.msayeh.newsapp.domain.repository.ArticlesRepository

class RemoveArticleFromFavoriteUseCase(private val repository: ArticlesRepository) {
    suspend operator fun invoke(article: Article) = repository.removeArticleFromFavorites(article)
}