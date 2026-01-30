package com.example.travelbuddy.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R

/**
 * CreditsActivity
 * Ecrã "Sobre" a aplicação.
 * Cumpre o requisito de mostrar:
 * - Nome do curso e ano letivo.
 * - Identificação dos autores (Nome, Nº e Foto).
 * - Lista de bibliotecas de terceiros utilizadas.
 */
class CreditsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_credits)

        // Ativa o botão de "Voltar" (seta) na barra de topo (ActionBar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Créditos"
    }

    /**
     * Gere a ação de clicar na seta de voltar da ActionBar.
     */
    override fun onSupportNavigateUp(): Boolean {
        onBackPressed() // Volta à atividade anterior (Definições)
        return true
    }
}