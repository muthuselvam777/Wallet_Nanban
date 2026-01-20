package com.example.walletnanban.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "user_session")

class UserSession(private val context: Context) {

    companion object {
        val TOKEN = stringPreferencesKey("token")
        val SALARY = intPreferencesKey("salary")
    }


    val tokenFlow: Flow<String?> =
        context.dataStore.data.map { it[TOKEN] }


    val salaryFlow: Flow<Int?> =
        context.dataStore.data.map { it[SALARY] }


    suspend fun saveSession(token: String, salary: Int?) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN] = token
            if (salary != null) {
                prefs[SALARY] = salary
            } else {
                prefs.remove(SALARY)
            }
        }
    }


    suspend fun clearSession() {
        context.dataStore.edit { it.clear() }
    }

    suspend fun getToken(): String? {
        return tokenFlow.first()
    }
}
