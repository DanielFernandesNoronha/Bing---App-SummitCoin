package com.example.myapp2.repository.news

import com.example.myapp2.api.RetrofitClient
import com.example.myapp2.dto.NewsItemDto

class NewsRepository private constructor() {

    companion object {
        private var instance: NewsRepository? = null

        fun getInstance(): NewsRepository {
            if (instance == null) {
                instance = NewsRepository()
            }
            return instance!!
        }
    }

    suspend fun buscarNoticias(): List<NewsItemDto> {
        return try {
            val response = RetrofitClient.cryptoCompareInstance.getNews()
            response.items
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
