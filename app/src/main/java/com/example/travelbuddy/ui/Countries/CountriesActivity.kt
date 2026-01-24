package com.example.travelbuddy.ui.countries

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.R
import com.example.travelbuddy.data.remote.RetrofitClient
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

        // 1. Obter Token (com o nome correto do SharedPreferences)
        val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
        val token = sharedPref.getString("TOKEN", null)
        val authHeader = if (token != null) "Bearer $token" else null

        // 2. Carregar Lista Inicial
        loadCountries(listView, authHeader)

        // 3. Clique para Visitar
        listView.setOnItemClickListener { _, _, position, _ ->
            val adapter = listView.adapter as ArrayAdapter<CountryDto>
            val country = adapter.getItem(position)

            if (country != null && token != null) {
                if (country.isVisited == true) {
                    Toast.makeText(this, "Já visitaste ${country.name}!", Toast.LENGTH_SHORT).show()
                } else {
                    // Visitar País
                    visitCountry(country.id, "Bearer $token") {
                        // Sucesso: Recarregar lista para mostrar o ✅
                        loadCountries(listView, authHeader)
                        Toast.makeText(this, "Check-in em ${country.name}!", Toast.LENGTH_SHORT).show()
                    }
                }
            } else if (token == null) {
                Toast.makeText(this, "Faz login para visitares países!", Toast.LENGTH_SHORT).show()
            }
        }

        setupBottomNav()
    }

    private fun loadCountries(listView: ListView, token: String?) {
        RetrofitClient.apiService.getCountries(token).enqueue(object : Callback<List<CountryDto>> {
            override fun onResponse(call: Call<List<CountryDto>>, response: Response<List<CountryDto>>) {
                if (response.isSuccessful) {
                    val countries = response.body() ?: emptyList()
                    val adapter = ArrayAdapter(this@CountriesActivity, android.R.layout.simple_list_item_1, countries)
                    listView.adapter = adapter
                } else {
                    Toast.makeText(applicationContext, "Erro: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<List<CountryDto>>, t: Throwable) {
                Toast.makeText(applicationContext, "Erro rede: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun visitCountry(countryId: Int, token: String, onSuccess: () -> Unit) {
        val body = mapOf("country_id" to countryId)
        RetrofitClient.apiService.visitCountry(token, body).enqueue(object : Callback<Void> {
            override fun onResponse(call: Call<Void>, response: Response<Void>) {
                if (response.isSuccessful) onSuccess()
            }
            override fun onFailure(call: Call<Void>, t: Throwable) {
                Toast.makeText(applicationContext, "Erro ao visitar: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_countries

        bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId == R.id.nav_countries) return@setOnItemSelectedListener true

            val intent = when (item.itemId) {
                R.id.nav_home -> Intent(this, MainActivity::class.java)
                R.id.nav_badges -> Intent(this, BadgesActivity::class.java)
                R.id.nav_settings -> Intent(this, SettingsActivity::class.java)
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