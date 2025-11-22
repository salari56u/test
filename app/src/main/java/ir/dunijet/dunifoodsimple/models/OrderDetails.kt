// مسیر: ir/dunijet/dunifoodsimple/models/OrderDetails.kt
package ir.dunijet.dunifoodsimple.models

// احتمالا شما فیلدهای دیگری هم اینجا دارید
data class OrderDetails(
    // فیلدهایی که قبلاً داشتید
    val cartItemId: Int,
    val foodId: Int,
    val userId: Int,
    val quantity: Int,
    val foodName: String,
    val foodImageUrl: String,
    val foodPrice: String,
    val userName: String,
    val orderTimestamp: Long // <--- مطمئن شوید این فیلد اینجا هست
)


