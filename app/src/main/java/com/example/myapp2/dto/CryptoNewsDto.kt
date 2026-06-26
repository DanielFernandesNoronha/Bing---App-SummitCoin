package com.example.myapp2.dto

import com.google.gson.annotations.SerializedName

data class CryptoNewsResponse(
    @SerializedName("status")
    val status: String,
    @SerializedName("items")
    val items: List<NewsItemDto>
)

data class NewsItemDto(
    @SerializedName("title")
    val title: String,
    @SerializedName("description")
    val description: String,
    @SerializedName("link")
    val url: String,
    @SerializedName("thumbnail")
    val imageurl: String,
    @SerializedName("author")
    val source: String,
    @SerializedName("pubDate")
    val pubDate: String
)
