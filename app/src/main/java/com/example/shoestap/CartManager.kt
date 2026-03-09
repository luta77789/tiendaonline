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
}