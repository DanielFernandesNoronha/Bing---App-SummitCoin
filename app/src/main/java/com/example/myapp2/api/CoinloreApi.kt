package com.example.myapp2.api

import com.example.myapp2.dto.CoinloreResponse
import com.example.myapp2.dto.CoinloreExchange
import retrofit2.http.GET

interface CoinloreApi {
    // Busca as principais criptomoedas do mercado
    @GET("api/tickers/")
    suspend fun getTickers(): CoinloreResponse

    // Busca todas as corretoras (exchanges)
    @GET("api/exchanges/")
    suspend fun getExchanges(): Map<String, CoinloreExchange>
}
