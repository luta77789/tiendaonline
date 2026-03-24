package com.example.shoestap

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment

class PaymentFragment : Fragment() {

    companion object {
        fun newInstance(total: Double): PaymentFragment {
            val fragment = PaymentFragment()
            val bundle = Bundle()
            bundle.putDouble("total", total)
            fragment.arguments = bundle
            return fragment
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_payment, container, false)

        val txtTotalPagar = view.findViewById<TextView>(R.id.txtTotalPagar)
        val txtBanco = view.findViewById<TextView>(R.id.txtBanco)
        val txtTitular = view.findViewById<TextView>(R.id.txtTitular)
        val txtRut = view.findViewById<TextView>(R.id.txtRut)
        val txtCuenta = view.findViewById<TextView>(R.id.txtCuenta)
        val txtCorreo = view.findViewById<TextView>(R.id.txtCorreo)
        val btnConfirmarPago = view.findViewById<Button>(R.id.btnConfirmarPago)

        // 🔥 Total recibido desde el carrito
        val total = arguments?.getDouble("total") ?: 0.0

        // 🧾 Mostrar datos
        txtTotalPagar.text = "Total a pagar: $ ${total.toInt()}"
        txtBanco.text = "Banco: BancoEstado"
        txtTitular.text = "Titular: Claudio Ignacio Perez Olivares"
        txtRut.text = "RUT: 15.177.139-4"
        txtCuenta.text = "Cuenta RUT: 15.177.139-4"
        txtCorreo.text = "Correo comprobante: luta77789@gmail.com"

        // 📧 BOTÓN ENVIAR COMPROBANTE
        btnConfirmarPago.setOnClickListener {

            val listaProductos = CartManager.getItems()

            var detalle = ""
            for (item in listaProductos) {
                detalle += "- ${item.nombre}: $ ${item.precio.toInt()}\n"
            }

            val mensaje = """
                Comprobante de pago
                
                Detalle de compra:
                $detalle
                
                Total pagado: $ ${total.toInt()}
                
                Gracias por su compra.
            """.trimIndent()

            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "message/rfc822"
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf("luta77789@gmail.com"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Comprobante de compra")
            intent.putExtra(Intent.EXTRA_TEXT, mensaje)

            try {
                startActivity(intent)
                CartManager.clearCart()
            } catch (e: Exception) {
                Toast.makeText(requireContext(), "No hay app de correo", Toast.LENGTH_SHORT).show()
            }
        }

        return view
    }
}