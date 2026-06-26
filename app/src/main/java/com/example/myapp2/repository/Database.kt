package com.example.myapp2.repository

import androidx.room.Database
import androidx.room.Room
import android.content.Context
import androidx.room.RoomDatabase

import com.example.myapp2.entity.CriptoEntity
import com.example.myapp2.entity.UserEntity
import com.example.myapp2.repository.user.UserDao

@Database(entities = [CriptoEntity::class, UserEntity::class], version = 3)
abstract class MyDatabase : RoomDatabase () {

    abstract fun userDao(): UserDao

    companion object{
        private lateinit var instance: MyDatabase
        private const val DATABASE_NAME = "meu_db"

        fun GetDatabase(context: Context): MyDatabase {

            if (!::instance.isInitialized) {
                synchronized(this ) {
                    instance = Room.databaseBuilder(context, MyDatabase::class.java, DATABASE_NAME)
                        .allowMainThreadQueries()
                        .fallbackToDestructiveMigration()
                        .build()
                }
            }
            return instance
        }

    }

}