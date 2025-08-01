package com.example.inventariskantor.utils

import android.content.Context
import android.content.SharedPreferences

object SharedPrefHelper {
    private lateinit var sharedPref: SharedPreferences

    fun init(context: Context) {
        sharedPref = context.getSharedPreferences("UserSession", Context.MODE_PRIVATE)
    }

    fun saveUser(username: String) {
        sharedPref.edit().putString("USERNAME", username).apply()
    }

    fun getUser(): String? {
        return sharedPref.getString("USERNAME", null)
    }

    fun logout() {
        sharedPref.edit().clear().apply()
    }

    fun isLoggedIn(): Boolean {
        return sharedPref.contains("USERNAME")
    }
}
