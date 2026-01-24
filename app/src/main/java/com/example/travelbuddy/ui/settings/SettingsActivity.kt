package com.example.travelbuddy.ui.settings

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R
import com.example.travelbuddy.ui.CreditsActivity // Cria esta Activity como falámos antes
import com.example.travelbuddy.ui.auth.LoginActivity
import com.example.travelbuddy.ui.badges.BadgesActivity
import com.example.travelbuddy.ui.countries.CountriesActivity
import com.example.travelbuddy.ui.home.MainActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Botões
        findViewById<Button>(R.id.btnCredits).setOnClickListener {
            startActivity(Intent(this, CreditsActivity::class.java))
        }

        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            // 1. Limpar o Token (SharedPreferences)
            val sharedPref = getSharedPreferences("TravelBuddyPrefs", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                clear() // Apaga tudo (token, email, etc)
                apply()
            }

            // 2. Voltar ao Login e impedir voltar atrás
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Navegação (Mantém a lógica que tinhas, está boa)
        setupBottomNav()
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_settings
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> { startActivity(Intent(this, MainActivity::class.java)); overridePendingTransition(0,0); true }
                R.id.nav_countries -> { startActivity(Intent(this, CountriesActivity::class.java)); overridePendingTransition(0,0); true }
                R.id.nav_badges -> { startActivity(Intent(this, BadgesActivity::class.java)); overridePendingTransition(0,0); true }
                R.id.nav_settings -> true
                else -> false
            }
        }
    }
}