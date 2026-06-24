package com.msayeh.newsapp.presentation.saved_articles.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.msayeh.newsapp.presentation.articles.viewmodel.UiArticle
import com.msayeh.newsapp.presentation.composables.ArticleCard
import com.msayeh.newsapp.presentation.saved_articles.viewmodel.SavedArticlesViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SavedArticlesScreen(
    viewModel: SavedArticlesViewModel = koinViewModel()
) {
    val favoriteArticles by viewModel.favoriteArticles.collectAsStateWithLifecycle()

    SavedArticlesContent(
        articles = favoriteArticles,
        onRemoveFromFavorites = { article ->
            viewModel.removeFromFavorites(article)
        }
    )
}

@Composable
private fun SavedArticlesContent(
    articles: List<UiArticle>,
    onRemoveFromFavorites: (UiArticle) -> Unit
) {
    if (articles.isEmpty()) {
        Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
            Text(text = "No saved articles yet.")
        }
    } else {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(articles) { article ->
                ArticleCard(
                    article,
                    onSaveClicked = {
                        onRemoveFromFavorites(article)
                    },
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}