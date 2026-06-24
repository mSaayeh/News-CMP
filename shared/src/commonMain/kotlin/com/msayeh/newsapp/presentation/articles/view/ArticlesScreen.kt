package com.msayeh.newsapp.presentation.articles.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.msayeh.newsapp.presentation.articles.viewmodel.ArticlesState
import com.msayeh.newsapp.presentation.articles.viewmodel.ArticlesViewModel
import com.msayeh.newsapp.presentation.articles.viewmodel.UiArticle
import com.msayeh.newsapp.presentation.composables.ArticleCard
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun ArticlesScreen(viewModel: ArticlesViewModel = koinViewModel()) {
    val state = viewModel.state.collectAsStateWithLifecycle()

    ArticlesContent(state.value, onBookmarkClicked = { article ->
        viewModel.toggleFavorite(article)
    })
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun ArticlesContent(state: ArticlesState, onBookmarkClicked: (UiArticle) -> Unit) {
    when {
        state.isLoading -> {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                CircularWavyProgressIndicator()
            }
        }

        state.errorMessage != null -> {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Text(text = state.errorMessage, modifier = Modifier.padding(16.dp))
            }
        }

        else -> {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                items(state.articles) { article ->
                    ArticleCard(
                        article,
                        onSaveClicked = { onBookmarkClicked(article) },
                        modifier = Modifier.fillMaxWidth(),
                    )
                }
            }
        }
    }
}

@Composable
@Preview
private fun ArticlesScreenPreview() {
    ArticlesContent(ArticlesState(), {})
}
