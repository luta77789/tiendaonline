package com.example.shoestap

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnOpenCart = findViewById<Button>(R.id.btnOpenCart)

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, ProductListFragment())
                .commit()
        }

        btnOpenCart.setOnClickListener {
            supportFragmentManager.beginTransaction()
                .replace(R.id.container, CartFragment())
                .addToBackStack(null)
                .commit()
        }
    }
}