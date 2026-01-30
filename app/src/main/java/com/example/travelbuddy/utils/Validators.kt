package com.example.travelbuddy.utils

import android.util.Patterns

/**
 * Validators
 * Objeto Singleton com funções auxiliares para validação de dados de entrada.
 * Garante que os dados introduzidos pelo utilizador estão corretos antes de enviar para a API.
 */
object Validators {

    /**
     * Verifica se o email tem um formato válido (ex: teste@email.com).
     * Usa a RegEx padrão do Android (Patterns.EMAIL_ADDRESS).
     */
    fun isValidEmail(email: String): Boolean {
        return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    /**
     * Verifica se a password cumpre os requisitos mínimos de segurança.
     * Regra atual: Mínimo de 8 caracteres.
     */
    fun isValidPassword(password: String): Boolean {
        return password.length >= 8
    }
}