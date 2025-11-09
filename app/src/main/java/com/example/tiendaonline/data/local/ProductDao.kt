package com.example.tiendaonline.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tiendaonline.models.Product
import kotlinx.coroutines.flow.Flow

/**
 * DAO (Data Access Object) para la tabla de productos.
 * Define los métodos para interactuar con la base de datos.
 */
@Dao
interface ProductDao {

    /**
     * Obtiene todos los productos de la base de datos, ordenados por nombre.
     * Utiliza un Flow para que la UI se actualice automáticamente cuando los datos cambien.
     */
    @Query("SELECT * FROM products ORDER BY name ASC")
    fun getAllProducts(): Flow<List<Product>>

    /**
     * Inserta un producto en la base de datos. Si el producto ya existe, lo reemplaza.
     * La función está marcada como 'suspend' para que se ejecute en segundo plano.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: Product)

    /**
     * Actualiza un producto existente en la base de datos.
     */
    @Update
    suspend fun update(product: Product)

    /**
     * Elimina un producto de la base de datos.
     */
    @Delete
    suspend fun delete(product: Product)
}
