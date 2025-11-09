package com.example.tiendaonline

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

/**
 * Activity de Splash Screen
 * Muestra el logo de la aplicación durante 3 segundos antes de navegar
 * a la pantalla de bienvenida
 */
class SplashActivity : AppCompatActivity() {

    // Constante para el tiempo de duración del splash (3 segundos)
    private val SPLASH_DURATION = 3000L

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Verificar si el usuario ya tiene sesión iniciada
        checkUserSession()
    }

    /**
     * Verifica si existe una sesión activa guardada en SharedPreferences
     * Si existe, redirige al perfil. Si no, redirige a bienvenida
     */
    private fun checkUserSession() {
        // Handler para ejecutar la navegación después del delay
        Handler(Looper.getMainLooper()).postDelayed({
            // Obtener SharedPreferences
            val sharedPreferences = getSharedPreferences("TiendaPrefs", MODE_PRIVATE)
            val isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false)

            // Decidir a qué pantalla navegar
            val intent = if (isLoggedIn) {
                // Si hay sesión activa, ir directo al perfil
                Intent(this, ProfileActivity::class.java)
            } else {
                // Si no hay sesión, ir a bienvenida
                Intent(this, WelcomeActivity::class.java)
            }

            // Iniciar la siguiente actividad
            startActivity(intent)

            // Finalizar el splash para que no se pueda volver con el botón atrás
            finish()
        }, SPLASH_DURATION)
    }

    /**
     * Sobrescribir onBackPressed para evitar que se pueda cerrar el splash
     */
    override fun onBackPressed() {
        // No hacer nada - deshabilita el botón de retroceso
    }
}