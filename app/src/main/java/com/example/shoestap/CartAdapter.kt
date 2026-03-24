package com.example.shoestap

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private val list: MutableList<Item>,
    private val onDelete: (Item) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgCartProduct: ImageView = view.findViewById(R.id.imgCartProduct)
        val txtCartName: TextView = view.findViewById(R.id.txtCartName)
        val txtCartPrice: TextView = view.findViewById(R.id.txtCartPrice)
        val btnDeleteItem: Button = view.findViewById(R.id.btnDeleteItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val item = list[position]

        holder.txtCartName.text = item.nombre
        holder.txtCartPrice.text = "$ ${item.precio.toInt()}"
        Glide.with(holder.itemView.context)
            .load(item.urlImagen)
            .into(holder.imgCartProduct)

        holder.btnDeleteItem.setOnClickListener {
            onDelete(item)
            notifyDataSetChanged()
        }
    }
}