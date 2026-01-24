package com.example.travelbuddy.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R

class CreditsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_credits)

        // Se quiseres botão de voltar na barra de cima:
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Créditos"
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}