package com.example.travelbuddy.ui.home

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import com.example.travelbuddy.R
import com.example.travelbuddy.databinding.ActivityMainBinding
import com.example.travelbuddy.ui.badges.BadgesActivity
import com.example.travelbuddy.ui.countries.CountriesActivity
import com.example.travelbuddy.ui.settings.SettingsActivity
import java.util.Locale

/**
 * MainActivity
 * Ecrã principal da aplicação.
 * * Funcionalidades:
 * 1. Navegação principal (BottomNavigation).
 * 2. Implementação de HARDWARE: GPS / Geolocalização.
 * * Autores: Telmo & Antonio
 */
class MainActivity : AppCompatActivity(), LocationListener {

    private lateinit var binding: ActivityMainBinding
    private lateinit var locationManager: LocationManager
    private val locationPermissionCode = 2

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupBottomNavigation()

        // Iniciar obtenção de coordenadas GPS
        getLocation()
    }

    /**
     * Configura a barra de navegação inferior.
     * Gere a troca entre Activities limpando a pilha (Back Stack) para evitar acumulação de janelas.
     */
    private fun setupBottomNavigation() {
        binding.bottomNav.selectedItemId = R.id.nav_home

        binding.bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId == R.id.nav_home) return@setOnItemSelectedListener true

            val intent = when (item.itemId) {
                R.id.nav_countries -> Intent(this, CountriesActivity::class.java)
                R.id.nav_badges -> Intent(this, BadgesActivity::class.java)
                R.id.nav_settings -> Intent(this, SettingsActivity::class.java)
                else -> null
            }

            if (intent != null) {
                // Flags para limpar o histórico de navegação ao trocar de aba
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                overridePendingTransition(0, 0) // Transição imediata
                finish()
            }
            true
        }
    }

    /**
     * HARDWARE: GPS
     * Verifica permissões e solicita atualizações de localização ao sistema.
     */
    private fun getLocation() {
        locationManager = getSystemService(Context.LOCATION_SERVICE) as LocationManager

        if ((ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED)) {
            ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), locationPermissionCode)
        } else {
            // Tenta obter via GPS
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000L, 5f, this)
            // Fallback: Tenta obter via Rede (Wi-Fi/Dados) se o GPS falhar
            if (locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)) {
                locationManager.requestLocationUpdates(LocationManager.NETWORK_PROVIDER, 5000L, 5f, this)
            }
        }
    }

    /**
     * Callback chamado quando a localização é alterada/encontrada.
     * Usa Geocoder para converter Latitude/Longitude em morada legível (Engenharia Reversa).
     */
    override fun onLocationChanged(location: Location) {
        val lat = location.latitude
        val long = location.longitude
        try {
            val geocoder = Geocoder(this, Locale.getDefault())
            val addresses = geocoder.getFromLocation(lat, long, 1)

            if (addresses != null && addresses.isNotEmpty()) {
                val address = addresses[0]
                val place = address.locality ?: address.subLocality ?: address.adminArea
                val country = address.countryName

                // Atualiza a UI com a localização atual
                binding.tvHome.text = "📍 $place, $country"

                // Poupa bateria: remove updates após encontrar a primeira localização
                locationManager.removeUpdates(this)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            binding.tvHome.text = "📍 $lat, $long"
        }
    }

    // Callbacks obrigatórios da interface LocationListener
    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == locationPermissionCode) {
            if (grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                getLocation()
            } else {
                Toast.makeText(this, "Permissão de GPS necessária", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
    override fun onProviderEnabled(provider: String) {}
    override fun onProviderDisabled(provider: String) {}
}