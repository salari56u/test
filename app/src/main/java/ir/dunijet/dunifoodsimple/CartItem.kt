package ir.dunijet.dunifoodsimple

data class CartItem(
    val foodName: String,
    val foodPrice: String,
    var quantity: Int = 1
)