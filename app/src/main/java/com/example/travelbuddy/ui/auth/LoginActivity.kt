package com.example.travelbuddy.ui.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.MainActivity
import com.example.travelbuddy.data.remote.RetrofitClient
import com.example.travelbuddy.data.remote.model.LoginRequest
import com.example.travelbuddy.data.remote.model.TokenResponse
import com.example.travelbuddy.databinding.ActivityLoginBinding
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        // BOTÃO ENTRAR
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && pass.isNotEmpty()) {
                performLogin(email, pass)
            } else {
                Toast.makeText(this, "Preenche todos os campos!", Toast.LENGTH_SHORT).show()
            }
        }

        // LINK DE REGISTAR (Cria conta automaticamente para testar)
        binding.tvRegister.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && pass.isNotEmpty()) {
                performRegister(email, pass)
            } else {
                Toast.makeText(this, "Escreve um email e pass para criar conta!", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun performLogin(email: String, pass: String) {
        val request = LoginRequest(email, pass)

        RetrofitClient.apiService.login(request).enqueue(object : Callback<TokenResponse> {
            override fun onResponse(call: Call<TokenResponse>, response: Response<TokenResponse>) {
                if (response.isSuccessful && response.body()?.token != null) {
                    val token = response.body()!!.token

                    // GUARDAR TOKEN (Sessão)
                    val prefs = getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
                    prefs.edit().putString("TOKEN", token).apply()

                    Toast.makeText(this@LoginActivity, "Bem-vindo!", Toast.LENGTH_SHORT).show()

                    // Avançar para a Home
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Login falhou: Credenciais erradas", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<TokenResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Erro de ligação: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun performRegister(email: String, pass: String) {
        val request = LoginRequest(email, pass)

        RetrofitClient.apiService.register(request).enqueue(object : Callback<TokenResponse> {
            override fun onResponse(call: Call<TokenResponse>, response: Response<TokenResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@LoginActivity, "Conta criada! Agora faz Login.", Toast.LENGTH_LONG).show()
                } else {
                    Toast.makeText(this@LoginActivity, "Erro: Esse email já existe?", Toast.LENGTH_SHORT).show()
                }
            }

            override fun onFailure(call: Call<TokenResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Erro de rede", Toast.LENGTH_SHORT).show()
            }
        })
    }
}