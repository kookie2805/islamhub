package com.example.data.pref

import android.content.Context
import androidx.datastore.preferences.core.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.first

class AuthManager(private val context: Context) {

    companion object {
        private val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        private val USER_NAME = stringPreferencesKey("user_name")
        private val USER_EMAIL = stringPreferencesKey("user_email")
        private val USER_PHOTO = stringPreferencesKey("user_photo")
        private val TARGET_QURAN = intPreferencesKey("target_quran") // daily verses goal
        
        // Simple persistent registry for local fallback accounts
        private val REGISTERED_USERS_PREFIX = "user_reg_"
    }

    val isLoggedIn: Flow<Boolean> = context.dataStore.data.map { prefs ->
        prefs[IS_LOGGED_IN] ?: false
    }

    val userName: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[USER_NAME] ?: "Tamu Muslim"
    }

    val userEmail: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[USER_EMAIL] ?: "guest@muslimdaily.com"
    }

    val userPhoto: Flow<String> = context.dataStore.data.map { prefs ->
        prefs[USER_PHOTO] ?: ""
    }

    val targetQuran: Flow<Int> = context.dataStore.data.map { prefs ->
        prefs[TARGET_QURAN] ?: 10 // default 10 verses a day
    }

    suspend fun register(name: String, email: String, password: String): Result<Unit> {
        val cleanEmail = email.trim().lowercase()
        if (name.isBlank() || email.isBlank() || password.length < 6) {
            return Result.failure(IllegalArgumentException("Nama tidak boleh kosong, email valid & password min. 6 karakter"))
        }

        val key = stringPreferencesKey("$REGISTERED_USERS_PREFIX$cleanEmail")
        context.dataStore.edit { prefs ->
            prefs[key] = "$name||$password"
        }
        
        // Auto sign in after registration
        login(email, password)
        return Result.success(Unit)
    }

    suspend fun login(email: String, password: String): Result<Unit> {
        val cleanEmail = email.trim().lowercase()
        val key = stringPreferencesKey("$REGISTERED_USERS_PREFIX$cleanEmail")
        
        val prefs = context.dataStore.data.first()
        val userData = prefs[key]
        
        if (userData == null) {
            // Default demo credentials for fallback/instant evaluation
            if (cleanEmail == "demo@gmail.com" && password == "123456") {
                saveSession("Akhi Demo", cleanEmail, "https://images.unsplash.com/photo-1534528741775-53994a69daeb?auto=format&fit=crop&q=80&w=200")
                return Result.success(Unit)
            }
            return Result.failure(Exception("Email tidak terdaftar"))
        }

        val parts = userData.split("||")
        if (parts.size == 2 && parts[1] == password) {
            saveSession(parts[0], cleanEmail, "")
            return Result.success(Unit)
        } else {
            return Result.failure(Exception("Password salah"))
        }
    }

    suspend fun loginWithGoogle(email: String, name: String, photoUrl: String): Result<Unit> {
        saveSession(name, email.trim().lowercase(), photoUrl)
        return Result.success(Unit)
    }

    private suspend fun saveSession(name: String, email: String, photo: String) {
        context.dataStore.edit { prefs ->
            prefs[IS_LOGGED_IN] = true
            prefs[USER_NAME] = name
            prefs[USER_EMAIL] = email
            prefs[USER_PHOTO] = photo
        }
    }

    suspend fun logout() {
        context.dataStore.edit { prefs ->
            prefs[IS_LOGGED_IN] = false
            prefs[USER_NAME] = "Tamu Muslim"
            prefs[USER_EMAIL] = "guest@muslimdaily.com"
            prefs[USER_PHOTO] = ""
        }
    }

    suspend fun updateProfile(name: String, targetQuranCount: Int) {
        context.dataStore.edit { prefs ->
            prefs[USER_NAME] = name
            prefs[TARGET_QURAN] = targetQuranCount
        }
    }
}
