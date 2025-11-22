package ir.dunijet.dunifoodsimple.models
data class Order(
    val id: Int,
    val userId: Int,
    val totalPrice: Double,
    val orderDate: Long,
    val status: String
)

