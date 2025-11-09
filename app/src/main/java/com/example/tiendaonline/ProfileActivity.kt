package com.example.tiendaonline

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import de.hdodenhof.circleimageview.CircleImageView

/**
 * Activity de Perfil de Usuario
 * Muestra la información del usuario y opciones de navegación
 * Permite cerrar sesión
 */
class ProfileActivity : AppCompatActivity() {

    // Declaración de componentes UI
    private lateinit var ivProfilePicture: CircleImageView
    private lateinit var tvUserName: TextView
    private lateinit var tvUserEmail: TextView
    private lateinit var tvUserPhone: TextView
    private lateinit var tvMemberSince: TextView
    private lateinit var cardMyOrders: CardView
    private lateinit var cardFavorites: CardView
    private lateinit var cardAddresses: CardView
    private lateinit var cardPaymentMethods: CardView
    private lateinit var cardSettings: CardView
    private lateinit var cardHelp: CardView
    private lateinit var btnLogout: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Inicializar componentes
        initializeViews()

        // Cargar datos del usuario
        loadUserData()

        // Configurar listeners
        setupClickListeners()
    }

    /**
     * Inicializa las referencias a los componentes de la UI
     */
    private fun initializeViews() {
        ivProfilePicture = findViewById(R.id.ivProfilePicture)
        tvUserName = findViewById(R.id.tvUserName)
        tvUserEmail = findViewById(R.id.tvUserEmail)
        tvUserPhone = findViewById(R.id.tvUserPhone)
        tvMemberSince = findViewById(R.id.tvMemberSince)
        cardMyOrders = findViewById(R.id.cardMyOrders)
        cardFavorites = findViewById(R.id.cardFavorites)
        cardAddresses = findViewById(R.id.cardAddresses)
        cardPaymentMethods = findViewById(R.id.cardPaymentMethods)
        cardSettings = findViewById(R.id.cardSettings)
        cardHelp = findViewById(R.id.cardHelp)
        btnLogout = findViewById(R.id.btnLogout)
    }

    /**
     * Carga los datos del usuario desde SharedPreferences
     */
    private fun loadUserData() {
        val sharedPreferences = getSharedPreferences("TiendaPrefs", MODE_PRIVATE)

        // Obtener datos guardados
        val userName = sharedPreferences.getString("userName", "Usuario")
        val userEmail = sharedPreferences.getString("userEmail", "email@ejemplo.com")
        val userPhone = sharedPreferences.getString("userPhone", "0000000000")

        // Mostrar datos en la UI
        tvUserName.text = userName
        tvUserEmail.text = userEmail
        tvUserPhone.text = formatPhoneNumber(userPhone ?: "")

        // Fecha de registro (simulada)
        tvMemberSince.text = "${getString(R.string.profile_member_since)} Noviembre 2025"
    }

    /**
     * Formatea el número de teléfono para mejor visualización
     */
    private fun formatPhoneNumber(phone: String): String {
        return if (phone.length == 10) {
            "(${phone.substring(0, 3)}) ${phone.substring(3, 6)}-${phone.substring(6)}"
        } else {
            phone
        }
    }

    /**
     * Configura los listeners de todos los componentes
     */
    private fun setupClickListeners() {
        // Card Mis Pedidos
        cardMyOrders.setOnClickListener {
            showComingSoonMessage("Mis Pedidos")
        }

        // Card Favoritos
        cardFavorites.setOnClickListener {
            showComingSoonMessage("Favoritos")
        }

        // Card Direcciones
        cardAddresses.setOnClickListener {
            showComingSoonMessage("Direcciones")
        }

        // Card Métodos de Pago
        cardPaymentMethods.setOnClickListener {
            showComingSoonMessage("Métodos de Pago")
        }

        // Card Configuración
        cardSettings.setOnClickListener {
            showComingSoonMessage("Configuración")
        }

        // Card Ayuda
        cardHelp.setOnClickListener {
            showComingSoonMessage("Centro de Ayuda")
        }

        // Botón Cerrar Sesión
        btnLogout.setOnClickListener {
            showLogoutConfirmationDialog()
        }

        // Click en foto de perfil
        ivProfilePicture.setOnClickListener {
            Toast.makeText(this, "Cambiar foto de perfil próximamente", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Muestra un mensaje de "Próximamente" para funcionalidades no implementadas
     */
    private fun showComingSoonMessage(feature: String) {
        Toast.makeText(
            this,
            "$feature - Funcionalidad próximamente",
            Toast.LENGTH_SHORT
        ).show()
    }

    /**
     * Muestra un diálogo de confirmación para cerrar sesión
     */
    private fun showLogoutConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Cerrar Sesión")
            .setMessage("¿Estás seguro de que deseas cerrar sesión?")
            .setPositiveButton("Sí") { _, _ ->
                performLogout()
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    /**
     * Realiza el cierre de sesión
     */
    private fun performLogout() {
        // Limpiar SharedPreferences
        val sharedPreferences = getSharedPreferences("TiendaPrefs", MODE_PRIVATE)
        val editor = sharedPreferences.edit()
        editor.putBoolean("isLoggedIn", false)
        editor.putBoolean("rememberMe", false)
        editor.apply()

        // Mostrar mensaje
        Toast.makeText(this, getString(R.string.success_logout), Toast.LENGTH_SHORT).show()

        // Navegar a Welcome
        val intent = Intent(this, WelcomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    /**
     * Sobrescribir onBackPressed para evitar salir accidentalmente
     */
    override fun onBackPressed() {
        // Mostrar confirmación
        AlertDialog.Builder(this)
            .setTitle("Salir")
            .setMessage("¿Deseas salir de la aplicación?")
            .setPositiveButton("Sí") { _, _ ->
                finishAffinity()
            }
            .setNegativeButton("No", null)
            .show()
    }
}