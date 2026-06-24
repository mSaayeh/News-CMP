package com.msayeh.newsapp.presentation.saved_articles.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.msayeh.newsapp.domain.usecase.GetFavoriteArticlesUseCase
import com.msayeh.newsapp.domain.usecase.RemoveArticleFromFavoriteUseCase
import com.msayeh.newsapp.presentation.articles.viewmodel.UiArticle
import com.msayeh.newsapp.presentation.articles.viewmodel.toDomainModel
import com.msayeh.newsapp.presentation.articles.viewmodel.toUiModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SavedArticlesViewModel(
    private val removeArticleFromFavoriteUseCase: RemoveArticleFromFavoriteUseCase,
    getFavoriteArticlesUseCase: GetFavoriteArticlesUseCase
) : ViewModel() {

    val favoriteArticles =
        getFavoriteArticlesUseCase().map { it.map { article -> article.toUiModel(isFavorite = true) } }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                emptyList()
            )

    fun removeFromFavorites(article: UiArticle) {
        viewModelScope.launch {
            removeArticleFromFavoriteUseCase(article.toDomainModel())
        }
    }
}