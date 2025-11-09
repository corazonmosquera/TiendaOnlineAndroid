package com.example.tiendaonline

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tiendaonline.adapters.CartAdapter
import com.example.tiendaonline.data.local.AppDatabase
import com.example.tiendaonline.models.CartItem
import kotlinx.coroutines.launch

class CartActivity : AppCompatActivity() {

    private lateinit var rvCartItems: RecyclerView
    private lateinit var tvTotalPrice: TextView
    private lateinit var tvEmptyCart: TextView
    private lateinit var btnCheckout: Button
    private lateinit var cartAdapter: CartAdapter
    private val cartDao by lazy { AppDatabase.getDatabase(this).cartDao() }
    private var currentCartItems: List<CartItem> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        initializeViews()
        setupRecyclerView()

        observeCartItems()

        btnCheckout.setOnClickListener {
            if (currentCartItems.isNotEmpty()) {
                showCheckoutConfirmationDialog()
            } else {
                Toast.makeText(this, "Tu carrito está vacío", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initializeViews() {
        rvCartItems = findViewById(R.id.rvCartItems)
        tvTotalPrice = findViewById(R.id.tvTotalPrice)
        tvEmptyCart = findViewById(R.id.tvEmptyCart)
        btnCheckout = findViewById(R.id.btnCheckout)
    }

    private fun setupRecyclerView() {
        rvCartItems.layoutManager = LinearLayoutManager(this)
        cartAdapter = CartAdapter(emptyList(),
            onIncrease = { cartItem -> increaseQuantity(cartItem) },
            onDecrease = { cartItem -> decreaseQuantity(cartItem) },
            onRemove = { cartItem -> removeItem(cartItem) })
        rvCartItems.adapter = cartAdapter
    }

    private fun observeCartItems() {
        lifecycleScope.launch {
            cartDao.getAllCartItems().collect { cartItems ->
                currentCartItems = cartItems // Guardar la lista actual
                if (cartItems.isEmpty()) {
                    tvEmptyCart.visibility = View.VISIBLE
                    rvCartItems.visibility = View.GONE
                } else {
                    tvEmptyCart.visibility = View.GONE
                    rvCartItems.visibility = View.VISIBLE
                }
                cartAdapter.updateItems(cartItems)
                updateTotalPrice(cartItems)
            }
        }
    }

    private fun updateTotalPrice(cartItems: List<CartItem>) {
        val totalPrice = cartItems.sumOf { it.productPrice * it.quantity }
        tvTotalPrice.text = String.format("$%.2f", totalPrice)
    }

    private fun increaseQuantity(cartItem: CartItem) {
        lifecycleScope.launch {
            cartItem.quantity++
            cartDao.update(cartItem)
        }
    }

    private fun decreaseQuantity(cartItem: CartItem) {
        lifecycleScope.launch {
            if (cartItem.quantity > 1) {
                cartItem.quantity--
                cartDao.update(cartItem)
            } else {
                cartDao.delete(cartItem)
            }
        }
    }

    private fun removeItem(cartItem: CartItem) {
        lifecycleScope.launch {
            cartDao.delete(cartItem)
        }
    }

    private fun showCheckoutConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Compra Finalizada")
            .setMessage("¡Gracias por tu compra!")
            .setPositiveButton("Aceptar") { _, _ ->
                lifecycleScope.launch {
                    cartDao.clearCart()
                    finish() // Volver a MainActivity
                }
            }
            .setCancelable(false)
            .show()
    }
}
