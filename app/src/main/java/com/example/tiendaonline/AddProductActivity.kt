package com.example.tiendaonline

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tiendaonline.data.local.AppDatabase
import com.example.tiendaonline.models.Product
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.launch

class AddProductActivity : AppCompatActivity() {

    private lateinit var etProductName: TextInputEditText
    private lateinit var etProductDescription: TextInputEditText
    private lateinit var etProductPrice: TextInputEditText
    private lateinit var etProductImageUrl: TextInputEditText
    private lateinit var btnSaveProduct: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_product)

        initializeViews()

        btnSaveProduct.setOnClickListener {
            saveProduct()
        }
    }

    private fun initializeViews() {
        etProductName = findViewById(R.id.etProductName)
        etProductDescription = findViewById(R.id.etProductDescription)
        etProductPrice = findViewById(R.id.etProductPrice)
        etProductImageUrl = findViewById(R.id.etProductImageUrl)
        btnSaveProduct = findViewById(R.id.btnSaveProduct)
    }

    private fun saveProduct() {
        val name = etProductName.text.toString().trim()
        val description = etProductDescription.text.toString().trim()
        val priceText = etProductPrice.text.toString().trim()
        val imageUrl = etProductImageUrl.text.toString().trim()

        if (name.isEmpty() || description.isEmpty() || priceText.isEmpty() || imageUrl.isEmpty()) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show()
            return
        }

        val price = priceText.toDoubleOrNull()
        if (price == null) {
            Toast.makeText(this, "Por favor, introduce un precio válido", Toast.LENGTH_SHORT).show()
            return
        }

        val product = Product(name = name, description = description, price = price, imageUrl = imageUrl)

        lifecycleScope.launch {
            val productDao = AppDatabase.getDatabase(applicationContext).productDao()
            productDao.insert(product)
            Toast.makeText(this@AddProductActivity, "Producto guardado", Toast.LENGTH_SHORT).show()
            finish() // Cierra la actividad y vuelve a MainActivity
        }
    }
}
