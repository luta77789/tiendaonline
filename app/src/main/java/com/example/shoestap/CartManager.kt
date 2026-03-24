package com.example.shoestap

object CartManager {
    val cartItems = mutableListOf<Item>()

    fun addItem(item: Item) {
        cartItems.add(item)
    }

    fun removeItem(item: Item) {
        cartItems.remove(item)
    }

    fun clearCart() {
        cartItems.clear()
    }

    fun getItems(): MutableList<Item> {
        return cartItems
    }

    // ✅ TOTAL SIN ENVÍO
    fun getTotal(): Double {
        var total = 0.0
        for (item in cartItems) {
            total += item.precio
        }
        return total
    }

    // ✅ TOTAL CON ENVÍO
    fun getTotalConEnvio(): Double {
        val envio = 3000.0
        return getTotal() + envio
    }
}