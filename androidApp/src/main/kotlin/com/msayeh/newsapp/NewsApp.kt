package com.msayeh.newsapp

import android.app.Application
import com.msayeh.newsapp.data.local.db.appContext
import com.msayeh.newsapp.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class NewsApp : Application() {
    override fun onCreate() {
        super.onCreate()

        appContext = this

        initKoin {
            androidContext(this@NewsApp)
            androidLogger()
        }
    }
}