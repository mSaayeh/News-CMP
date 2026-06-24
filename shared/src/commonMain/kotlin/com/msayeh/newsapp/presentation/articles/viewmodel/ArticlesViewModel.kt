package com.msayeh.newsapp.presentation.articles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.msayeh.newsapp.domain.usecase.AddArticleToFavoriteUseCase
import com.msayeh.newsapp.domain.usecase.GetArticlesUseCase
import com.msayeh.newsapp.domain.usecase.GetFavoriteArticlesUseCase
import com.msayeh.newsapp.domain.usecase.RemoveArticleFromFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ArticlesViewModel(
    private val getArticlesUseCase: GetArticlesUseCase,
    private val addArticleToFavoriteUseCase: AddArticleToFavoriteUseCase,
    private val removeArticleFromFavoriteUseCase: RemoveArticleFromFavoriteUseCase,
    getFavoriteArticlesUseCase: GetFavoriteArticlesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(ArticlesState())
    val state = _state.combine(getFavoriteArticlesUseCase()) { currentState, favorites ->
        val updatedArticles = currentState.articles.map { article ->
            val favoriteMatch = favorites.find { it.title == article.title }
            article.copy(
                isFavorite = favoriteMatch != null,
                id = favoriteMatch?.id ?: article.id
            )
        }
        currentState.copy(articles = updatedArticles)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), ArticlesState())

    init {
        getArticles()
    }

    fun getArticles() {
        viewModelScope.launch {
            _state.update {
                it.copy(isLoading = true, errorMessage = null)
            }
            try {
                val articles = getArticlesUseCase()
                _state.update {
                    it.copy(
                        isLoading = false,
                        articles = articles.map { article -> article.toUiModel() })
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(isLoading = false, errorMessage = e.message ?: "An error occurred")
                }
            }
        }
    }

    fun toggleFavorite(article: UiArticle) {
        viewModelScope.launch {
            if (article.isFavorite) {
                removeArticleFromFavoriteUseCase(article.toDomainModel())
            } else {
                addArticleToFavoriteUseCase(article.toDomainModel())
            }
        }
    }

    fun resetError() {
        _state.update {
            it.copy(errorMessage = null)
        }
    }
}