package com.example.tiendaonline

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tiendaonline.adapters.ProductAdapter
import com.example.tiendaonline.data.local.AppDatabase
import com.example.tiendaonline.models.CartItem
import com.example.tiendaonline.models.Product
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var productAdapter: ProductAdapter
    private lateinit var fabAddProduct: FloatingActionButton
    private lateinit var btnViewCart: ImageButton
    private lateinit var toolbar: Toolbar
    private val productDao by lazy { AppDatabase.getDatabase(this).productDao() }
    private val cartDao by lazy { AppDatabase.getDatabase(this).cartDao() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar vistas
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)
        recyclerView = findViewById(R.id.rvProducts)
        fabAddProduct = findViewById(R.id.fabAddProduct)
        btnViewCart = findViewById(R.id.btnViewCart)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Configurar listeners
        fabAddProduct.setOnClickListener {
            val intent = Intent(this, AddProductActivity::class.java)
            startActivity(intent)
        }
        btnViewCart.setOnClickListener {
            val intent = Intent(this, CartActivity::class.java)
            startActivity(intent)
        }

        // Poblar la base de datos con datos de prueba si está vacía
        lifecycleScope.launch {
            if (productDao.getAllProducts().first().isEmpty()) {
                seedDatabase()
            }
        }

        // Observar los cambios en la base de datos y actualizar el adaptador
        lifecycleScope.launch {
            productDao.getAllProducts().collect { productList ->
                setupRecyclerView(productList)
            }
        }
    }

    private fun setupRecyclerView(productList: List<Product>) {
        productAdapter = ProductAdapter(
            productList,
            onProductClick = { product ->
                // Manejar el clic normal (ej. ver detalles)
                Toast.makeText(this, "Clic en: ${product.name}", Toast.LENGTH_SHORT).show()
            },
            onProductLongClick = { product ->
                // Manejar el clic largo (mostrar opciones)
                showProductOptionsDialog(product)
            },
            onAddToCartClick = { product ->
                // Manejar el clic en "Añadir al Carrito"
                addToCart(product)
            }
        )
        recyclerView.adapter = productAdapter
    }

    /**
     * Añade un producto al carrito de compras.
     */
    private fun addToCart(product: Product) {
        lifecycleScope.launch {
            val existingCartItem = cartDao.getCartItemByProductId(product.id)

            if (existingCartItem != null) {
                // Si el producto ya está en el carrito, aumenta la cantidad
                existingCartItem.quantity++
                cartDao.update(existingCartItem)
            } else {
                // Si es un producto nuevo, lo añade al carrito
                val newCartItem = CartItem(
                    productId = product.id,
                    productName = product.name,
                    productPrice = product.price,
                    quantity = 1
                )
                cartDao.insert(newCartItem)
            }
            Toast.makeText(this@MainActivity, "\'${product.name}\' añadido al carrito", Toast.LENGTH_SHORT).show()
        }
    }

    /**
     * Muestra un diálogo con opciones para un producto (Editar, Eliminar).
     */
    private fun showProductOptionsDialog(product: Product) {
        val options = arrayOf("Editar", "Eliminar")

        AlertDialog.Builder(this)
            .setTitle(product.name)
            .setItems(options) { _, which ->
                when (which) {
                    0 -> { // Editar
                        val intent = Intent(this, EditProductActivity::class.java).apply {
                            putExtra("PRODUCT_EXTRA", product)
                        }
                        startActivity(intent)
                    }
                    1 -> { // Eliminar
                        showDeleteConfirmationDialog(product)
                    }
                }
            }
            .show()
    }

    /**
     * Muestra un diálogo de confirmación antes de eliminar un producto.
     */
    private fun showDeleteConfirmationDialog(product: Product) {
        AlertDialog.Builder(this)
            .setTitle("Confirmar eliminación")
            .setMessage("¿Estás seguro de que deseas eliminar '${product.name}'?")
            .setPositiveButton("Eliminar") { _, _ ->
                lifecycleScope.launch {
                    productDao.delete(product)
                    Toast.makeText(this@MainActivity, "Producto eliminado", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }

    /**
     * Inserta datos de prueba en la base de datos.
     */
    private suspend fun seedDatabase() {
        val dummyProducts = listOf(
            Product(name = "Laptop Pro", description = "Potente laptop para profesionales", price = 2500000.0, imageUrl = "https://picsum.photos/id/1/400/300"),
            Product(name = "Smartphone X", description = "El último smartphone con la mejor cámara", price = 1800000.0, imageUrl = "https://picsum.photos/id/12/400/300"),
            Product(name = "Auriculares Inalámbricos", description = "Sonido de alta fidelidad sin cables", price = 350000.0, imageUrl = "https://picsum.photos/id/1082/400/300"),
            Product(name = "Teclado Mecánico", description = "La mejor experiencia para escribir y jugar", price = 450000.0, imageUrl = "https://picsum.photos/id/211/400/300"),
            Product(name = "Monitor 4K", description = "Imágenes nítidas y colores vibrantes", price = 1200000.0, imageUrl = "https://picsum.photos/id/249/400/300"),
            Product(name = "Mouse Gamer", description = "Precisión y velocidad para tus juegos", price = 250000.0, imageUrl = "https://picsum.photos/id/450/400/300")
        )
        dummyProducts.forEach { productDao.insert(it) }
    }
}
