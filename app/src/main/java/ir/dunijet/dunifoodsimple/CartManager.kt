package ir.dunijet.dunifoodsimple

object CartManager {
    val cartItems: MutableList<CartItem> = mutableListOf()

    fun addItem(item: CartItem) {
        val existingItem = cartItems.find { it.foodName == item.foodName }
        if (existingItem != null) {
            existingItem.quantity++
        } else {
            cartItems.add(item)
        }
    }

    fun getItems(): List<CartItem> {
        return cartItems
    }


    fun getCartTotal(): Int {
        var total = 0
        for (item in cartItems) {

            total += (item.foodPrice.toIntOrNull() ?: 0) * item.quantity
        }
        return total
    }


    fun clearCart() {
        cartItems.clear()
    }
}