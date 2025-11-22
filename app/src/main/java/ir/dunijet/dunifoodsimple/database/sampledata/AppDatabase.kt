package ir.dunijet.dunifoodsimple.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import ir.dunijet.dunifoodsimple.database.CartItemEntity
import ir.dunijet.dunifoodsimple.database.FoodEntity
import ir.dunijet.dunifoodsimple.database.UserEntity
import ir.dunijet.dunifoodsimple.models.Review
import ir.dunijet.dunifoodsimple.database.OrderEntity

@Database(entities = [FoodEntity::class, UserEntity::class, CartItemEntity::class, Review::class, OrderEntity::class], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun foodDao(): FoodDao
    abstract fun userDao(): UserDao
    abstract fun cartItemDao(): CartItemDao
    abstract fun reviewDao(): ReviewDao
    abstract fun orderDao(): OrderDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "food_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}