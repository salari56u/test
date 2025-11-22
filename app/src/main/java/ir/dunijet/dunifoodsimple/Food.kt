package ir.dunijet.dunifoodsimple.data

data class Food(
    val id: Int,
    val txtSubject: String,
    val txtCity: String,
    val urlImage: String,
    val txtPrice: Double,
    val txtCalories: String,
    val rating: Float,
    val numOfRating: Int,
    val reviewerName: String?,
    val reviewText: String?,
    val category: String?
)