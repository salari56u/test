// مسیر: ir/dunijet/dunifoodsimple/database/CartItemEntity.kt
package ir.dunijet.dunifoodsimple.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "cart_items",
    indices = [
        Index(value = ["foodId"]),
        Index(value = ["userId"])
    ],
    foreignKeys = [
        ForeignKey(
            entity = FoodEntity::class,
            parentColumns = ["id"],
            childColumns = ["foodId"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["userId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val foodId: Int,
    val userId: Int,
    val quantity: Int,
    val orderTimestamp: Long = System.currentTimeMillis() // <--- این خط را اضافه کنید
)