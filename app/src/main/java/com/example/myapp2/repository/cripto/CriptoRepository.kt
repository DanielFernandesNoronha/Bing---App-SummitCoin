package com.example.myapp2.repository.cripto

import android.content.Context
import com.example.myapp2.entity.CriptoEntity
import com.example.myapp2.repository.MyDatabase
import com.example.myapp2.dto.*


class CriptoRepository private constructor(context: Context) {

    companion object {
        private lateinit var instance: CriptoRepository

        fun getInstance(context: Context): CriptoRepository {
            synchronized(this) {
                if (!::instance.isInitialized) {
                    instance = CriptoRepository(context)
                }
            }
            return instance
        }

    }







    suspend fun buscarMoedasDaApi(): List<CriptoEntity> {






        val response = com.example.myapp2.api.RetrofitClient.instance.getTickers()






        fun formatVolume(vol: Double): String {
            return when {
                vol >= 1_000_000_000 -> String.format("Vol 24h: U$ %.2fB", vol / 1_000_000_000.0)
                vol >= 1_000_000 -> String.format("Vol 24h: U$ %.2fM", vol / 1_000_000.0)
                else -> String.format("Vol 24h: U$ %.2f", vol)
            }
        }






        val filteredList = mutableListOf<CriptoEntity>()






        var currentId = 1


        
        val top5 = response.data.take(5)



        for (ticker in top5) {
            val price = ticker.price_usd.toDoubleOrNull() ?: 0.0
            val pct = ticker.percent_change_24h.toDoubleOrNull() ?: 0.0
            val variation = price * (pct / 100.0)

            filteredList.add(
                CriptoEntity(
                    id = currentId++,
                    sigla = ticker.symbol,
                    nome = ticker.name,
                    volume24h = formatVolume(ticker.volume24),
                    preco = price,
                    variacao = variation,
                    porcentagem = pct
                )
            )
        }
        return filteredList
    }













    suspend fun buscarExchangesDaApi(): List<CoinloreExchange> {
        return try {
            val response = com.example.myapp2.api.RetrofitClient.instance.getExchanges()
            response.values.sortedByDescending { it.volume_usd }.take(2)
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
