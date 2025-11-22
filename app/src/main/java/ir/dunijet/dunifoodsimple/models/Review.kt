package ir.dunijet.dunifoodsimple.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reviews")
data class Review(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val foodName: String,
    val rating: Float,
    val reviewText: String,
    val userId: String,
    val userName: String
)