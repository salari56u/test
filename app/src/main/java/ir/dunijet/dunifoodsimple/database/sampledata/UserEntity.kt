package ir.dunijet.dunifoodsimple.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val username: String,
    val passwordHash: String,
    val role: String,
    // Add these fields if your RegisterActivity expects them.
    // If these fields are NOT in your database schema, REMOVE them from here.
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val phone: String = ""
)