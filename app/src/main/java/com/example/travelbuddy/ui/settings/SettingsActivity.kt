package com.example.travelbuddy.ui.settings

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R
import com.example.travelbuddy.ui.CreditsActivity
import com.example.travelbuddy.ui.auth.LoginActivity
import com.example.travelbuddy.ui.badges.BadgesActivity
import com.example.travelbuddy.ui.countries.CountriesActivity
import com.example.travelbuddy.ui.home.MainActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

/**
 * SettingsActivity
 * Ecrã de Definições da aplicação.
 * Responsabilidades:
 * 1. Permitir a navegação para o ecrã de Créditos/Sobre.
 * 2. Efetuar o Logout (Terminar Sessão), limpando os dados locais.
 */
class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Configuração dos Botões

        // Botão para ver os créditos (Requisito obrigatório: Identificação dos alunos)
        findViewById<Button>(R.id.btnCredits).setOnClickListener {
            startActivity(Intent(this, CreditsActivity::class.java))
        }

        // Botão de Logout
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            performLogout()
        }

        setupBottomNav()
    }

    /**
     * performLogout
     * Limpa as SharedPreferences (Token de sessão) e redireciona para o Login.
     * Usa flags para impedir que o utilizador volte atrás com o botão "Voltar".
     */
    private fun performLogout() {
        val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
        with(sharedPref.edit()) {
            clear() // Apaga todos os dados (Token, email, etc.)
            apply()
        }

        val intent = Intent(this, LoginActivity::class.java)
        // FLAG_ACTIVITY_NEW_TASK | FLAG_ACTIVITY_CLEAR_TASK limpa a pilha de atividades
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    /**
     * Configuração da Navegação Inferior (BottomNavigation).
     */
    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_settings

        bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId == R.id.nav_settings) return@setOnItemSelectedListener true

            val intent = when (item.itemId) {
                R.id.nav_home -> Intent(this, MainActivity::class.java)
                R.id.nav_countries -> Intent(this, CountriesActivity::class.java)
                R.id.nav_badges -> Intent(this, BadgesActivity::class.java)
                else -> null
            }

            if (intent != null) {
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                overridePendingTransition(0,0)
                finish()
            }
            true
        }
    }
}