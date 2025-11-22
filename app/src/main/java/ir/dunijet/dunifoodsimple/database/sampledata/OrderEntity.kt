package ir.dunijet.dunifoodsimple.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val userId: Int,
    val totalPrice: Double,
    val orderDate: Long,
    val status: String
)
