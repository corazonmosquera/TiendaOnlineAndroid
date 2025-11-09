package com.example.tiendaonline.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Clase de datos que representa un artículo en el carrito de compras.
 */
@Entity(tableName = "cart_items")
data class CartItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val productId: Long,       // ID del producto original
    val productName: String,   // Nombre del producto
    val productPrice: Double,  // Precio por unidad del producto
    var quantity: Int          // Cantidad de este producto en el carrito
)
