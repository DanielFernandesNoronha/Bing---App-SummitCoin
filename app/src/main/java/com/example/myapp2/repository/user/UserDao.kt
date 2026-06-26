package com.example.myapp2.repository.user

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.myapp2.entity.UserEntity

@Dao
interface UserDao {

    // criar usuario
    @Insert
    fun InsertUser(user: UserEntity)

    @Query("SELECT * FROM user WHERE email = :email AND senha = :senha LIMIT 1")
    fun LoginUser(email: String, senha: String): UserEntity?

    @Update
    fun UpdateUser(user: UserEntity)

    @Delete
    fun ExcluirConta(user: UserEntity)
}