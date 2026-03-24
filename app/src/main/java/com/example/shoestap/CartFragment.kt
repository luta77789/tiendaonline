package com.example.shoestap

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CartFragment : Fragment() {

    private val presenter = CartPresenter()
    private lateinit var recyclerCart: RecyclerView
    private lateinit var adapter: CartAdapter
    private lateinit var txtTotal: TextView
    private lateinit var btnPagar: Button

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val view = inflater.inflate(R.layout.fragment_cart, container, false)

        val btnClearCart = view.findViewById<Button>(R.id.btnClearCart)
        txtTotal = view.findViewById(R.id.txtTotal)
        btnPagar = view.findViewById(R.id.btnPagar)
        recyclerCart = view.findViewById(R.id.recyclerCart)

        recyclerCart.layoutManager = LinearLayoutManager(requireContext())

        adapter = CartAdapter(presenter.getCartItems()) { item ->
            presenter.removeItem(item)
            adapter.notifyDataSetChanged()
            actualizarTotal()
        }

        recyclerCart.adapter = adapter

        btnClearCart.setOnClickListener {
            presenter.clearCart()
            adapter.notifyDataSetChanged()
            actualizarTotal()
        }

        btnPagar.setOnClickListener {
            val total = CartManager.getTotalConEnvio()

            if (CartManager.getItems().isEmpty()) {
                Toast.makeText(requireContext(), "El carrito está vacío", Toast.LENGTH_SHORT).show()
            } else {
                val fragment = PaymentFragment.newInstance(total)
                parentFragmentManager.beginTransaction()
                    .replace(R.id.container, fragment)
                    .addToBackStack(null)
                    .commit()
            }
        }

        actualizarTotal()

        return view
    }

    private fun actualizarTotal() {
        val total = CartManager.getTotalConEnvio()
        txtTotal.text = "Total a pagar: $ ${total.toInt()}"
    }
}