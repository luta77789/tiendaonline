package com.example.shoestap

class ProductPresenter {

    fun returnShoeList(): List<Item> {
        val shoeList = mutableListOf<Item>()

        shoeList.add(
            Item(
                "Nike Air Max",
                "https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=600",
                99.99
            )
        )

        shoeList.add(
            Item(
                "Adidas Runner",
                "https://images.unsplash.com/photo-1549298916-b41d501d3772?w=600",
                79.99
            )
        )

        shoeList.add(
            Item(
                "Puma Street",
                "https://images.unsplash.com/photo-1600185365483-26d7a4cc7519?w=600",
                149.99
            )
        )

        shoeList.add(
            Item(
                "Reebok Classic",
                "https://images.unsplash.com/photo-1608231387042-66d1773070a5?w=600",
                129.99
            )
        )

        shoeList.add(
            Item(
                "Jordan Retro",
                "https://images.unsplash.com/photo-1514989940723-e8e51635b782?w=600",
                199.99
            )
        )

        shoeList.add(
            Item(
                "Nike Zoom",
                "https://images.unsplash.com/photo-1460353581641-37baddab0fa2?w=600",
                109.99
            )
        )

        shoeList.add(
            Item(
                "Adidas Boost",
                "https://images.unsplash.com/photo-1525966222134-fcfa99b8ae77?w=600",
                89.99
            )
        )

        shoeList.add(
            Item(
                "Puma Speed",
                "https://images.unsplash.com/photo-1556906781-9a412961c28c?w=600",
                119.99
            )
        )

        return shoeList
    }
}