package com.englishhub.repository

import com.englishhub.data.local.dao.UserDao
import com.englishhub.data.local.entity.User
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserRepository @Inject constructor(
    private val userDao: UserDao
) {
    fun getUser(userId: String): Flow<User?> = userDao.getUserById(userId)

    suspend fun saveUser(user: User) {
        userDao.insertUser(user)
    }

    suspend fun addPoints(userId: String, points: Int) {
        userDao.updatePuntos(userId, points)
    }
}
