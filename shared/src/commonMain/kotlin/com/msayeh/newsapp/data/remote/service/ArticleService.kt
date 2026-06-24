package com.msayeh.newsapp.data.remote.service

import com.msayeh.newsapp.data.remote.dto.ArticleDto
import com.msayeh.newsapp.data.remote.dto.ArticlesResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class ArticleService(private val httpClient: HttpClient) {
    private val url = "https://newsapi.org/v2/top-headlines"
    private val country = "us"
    private val category = "technology"
    private val apiKey = "1a48c61eca5d40c685373a43e2317d95"

    suspend fun getArticles(): List<ArticleDto> {
        val result = httpClient.get(url) {
            parameter("country", country)
            parameter("category", category)
            parameter("apiKey", apiKey)
        }
        when (result.status.value) {
            in 200..299 -> {
                val response = result.body<ArticlesResponse>()
                return response.articles
            }

            else -> {
                println("Error fetching articles: ${result.status}")
                return emptyList()
            }
        }
    }
}