package com.example.loginapplication

import android.content.Context

class PrefManager(context: Context) {

    private val sp = context.getSharedPreferences("USER", Context.MODE_PRIVATE)

    fun setLogin(status: Boolean) {
        sp.edit().putBoolean("LOGIN", status).apply()
    }

    fun isLogin(): Boolean {
        return sp.getBoolean("LOGIN", false)
    }

    fun logout() {
        sp.edit().clear().apply()
    }
}
