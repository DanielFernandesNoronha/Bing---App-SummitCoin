package com.example.myapp2.repository.user

import android.content.Context
import com.example.myapp2.entity.UserEntity
import com.example.myapp2.repository.MyDatabase

class UserRepository private constructor(context: Context) {

    private var userDao = MyDatabase.GetDatabase(context).userDao()

    companion object {
        var currentUser: UserEntity? = null
        private lateinit var instance: UserRepository

        fun getInstance(context: Context): UserRepository {
            synchronized(this){
                if (!::instance.isInitialized){
                    instance = UserRepository(context)
                }
            }
            return instance
        }
    }

    // funções

    fun NovoUsuario(user : UserEntity) {
        userDao.InsertUser(user)
    }

    fun Login(email: String, senha: String) : UserEntity? {
        return userDao.LoginUser(email,senha)
    }

    fun AtualizarUsuario(user: UserEntity) {
        userDao.UpdateUser(user)
    }

    fun ExcluirConta(user: UserEntity) {
        userDao.ExcluirConta(user)
    }
}