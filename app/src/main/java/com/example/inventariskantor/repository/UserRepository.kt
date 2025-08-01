package com.example.inventariskantor.repository

import com.example.inventariskantor.data.local.dao.UserDao
import com.example.inventariskantor.data.local.entity.User

class UserRepository(private val userDao: UserDao) {
    suspend fun insertUser(user: User) = userDao.insert(user)
    suspend fun login(username: String, password: String): User? {
        return userDao.login(username, password)
    }
}
