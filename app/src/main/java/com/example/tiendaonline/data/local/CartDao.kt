package com.example.tiendaonline.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tiendaonline.models.CartItem
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) para la tabla del carrito de compras.
 */
@Dao
interface CartDao {

    /**
     * Obtiene todos los artículos del carrito.
     */
    @Query("SELECT * FROM cart_items")
    fun getAllCartItems(): Flow<List<CartItem>>

    /**
     * Busca un artículo en el carrito por el ID del producto.
     */
    @Query("SELECT * FROM cart_items WHERE productId = :productId LIMIT 1")
    suspend fun getCartItemByProductId(productId: Long): CartItem?

    /**
     * Inserta un artículo en el carrito.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(cartItem: CartItem)

    /**
     * Actualiza un artículo existente en el carrito.
     */
    @Update
    suspend fun update(cartItem: CartItem)

    /**
     * Elimina un artículo del carrito.
     */
    @Delete
    suspend fun delete(cartItem: CartItem)

    /**
     * Elimina todos los artículos del carrito.
     */
    @Query("DELETE FROM cart_items")
    suspend fun clearCart()
}
