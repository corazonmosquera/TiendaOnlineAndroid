package com.example.tiendaonline.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.tiendaonline.models.CartItem
import com.example.tiendaonline.models.Product

/**
 * Clase principal de la base de datos de la aplicación.
 * Define las entidades y la versión de la base de datos.
 */
@Database(entities = [Product::class, CartItem::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    /**
     * Proporciona acceso al DAO de productos.
     */
    abstract fun productDao(): ProductDao

    /**
     * Proporciona acceso al DAO del carrito.
     */
    abstract fun cartDao(): CartDao

    /**
     * Singleton para asegurar que solo haya una instancia de la base de datos.
     */
    companion object {
        // La anotación @Volatile asegura que la instancia sea siempre visible para todos los hilos.
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            // Si la instancia no es nula, la retorna. Si es nula, crea la base de datos.
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tienda_database"
                )
                .fallbackToDestructiveMigration() // Estrategia de migración simple
                .build()
                INSTANCE = instance
                // retorna la instancia
                instance
            }
        }
    }
}
