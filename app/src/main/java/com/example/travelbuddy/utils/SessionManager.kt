package com.example.travelbuddy.utils

import android.content.Context
import android.content.SharedPreferences

/**
 * SessionManager
 * Classe utilitária para gerir a sessão do utilizador localmente.
 * Encapsula o acesso às SharedPreferences.
 * * @param context Contexto da aplicação necessário para aceder às preferências.
 */
class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("travelbuddy_session", Context.MODE_PRIVATE)

    /**
     * Guarda o email do utilizador logado.
     */
    fun saveUser(email: String) {
        prefs.edit().putString("user_email", email).apply()
    }

    /**
     * Obtém o email do utilizador atual.
     * @return Email ou null se não houver sessão.
     */
    fun getUser(): String? {
        return prefs.getString("user_email", null)
    }

    /**
     * Limpa os dados da sessão (Logout).
     */
    fun logout() {
        prefs.edit().clear().apply()
    }
}