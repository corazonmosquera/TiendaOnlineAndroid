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

class EditProductActivity : AppCompatActivity() {

    private lateinit var etProductName: TextInputEditText
    private lateinit var etProductDescription: TextInputEditText
    private lateinit var etProductPrice: TextInputEditText
    private lateinit var etProductImageUrl: TextInputEditText
    private lateinit var btnUpdateProduct: Button
    private var currentProduct: Product? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_product)

        initializeViews()

        // Obtener el producto de los extras del Intent
        currentProduct = intent.getSerializableExtra("PRODUCT_EXTRA") as? Product

        if (currentProduct == null) {
            Toast.makeText(this, "Error: No se pudo cargar el producto", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        populateFields()

        btnUpdateProduct.setOnClickListener {
            updateProduct()
        }
    }

    private fun initializeViews() {
        etProductName = findViewById(R.id.etProductName)
        etProductDescription = findViewById(R.id.etProductDescription)
        etProductPrice = findViewById(R.id.etProductPrice)
        etProductImageUrl = findViewById(R.id.etProductImageUrl)
        btnUpdateProduct = findViewById(R.id.btnUpdateProduct)
    }

    private fun populateFields() {
        currentProduct?.let {
            etProductName.setText(it.name)
            etProductDescription.setText(it.description)
            etProductPrice.setText(it.price.toString())
            etProductImageUrl.setText(it.imageUrl)
        }
    }

    private fun updateProduct() {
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

        val updatedProduct = currentProduct!!.copy(
            name = name,
            description = description,
            price = price,
            imageUrl = imageUrl
        )

        lifecycleScope.launch {
            val productDao = AppDatabase.getDatabase(applicationContext).productDao()
            productDao.update(updatedProduct)
            Toast.makeText(this@EditProductActivity, "Producto actualizado", Toast.LENGTH_SHORT).show()
            finish() // Cierra la actividad y vuelve a MainActivity
        }
    }
}
