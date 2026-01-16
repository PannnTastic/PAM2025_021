package com.example.projekakhir.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = Constants.DATASTORE_NAME)

class TokenManager(
    private val context: Context
){
    private val auth = stringPreferencesKey(name = Constants.DATASTORE_KEY)
    private val userId = intPreferencesKey(name = Constants.USER_ID)
    private val userEmail = stringPreferencesKey(name = Constants.USER_EMAIL)
    private val userRole = stringPreferencesKey(name = Constants.USER_ROLE)
    private val userName = stringPreferencesKey(name = Constants.USER_NAME)

    private val refreshTokenKey = stringPreferencesKey(name = Constants.REFRESH_KEY)

    suspend fun saveToken(token: String, refreshToken: String){
        context.dataStore.edit { preferences ->
            preferences[auth] = token
            preferences[refreshTokenKey] = refreshToken
        }
    }

    fun getrefreshToken(): Flow<String?>{
        return context.dataStore.data.map { preferences ->
            preferences[refreshTokenKey]
        }
    }

    suspend fun saveUserData(id:  Int,name: String, email: String, role: String){
        context.dataStore.edit { preferences ->
            preferences[userId] = id
            preferences[userName] = name
            preferences[userRole] = role
            preferences[userEmail] = email
        }
    }

    fun getToken(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[auth]
        }
    }

    fun getUserId(): Flow<Int?>{
        return context.dataStore.data.map { preferences ->
            preferences[userId]
        }
    }

    fun getUserName(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[userName]
        }
    }

    fun getUserEmail(): Flow<String?>{
        return context.dataStore.data.map { preferences ->
            preferences[userEmail]
        }
    }

    fun getUserRole(): Flow<String?> {
        return context.dataStore.data.map { preferences ->
            preferences[userRole]
        }
    }

    suspend fun clearData(){
        context.dataStore.edit { preferences ->
            preferences.clear()
        }
    }

}