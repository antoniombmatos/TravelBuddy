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

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        // Botão Créditos
        findViewById<Button>(R.id.btnCredits).setOnClickListener {
            startActivity(Intent(this, CreditsActivity::class.java))
        }

        // Botão Logout
        findViewById<Button>(R.id.btnLogout).setOnClickListener {
            // CORREÇÃO: Usar o mesmo nome de ficheiro que o Login ("SessaoTravelBuddy")
            val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                clear() // Apaga token e dados
                apply()
            }

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        setupBottomNav()
    }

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