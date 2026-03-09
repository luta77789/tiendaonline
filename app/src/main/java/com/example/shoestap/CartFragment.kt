package com.example.shoestap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment() {

    private val presenter = CartPresenter()
    private lateinit var recyclerCart: RecyclerView
    private lateinit var adapter: CartAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        val btnClearCart = view.findViewById<Button>(R.id.btnClearCart)
        recyclerCart = view.findViewById(R.id.recyclerCart)

        recyclerCart.layoutManager = LinearLayoutManager(requireContext())

        adapter = CartAdapter(presenter.getCartItems()) { item ->
            presenter.removeItem(item)
            adapter.notifyDataSetChanged()
        }

        recyclerCart.adapter = adapter

        btnClearCart.setOnClickListener {
            presenter.clearCart()
            adapter.notifyDataSetChanged()
        }

        return view
    }
}