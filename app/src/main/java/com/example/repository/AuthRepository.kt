package com.example.repository

import android.content.Context
import com.example.data.pref.AuthManager
import kotlinx.coroutines.flow.Flow

class AuthRepository(context: Context) {

    private val authManager = AuthManager(context)

    val isLoggedIn: Flow<Boolean> = authManager.isLoggedIn
    val userName: Flow<String> = authManager.userName
    val userEmail: Flow<String> = authManager.userEmail
    val userPhoto: Flow<String> = authManager.userPhoto
    val targetQuran: Flow<Int> = authManager.targetQuran

    suspend fun register(name: String, email: String, password: String): Result<Unit> {
        return authManager.register(name, email, password)
    }

    suspend fun login(email: String, password: String): Result<Unit> {
        return authManager.login(email, password)
    }

    suspend fun loginWithGoogle(email: String, name: String, photoUrl: String): Result<Unit> {
        return authManager.loginWithGoogle(email, name, photoUrl)
    }

    suspend fun logout() {
        authManager.logout()
    }

    suspend fun updateProfile(name: String, targetQuranCount: Int) {
        authManager.updateProfile(name, targetQuranCount)
    }
}
