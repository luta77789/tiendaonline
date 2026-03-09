package com.example.shoestap

class CartPresenter {

    fun getCartItems(): MutableList<Item> {
        return CartManager.getItems()
    }

    fun removeItem(item: Item) {
        CartManager.removeItem(item)
    }

    fun clearCart() {
        CartManager.clearCart()
    }
}