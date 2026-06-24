package com.msayeh.newsapp.domain.usecase

import com.msayeh.newsapp.domain.repository.ArticlesRepository

class GetArticlesUseCase(private val repository: ArticlesRepository) {
    suspend operator fun invoke() = repository.getArticles()
}