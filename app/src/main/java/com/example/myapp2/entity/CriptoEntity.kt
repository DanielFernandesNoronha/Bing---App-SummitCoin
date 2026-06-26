package com.example.myapp2.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cripto")
data class CriptoEntity (

        @ColumnInfo(name = "id")
        @PrimaryKey(autoGenerate = true)
        val id: Int,

        @ColumnInfo(name = "sigla")
        val sigla: String,

        @ColumnInfo(name = "nome")
        val nome: String,

        @ColumnInfo(name = "volume24h")
        val volume24h: String,

        @ColumnInfo(name = "preco")
        val preco: Double,

        @ColumnInfo(name = "variacao")
        val variacao: Double,

        @ColumnInfo(name = "porcentagem")
        val porcentagem: Double
    )
