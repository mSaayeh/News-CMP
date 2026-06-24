package com.msayeh.newsapp.presentation.articles.viewmodel

import com.msayeh.newsapp.domain.model.Article

data class ArticlesState(
    val isLoading: Boolean = false,
    val articles: List<UiArticle> = emptyList(),
    val errorMessage: String? = null
)
