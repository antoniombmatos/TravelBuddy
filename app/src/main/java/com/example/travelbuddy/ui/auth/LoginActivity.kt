package com.example.travelbuddy.ui.auth

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.travelbuddy.data.remote.RetrofitClient
import com.example.travelbuddy.data.remote.model.LoginRequest
import com.example.travelbuddy.data.remote.model.TokenResponse
import com.example.travelbuddy.databinding.ActivityLoginBinding
import com.example.travelbuddy.ui.home.MainActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private var isLoginMode = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
        updateUI()
    }

    private fun setupListeners() {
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

        binding.tvRegister.setOnClickListener {
            isLoginMode = !isLoginMode
            updateUI()
        }
    }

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

                    // Guardar Token (Importante: Nome igual ao usado nos Badges)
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
                Toast.makeText(this@LoginActivity, "Erro de ligação: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    private fun performRegister(email: String, pass: String) {
        val request = LoginRequest(email, pass)
        RetrofitClient.apiService.register(request).enqueue(object : Callback<TokenResponse> {
            override fun onResponse(call: Call<TokenResponse>, response: Response<TokenResponse>) {
                if (response.isSuccessful) {
                    Toast.makeText(this@LoginActivity, "Conta criada! Podes entrar.", Toast.LENGTH_LONG).show()
                    isLoginMode = true
                    updateUI()
                    binding.etPassword.setText("")
                } else {
                    Toast.makeText(this@LoginActivity, "Erro: Este email já existe?", Toast.LENGTH_SHORT).show()
                }
            }
            override fun onFailure(call: Call<TokenResponse>, t: Throwable) {
                Toast.makeText(this@LoginActivity, "Erro de rede: ${t.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }
}