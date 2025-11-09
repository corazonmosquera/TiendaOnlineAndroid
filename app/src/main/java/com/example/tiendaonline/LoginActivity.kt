package com.example.tiendaonline

import android.content.Intent
import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class LoginActivity : AppCompatActivity() {

    // Declaración de componentes UI
    private lateinit var tilEmail: TextInputLayout
    private lateinit var etEmail: TextInputEditText
    private lateinit var tilPassword: TextInputLayout
    private lateinit var etPassword: TextInputEditText
    private lateinit var cbRememberMe: CheckBox
    private lateinit var tvForgotPassword: TextView
    private lateinit var btnLogin: Button
    private lateinit var tvGoToRegister: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Inicializar componentes
        initializeViews()

        // Configurar listeners
        setupClickListeners()
    }

    /**
     * Inicializa las referencias a los componentes de la UI
     */
    private fun initializeViews() {
        tilEmail = findViewById(R.id.tilEmail)
        etEmail = findViewById(R.id.etEmail)
        tilPassword = findViewById(R.id.tilPassword)
        etPassword = findViewById(R.id.etPassword)
        cbRememberMe = findViewById(R.id.cbRememberMe)
        tvForgotPassword = findViewById(R.id.tvForgotPassword)
        btnLogin = findViewById(R.id.btnLogin)
        tvGoToRegister = findViewById(R.id.tvGoToRegister)
    }

    /**
     * Configura los listeners de los componentes
     */
    private fun setupClickListeners() {
        // Botón de Login
        btnLogin.setOnClickListener {
            if (validateFields()) {
                performLogin()
            }
        }

        // Link para ir a Registro
        tvGoToRegister.setOnClickListener {
            navigateToRegister()
        }

        // Link de "Olvidé mi contraseña"
        tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Funcionalidad próximamente", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Valida los campos del formulario de login
     * @return true si los campos son válidos
     */
    private fun validateFields(): Boolean {
        var isValid = true
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        // Limpiar errores previos
        tilEmail.error = null
        tilPassword.error = null

        // Validar email
        if (email.isEmpty()) {
            tilEmail.error = getString(R.string.error_empty_field)
            isValid = false
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.error = getString(R.string.error_invalid_email)
            isValid = false
        }

        // Validar contraseña
        if (password.isEmpty()) {
            tilPassword.error = getString(R.string.error_empty_field)
            isValid = false
        }

        return isValid
    }

    /**
     * Realiza el proceso de inicio de sesión
     */
    private fun performLogin() {
        val email = etEmail.text.toString().trim()
        val password = etPassword.text.toString()

        // Obtener datos guardados de SharedPreferences
        val sharedPreferences = getSharedPreferences("TiendaPrefs", MODE_PRIVATE)
        val savedEmail = sharedPreferences.getString("userEmail", null)
        val savedPassword = sharedPreferences.getString("userPassword", null)

        // Verificar credenciales
        if (email == savedEmail && password == savedPassword) {
            // Guardar el estado de la sesión si "Recordar sesión" está marcado
            if (cbRememberMe.isChecked) {
                sharedPreferences.edit {
                    putBoolean("isLoggedIn", true)
                }
            }

            // Mostrar mensaje y navegar al perfil
            Toast.makeText(this, getString(R.string.success_login), Toast.LENGTH_SHORT).show()
            navigateToProfile()
        } else {
            // Credenciales incorrectas
            Toast.makeText(this, getString(R.string.error_invalid_credentials), Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Navega hacia la pantalla de Registro
     */
    private fun navigateToRegister() {
        val intent = Intent(this, RegisterActivity::class.java)
        startActivity(intent)
        finish() // Finaliza LoginActivity para que no quede en el back stack
    }

    /**
     * Navega hacia la pantalla de Perfil
     */
    private fun navigateToProfile() {
        val intent = Intent(this, ProfileActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
