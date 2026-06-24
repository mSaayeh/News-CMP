package com.msayeh.newsapp.presentation.composables

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.msayeh.newsapp.presentation.articles.viewmodel.UiArticle
import newsapp.shared.generated.resources.Res
import newsapp.shared.generated.resources.article_placeholder
import org.jetbrains.compose.resources.painterResource

@Composable
fun ArticleCard(
    article: UiArticle,
    onSaveClicked: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var maxLines by rememberSaveable { mutableStateOf(2) }
    Card(
        modifier = modifier.animateContentSize(),
        onClick = {
            maxLines = if (maxLines == 2) Int.MAX_VALUE else 2
        },
    ) {
        Box(modifier = Modifier.fillMaxWidth().height(200.dp)) {
            AsyncImage(
                model = article.imageUrl,
                contentDescription = article.title,
                modifier = Modifier.fillMaxSize(),
                placeholder = painterResource(Res.drawable.article_placeholder),
                error = painterResource(Res.drawable.article_placeholder),
                fallback = painterResource(Res.drawable.article_placeholder),
                contentScale = ContentScale.Crop
            )
            Text(
                text = article.publishedAt,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color.Gray.copy(alpha = 0.7f))
                    .padding(horizontal = 8.dp, vertical = 4.dp),

                )
            IconButton(
                onClick = onSaveClicked,
                modifier = Modifier.padding(8.dp).align(Alignment.TopEnd),
            ) {
                AnimatedContent(article.isFavorite) {
                    if (!it)
                        Icon(
                            imageVector = Icons.Default.BookmarkBorder,
                            contentDescription = "Favorite",
                            tint = Color.Gray
                        )
                    else
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Favorite",
                            tint = MaterialTheme.colorScheme.primary
                        )
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = article.title,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(horizontal = 8.dp),
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = article.description,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 8.dp),
            maxLines = maxLines,
            overflow = TextOverflow.Ellipsis
        )
        Spacer(Modifier.height(8.dp))
    }
}

@Composable
@Preview
private fun ArticleCardPreview() {
    var isFavorite by remember {
        mutableStateOf(false)
    }
    ArticleCard(
        article = UiArticle(
            title = "Sample Article",
            description = "This is a sample article description.",
            publishedAt = "2024-06-01",
            imageUrl = "\"https://deadline.com/wp-content/uploads/2026/06/GettyImages-145774216.jpg?w=1024",
            isFavorite = false
        ),
        onSaveClicked = {
            isFavorite = !isFavorite
        },
        modifier = Modifier.fillMaxWidth()
    )
}