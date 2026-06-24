package com.msayeh.newsapp.di

import com.msayeh.newsapp.data.local.dao.ArticlesDao
import com.msayeh.newsapp.data.local.db.getDatabaseBuilder
import com.msayeh.newsapp.data.remote.service.ArticleService
import com.msayeh.newsapp.data.repository.ArticlesRepositoryImpl
import com.msayeh.newsapp.domain.repository.ArticlesRepository
import com.msayeh.newsapp.domain.usecase.AddArticleToFavoriteUseCase
import com.msayeh.newsapp.domain.usecase.GetArticlesUseCase
import com.msayeh.newsapp.domain.usecase.GetFavoriteArticlesUseCase
import com.msayeh.newsapp.domain.usecase.RemoveArticleFromFavoriteUseCase
import com.msayeh.newsapp.presentation.articles.viewmodel.ArticlesViewModel
import com.msayeh.newsapp.presentation.saved_articles.viewmodel.SavedArticlesViewModel
import io.ktor.client.HttpClient
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.KoinAppDeclaration
import org.koin.dsl.module

fun initKoin(appDeclaration: KoinAppDeclaration = {}) =
    startKoin {
        appDeclaration()
        modules(appModule())
    }

fun appModule(): Module = module {
    single<HttpClient> {
        HttpClient {
            install(ContentNegotiation) {
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                    }
                )
            }

            install(Logging) {
                level = LogLevel.ALL
            }
        }
    }
    single {
        ArticleService(get())
    }
    single<ArticlesDao> {
        getDatabaseBuilder()
            .setDriver(androidx.sqlite.driver.bundled.BundledSQLiteDriver())
            .build()
            .dao
    }
    single<ArticlesRepository> {
        ArticlesRepositoryImpl(get(), get())
    }
    factory {
        GetArticlesUseCase(get())
    }

    factory {
        AddArticleToFavoriteUseCase(get())
    }

    factory {
        RemoveArticleFromFavoriteUseCase(get())
    }

    factory {
        GetFavoriteArticlesUseCase(get())
    }

    viewModel {
        ArticlesViewModel(get(), get(), get(), get())
    }

    viewModel {
        SavedArticlesViewModel(get(), get())
    }
}
