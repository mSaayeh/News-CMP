package com.msayeh.newsapp.domain.usecase

import com.msayeh.newsapp.domain.repository.ArticlesRepository

class GetFavoriteArticlesUseCase(private val repository: ArticlesRepository) {
    operator fun invoke() = repository.getFavoriteArticles()
}