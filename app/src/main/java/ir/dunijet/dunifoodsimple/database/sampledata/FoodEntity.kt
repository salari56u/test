package ir.dunijet.dunifoodsimple.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "food_table")
data class FoodEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val txtSubject: String,
    val txtCity: String,
    val urlImage: String,
    val txtPrice: Double, // *** از String به Double تغییر یافت ***
    val txtCalories: String,
    val rating: Float,
    val numOfRating: Int,
    val reviewerName: String?,
    val reviewText: String?,
    val category: String?
)
