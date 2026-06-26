package com.example.myapp2.dto

// Classes DTO (Data Transfer Object) representando a resposta bruta da API
data class CoinloreResponse(
    val data: List<CoinloreTicker>
)x''

data class CoinloreTicker(
    val id: String,
    val symbol: String,
    val name: String,
    val price_usd: String,
    val percent_change_24h: String,
    val volume24: Double
)

data class CoinloreExchange(
    val id: String,
    val name: String,
    val name_id: String,
    val volume_usd: Double,
    val active_pairs: Int,
    val url: String?,
    val country: String?
)
