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

        // Ler Token das SharedPreferences "SessaoTravelBuddy"
        val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
        val token = sharedPref.getString("TOKEN", null)

        if (token != null) {
            fetchBadges(recyclerView, "Bearer $token")
        } else {
            Toast.makeText(this, "Erro: Não estás logado!", Toast.LENGTH_SHORT).show()
        }

        setupBottomNav()
    }

    private fun fetchBadges(recyclerView: RecyclerView, token: String) {
        RetrofitClient.apiService.getBadges(token).enqueue(object : Callback<List<BadgeDto>> {
            override fun onResponse(call: Call<List<BadgeDto>>, response: Response<List<BadgeDto>>) {
                if (response.isSuccessful) {
                    val badges = response.body() ?: emptyList()
                    recyclerView.adapter = BadgesAdapter(badges) // Certifica-te que tens a classe BadgesAdapter criada
                } else {
                    Toast.makeText(this@BadgesActivity, "Erro ao carregar: ${response.code()}", Toast.LENGTH_SHORT).show()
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

        bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId == R.id.nav_badges) return@setOnItemSelectedListener true

            val intent = when (item.itemId) {
                R.id.nav_home -> Intent(this, MainActivity::class.java)
                R.id.nav_countries -> Intent(this, CountriesActivity::class.java)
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