package com.example.travelbuddy.ui.auth

import android.content.Context
import android.content.Intent
import android.graphics.Color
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
    private var isLoginMode = true // Variável para controlar se estamos a Entrar ou Registar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        updateUI() // Define o texto inicial
    }

    private fun setupListeners() {
        // 1. O BOTÃO GRANDE (Faz a ação dependendo do modo)
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && pass.isNotEmpty()) {
                if (isLoginMode) {
                    performLogin(email, pass)
                } else {
                    performRegister(email, pass)
                }
            } else {
                Toast.makeText(this, "Preenche todos os campos!", Toast.LENGTH_SHORT).show()
            }
        }

        // 2. O TEXTO PEQUENO (Alterna entre Login e Registo)
        binding.tvRegister.setOnClickListener {
            isLoginMode = !isLoginMode // Inverte o modo (True vira False e vice-versa)
            updateUI()
        }
    }

    // Atualiza os textos do ecrã para o utilizador perceber o que está a fazer
    private fun updateUI() {
        if (isLoginMode) {
            binding.btnLogin.text = "Entrar"
            binding.tvRegister.text = "Não tens conta? Cria uma aqui."
        } else {
            binding.btnLogin.text = "Registar Conta"
            binding.tvRegister.text = "Já tens conta? Faz Login aqui."
        }
    }

    private fun performLogin(email: String, pass: String) {
        val request = LoginRequest(email, pass)
        RetrofitClient.apiService.login(request).enqueue(object : Callback<TokenResponse> {
            override fun onResponse(call: Call<TokenResponse>, response: Response<TokenResponse>) {
                if (response.isSuccessful && response.body()?.token != null) {
                    val token = response.body()!!.token
                    getSharedPreferences("SessaoTravelBuddy", Context.MODE_PRIVATE)
                        .edit().putString("TOKEN", token).apply()

                    Toast.makeText(this@LoginActivity, "Bem-vindo de volta!", Toast.LENGTH_SHORT).show()
                    startActivity(Intent(this@LoginActivity, MainActivity::class.java))
                    finish()
                } else {
                    Toast.makeText(this@LoginActivity, "Email ou Password errados.", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<TokenResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Erro de ligação.", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun performRegister(email: String, pass: String) {
        val request = LoginRequest(email, pass)
        RetrofitClient.apiService.register(request).enqueue(object : Callback<TokenResponse> {
            override fun onResponse(call: Call<TokenResponse>, response: Response<TokenResponse>) {
                if (response.isSuccessful) {
                    // SUCESSO! Agora volta para o modo Login para ele entrar
                    Toast.makeText(this@LoginActivity, "Conta criada! Podes entrar.", Toast.LENGTH_LONG).show()
                    isLoginMode = true
                    updateUI()
                    // Opcional: Limpar a password
                    binding.etPassword.setText("")
                } else {
                    Toast.makeText(this@LoginActivity, "Erro: Este email já existe?", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<TokenResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Erro de rede.", Toast.LENGTH_SHORT).show()
            }
        })
    }
}