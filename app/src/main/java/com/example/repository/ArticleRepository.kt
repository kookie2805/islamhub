package com.example.repository

import com.example.domain.model.Article
import com.example.domain.model.IslamicArticles
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class ArticleRepository {

    fun getArticlesFlow(): Flow<List<Article>> = flow {
        // Emit offline default fallback list first
        emit(IslamicArticles.list)
        
        // Simulates an API fetch / future extension point
        try {
            // Future REST API call can be plugged here
            // val apiArticles = articlesApiService.getArticles()
            // saveToCache(apiArticles)
            // emit(apiArticles)
        } catch (e: Exception) {
            // silently fail and retain fallback
        }
    }
}
