package com.example.tiendaonline.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.tiendaonline.R
import com.example.tiendaonline.models.Product

/**
 * Adaptador para el RecyclerView que muestra la lista de productos.
 */
class ProductAdapter(
    private val productList: List<Product>,
    private val onProductClick: (Product) -> Unit,
    private val onProductLongClick: (Product) -> Unit,
    private val onAddToCartClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    /**
     * ViewHolder que contiene las vistas para un solo ítem de producto.
     */
    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val productImage: ImageView = itemView.findViewById(R.id.ivProductImage)
        val productName: TextView = itemView.findViewById(R.id.tvProductName)
        val productDescription: TextView = itemView.findViewById(R.id.tvProductDescription)
        val productPrice: TextView = itemView.findViewById(R.id.tvProductPrice)
        val addToCartButton: Button = itemView.findViewById(R.id.btnAddToCart)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        // Inflar el layout del ítem de producto
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]

        // Asignar los datos del producto a las vistas
        holder.productName.text = product.name
        holder.productDescription.text = product.description
        holder.productPrice.text = String.format("$%.2f", product.price)

        // Cargar la imagen del producto desde la URL con Glide
        Glide.with(holder.itemView.context)
            .load(product.imageUrl)
            .placeholder(R.drawable.ic_launcher_background) // Imagen de placeholder
            .error(R.drawable.ic_launcher_background) // Imagen en caso de error
            .into(holder.productImage)

        // Configurar el listener de clic para el ítem
        holder.itemView.setOnClickListener {
            onProductClick(product)
        }

        // Configurar el listener de clic largo para el ítem
        holder.itemView.setOnLongClickListener {
            onProductLongClick(product)
            true // Devuelve true para indicar que el evento ha sido consumido
        }

        // Configurar el listener para el botón "Añadir al Carrito"
        holder.addToCartButton.setOnClickListener {
            onAddToCartClick(product)
        }
    }

    override fun getItemCount(): Int = productList.size
}
