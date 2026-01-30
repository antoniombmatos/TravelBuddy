package com.example.travelbuddy.ui.details

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R

/**
 * CountryDetailsActivity
 * Ecrã para exibir detalhes específicos de um país selecionado.
 * (Funcionalidade preparada para expansão futura: mostrar mapa detalhado, notas de viagem, etc.)
 */
class CountryDetailsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_country_details)
    }
}