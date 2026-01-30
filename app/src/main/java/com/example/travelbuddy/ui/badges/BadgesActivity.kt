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

/**
 * BadgesActivity
 * Ecrã responsável por exibir as conquistas (Gamification) do utilizador.
 *
 * Funcionalidades:
 * 1. Verifica a autenticação (Token JWT).
 * 2. Faz um pedido à API REST para obter a lista de medalhas.
 * 3. Exibe as medalhas numa lista dinâmica (RecyclerView), diferenciando bloqueadas de desbloqueadas.
 */
class BadgesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_badges)

        // Configuração da RecyclerView (Lista de elementos)
        val recyclerView = findViewById<RecyclerView>(R.id.badgesRecyclerView)
        // LinearLayoutManager organiza os itens numa lista vertical padrão
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 1. Ler o Token de Sessão guardado nas Preferências Partilhadas
        // (Necessário para a API saber quais as medalhas deste utilizador específico)
        val sharedPref = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
        val token = sharedPref.getString("TOKEN", null)

        if (token != null) {
            // Adiciona o prefixo "Bearer" conforme padrão de autenticação HTTP
            fetchBadges(recyclerView, "Bearer $token")
        } else {
            Toast.makeText(this, "Erro: Não estás logado!", Toast.LENGTH_SHORT).show()
        }

        setupBottomNav()
    }

    /**
     * Realiza o pedido assíncrono à API para obter as medalhas.
     * @param token Token de autenticação do utilizador.
     */
    private fun fetchBadges(recyclerView: RecyclerView, token: String) {
        RetrofitClient.apiService.getBadges(token).enqueue(object : Callback<List<BadgeDto>> {
            override fun onResponse(call: Call<List<BadgeDto>>, response: Response<List<BadgeDto>>) {
                if (response.isSuccessful) {
                    // Se sucesso, preenche a lista. Se vier null, usa uma lista vazia.
                    val badges = response.body() ?: emptyList()

                    // Define o Adaptador com os dados recebidos
                    recyclerView.adapter = BadgesAdapter(badges)
                } else {
                    Toast.makeText(this@BadgesActivity, "Erro ao carregar: ${response.code()}", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<List<BadgeDto>>, t: Throwable) {
                // Tratamento de erro de rede (Ex: Sem internet ou servidor em baixo)
                Toast.makeText(this@BadgesActivity, "Erro rede: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    /**
     * Configuração da Barra de Navegação Inferior.
     * Gere a troca entre ecrãs e limpa a pilha de atividades.
     */
    private fun setupBottomNav() {
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.selectedItemId = R.id.nav_badges

        bottomNav.setOnItemSelectedListener { item ->
            // Se clicar no botão da página atual, não faz nada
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
                overridePendingTransition(0,0) // Sem animação
                finish()
            }
            true
        }
    }
}