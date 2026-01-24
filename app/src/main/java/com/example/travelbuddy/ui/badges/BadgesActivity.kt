package com.example.travelbuddy.ui.badges

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.travelbuddy.R
import com.example.travelbuddy.data.remote.RetrofitClient
import com.example.travelbuddy.data.remote.model.BadgeDto
import com.example.travelbuddy.ui.countries.CountriesActivity
import com.example.travelbuddy.ui.home.MainActivity
import com.example.travelbuddy.ui.settings.SettingsActivity
import com.google.android.material.bottomnavigation.BottomNavigationView
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class BadgesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_badges)

        val recyclerView = findViewById<RecyclerView>(R.id.badgesRecyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 1. LER TOKEN (Igual ao que gravaste no LoginActivity)
        val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
        val token = sharedPref.getString("TOKEN", null)

        if (token != null) {
            // Envia "Bearer token" porque a API espera o split
            fetchBadges(recyclerView, "Bearer $token")
        } else {
            Toast.makeText(this, "Erro: Não estás logado!", Toast.LENGTH_SHORT).show()
        }

        setupBottomNav()
    }

    private fun fetchBadges(recyclerView: RecyclerView, token: String) {
        // Chama a API passando o Token no Header
        RetrofitClient.apiService.getBadges(token).enqueue(object : Callback<List<BadgeDto>> {
            override fun onResponse(call: Call<List<BadgeDto>>, response: Response<List<BadgeDto>>) {
                if (response.isSuccessful) {
                    val badges = response.body() ?: emptyList()
                    recyclerView.adapter = BadgesAdapter(badges)
                } else {
                    Toast.makeText(this@BadgesActivity, "Erro: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<BadgeDto>>, t: Throwable) {
                Toast.makeText(this@BadgesActivity, "Erro rede: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_badges

        bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    overridePendingTransition(0,0)
                    true
                }
                R.id.nav_countries -> {
                    startActivity(Intent(this, CountriesActivity::class.java))
                    overridePendingTransition(0,0)
                    true
                }
                R.id.nav_badges -> true
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    overridePendingTransition(0,0)
                    true
                }
                else -> false
            }
        }
    }
}