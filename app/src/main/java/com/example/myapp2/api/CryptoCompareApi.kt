package com.example.myapp2.api

import com.example.myapp2.dto.CryptoNewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface CryptoCompareApi {
    @GET("v1/api.json")
    suspend fun getNews(
        @Query("rss_url") rssUrl: String = "https://cointelegraph.com/rss"
    ): CryptoNewsResponse
}
