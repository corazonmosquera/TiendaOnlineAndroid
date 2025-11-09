package com.example.tiendaonline

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

/**
 * Activity de Registro
 * Permite a nuevos usuarios crear una cuenta
 * Incluye validaciones de campos
 */
class RegisterActivity : AppCompatActivity() {

    // Declaración de componentes UI
    private lateinit var tilFullName: TextInputLayout
    private lateinit var etFullName: TextInputEditText
    private lateinit var tilEmail: TextInputLayout
    private lateinit var etEmail: TextInputEditText
    private lateinit var tilPhone: TextInputLayout
    private lateinit var etPhone: TextInputEditText
    private lateinit var tilPassword: TextInputLayout
    private lateinit var etPassword: TextInputEditText
    private lateinit var tilConfirmPassword: TextInputLayout
    private lateinit var etConfirmPassword: TextInputEditText
    private lateinit var btnRegister: Button
    private lateinit var tvGoToLogin: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        // Inicializar componentes
        initializeViews()

        // Configurar listeners
        setupClickListeners()
    }

    /**
     * Inicializa las referencias a los componentes de la UI
     */
    private fun initializeViews() {
        tilFullName = findViewById(R.id.tilFullName)
        etFullName = findViewById(R.id.etFullName)
        tilEmail = findViewById(R.id.tilEmail)
        etEmail = findViewById(R.id.etEmail)
        tilPhone = findViewById(R.id.tilPhone)
        etPhone = findViewById(R.id.etPhone)
        tilPassword = findViewById(R.id.tilPassword)
        etPassword = findViewById(R.id.etPassword)
        tilConfirmPassword = findViewById(R.id.tilConfirmPassword)
        etConfirmPassword = findViewById(R.id.etConfirmPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvGoToLogin = findViewById(R.id.tvGoToLogin)
    }

    /**
     * Configura los listeners de los componentes
     */
    private fun setupClickListeners() {
        // Botón de registro
        btnRegister.setOnClickListener {
            if (validateFields()) {
                performRegister()
            }
        }

        // Link para ir a Login
        tvGoToLogin.setOnClickListener {
            navigateToLogin()
        }
    }

    /**
     * Valida todos los campos del formulario
     * @return true si todos los campos son válidos
     */
    private fun validateFields(): Boolean {
        var isValid = true

        // Obtener valores de los campos
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString()
        val confirmPassword = etConfirmPassword.text.toString()

        // Limpiar errores previos
        tilFullName.error = null
        tilEmail.error = null
        tilPhone.error = null
        tilPassword.error = null
        tilConfirmPassword.error = null

        // Validar nombre completo
        if (fullName.isEmpty()) {
            tilFullName.error = getString(R.string.error_empty_field)
            isValid = false
        }

        // Validar email
        if (email.isEmpty()) {
            tilEmail.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = getString(R.string.error_invalid_email)
            isValid = false
        }

        // Validar teléfono (10 dígitos)
        if (phone.isEmpty()) {
            tilPhone.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (phone.length != 10 || !phone.all { it.isDigit() }) {
            tilPhone.error = getString(R.string.error_invalid_phone)
            isValid = false
        }

        // Validar contraseña (mínimo 8 caracteres)
        if (password.isEmpty()) {
            tilPassword.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (password.length < 8) {
            tilPassword.error = getString(R.string.error_short_password)
            isValid = false
        }

        // Validar confirmación de contraseña
        if (confirmPassword.isEmpty()) {
            tilConfirmPassword.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (password != confirmPassword) {
            tilConfirmPassword.error = getString(R.string.error_password_mismatch)
            isValid = false
        }

        return isValid
    }

    /**
     * Realiza el proceso de registro (simulado)
     * En una app real, aquí se enviarían los datos a un servidor
     */
    private fun performRegister() {
        // Obtener datos del formulario
        val fullName = etFullName.text.toString().trim()
        val email = etEmail.text.toString().trim()
        val phone = etPhone.text.toString().trim()
        val password = etPassword.text.toString()

        // Simular guardado de datos en SharedPreferences
        getSharedPreferences("TiendaPrefs", MODE_PRIVATE).edit {
            putString("userName", fullName)
            putString("userEmail", email)
            putString("userPhone", phone)
            putString("userPassword", password)
            putBoolean("isLoggedIn", true)
        }

        // Mostrar mensaje de éxito
        Toast.makeText(this, getString(R.string.success_register), Toast.LENGTH_SHORT).show()

        // Navegar al perfil
        navigateToProfile()
    }

    /**
     * Navega hacia la pantalla de Login
     */
    private fun navigateToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    /**
     * Navega hacia la pantalla de Perfil
     */
    private fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        // Limpiar el back stack para que no se pueda volver atrás
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
