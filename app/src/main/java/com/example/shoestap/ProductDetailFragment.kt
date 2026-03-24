package com.example.shoestap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.bumptech.glide.Glide

class ProductDetailFragment : Fragment() {

    companion object {
        fun newInstance(item: Item): ProductDetailFragment {
            val fragment = ProductDetailFragment()
            val bundle = Bundle()

            bundle.putString("name", item.nombre)
            bundle.putString("image", item.urlImagen)
            bundle.putDouble("price", item.precio)

            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_product_detail, container, false)

        val detailImage = view.findViewById<ImageView>(R.id.detailImage)
        val detailName = view.findViewById<TextView>(R.id.detailName)
        val detailPrice = view.findViewById<TextView>(R.id.detailPrice)
        val btnAddCart = view.findViewById<Button>(R.id.btnAddCart)

        val item = Item(
            arguments?.getString("name") ?: "",
            arguments?.getString("image") ?: "",
            arguments?.getDouble("price") ?: 0.0
        )

        detailName.text = item.nombre
        detailPrice.text = "$ ${item.precio.toInt()}"

        Glide.with(requireContext())
            .load(item.urlImagen)
            .into(detailImage)

        btnAddCart.setOnClickListener {
            CartManager.addItem(item)
            Toast.makeText(requireContext(), "Producto agregado al carrito", Toast.LENGTH_SHORT).show()
        }

        return view
    }
}