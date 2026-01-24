package com.example.travelbuddy.ui.countries

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R
import com.example.travelbuddy.data.remote.RetrofitClient // O teu objeto
import com.example.travelbuddy.data.remote.model.CountryDto
import com.example.travelbuddy.ui.badges.BadgesActivity
import com.example.travelbuddy.ui.home.MainActivity
import com.example.travelbuddy.ui.settings.SettingsActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class CountriesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_countries)

        val listView = findViewById<ListView>(R.id.countriesListView)

        // CORREÇÃO AQUI: Usar 'apiService' em vez de 'instance'
        RetrofitClient.apiService.getCountries().enqueue(object : Callback<List<CountryDto>> {
            override fun onResponse(call: Call<List<CountryDto>>, response: Response<List<CountryDto>>) {
                if (response.isSuccessful) {
                    val countries = response.body() ?: emptyList()

                    val adapter = ArrayAdapter(
                        this@CountriesActivity,
                        android.R.layout.simple_list_item_1,
                        countries
                    )
                    listView.adapter = adapter

                    listView.setOnItemClickListener { _, _, position, _ ->
                        val selectedCountry = countries[position]
                        Toast.makeText(applicationContext, "Selecionaste: ${selectedCountry.name}", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(applicationContext, "Erro ao carregar: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<CountryDto>>, t: Throwable) {
                Toast.makeText(applicationContext, "Erro rede: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })

        setupBottomNav()
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_countries
        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> { startActivity(Intent(this, MainActivity::class.java)); overridePendingTransition(0,0); true }
                R.id.nav_countries -> true
                R.id.nav_badges -> { startActivity(Intent(this, BadgesActivity::class.java)); overridePendingTransition(0,0); true }
                R.id.nav_settings -> { startActivity(Intent(this, SettingsActivity::class.java)); overridePendingTransition(0,0); true }
                else -> false
            }
        }
    }
}