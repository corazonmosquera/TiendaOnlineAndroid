package com.example.tiendaonline.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tiendaonline.R
import com.example.tiendaonline.models.CartItem

class CartAdapter(
    private var cartItems: List<CartItem>,
    private val onIncrease: (CartItem) -> Unit,
    private val onDecrease: (CartItem) -> Unit,
    private val onRemove: (CartItem) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val itemName: TextView = itemView.findViewById(R.id.tvCartItemName)
        val itemPrice: TextView = itemView.findViewById(R.id.tvCartItemPrice)
        val itemQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val increaseButton: Button = itemView.findViewById(R.id.btnIncreaseQuantity)
        val decreaseButton: Button = itemView.findViewById(R.id.btnDecreaseQuantity)
        val removeButton: ImageButton = itemView.findViewById(R.id.btnRemoveItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]

        holder.itemName.text = cartItem.productName
        holder.itemPrice.text = String.format("$%.2f", cartItem.productPrice)
        holder.itemQuantity.text = cartItem.quantity.toString()

        holder.increaseButton.setOnClickListener { onIncrease(cartItem) }
        holder.decreaseButton.setOnClickListener { onDecrease(cartItem) }
        holder.removeButton.setOnClickListener { onRemove(cartItem) }
    }

    override fun getItemCount(): Int = cartItems.size

    fun updateItems(newItems: List<CartItem>) {
        cartItems = newItems
        notifyDataSetChanged()
    }
}
