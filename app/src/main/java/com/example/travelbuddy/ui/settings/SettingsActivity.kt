package com.example.travelbuddy.ui.settings

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R
import com.example.travelbuddy.ui.CreditsActivity // Importante importar a Credits
import com.example.travelbuddy.ui.auth.LoginActivity // Importante importar o Login
import com.example.travelbuddy.ui.badges.BadgesActivity
import com.example.travelbuddy.ui.countries.CountriesActivity
import com.example.travelbuddy.ui.home.MainActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // --- Lógica dos Botões (Novidade) ---
        val btnCredits = findViewById<Button>(R.id.btnCredits)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnCredits.setOnClickListener {
            startActivity(Intent(this, CreditsActivity::class.java))
        }

        btnLogout.setOnClickListener {
            // Volta para o Login e limpa o histórico para o user não poder voltar atrás
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // --- Bottom Navigation (O que já tinhas) ---
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_settings

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0, 0) // Remove animação para ser fluido
                    true
                }
                R.id.nav_countries -> {
                    startActivity(Intent(this, CountriesActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_badges -> {
                    startActivity(Intent(this, BadgesActivity::class.java))
                    overridePendingTransition(0, 0)
                    true
                }
                R.id.nav_settings -> true
                else -> false
            }
        }
    }
}