package com.example.myapp2.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val COINLORE_BASE_URL = "https://api.coinlore.net/"
    private const val CRYPTOCOMPARE_BASE_URL = "https://api.rss2json.com/"

    val instance: CoinloreApi by lazy {
        Retrofit.Builder()
            .baseUrl(COINLORE_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CoinloreApi::class.java)
    }

    val cryptoCompareInstance: CryptoCompareApi by lazy {
        Retrofit.Builder()
            .baseUrl(CRYPTOCOMPARE_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CryptoCompareApi::class.java)
    }
}
