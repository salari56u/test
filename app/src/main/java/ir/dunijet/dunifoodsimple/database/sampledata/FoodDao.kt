package ir.dunijet.dunifoodsimple.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update // *** این خط اضافه شد ***

@Dao
interface FoodDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllFoods(foods: List<FoodEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFood(food: FoodEntity)

    @Query("SELECT * FROM food_table ORDER BY id DESC")
    fun getAllFoods(): LiveData<List<FoodEntity>>

    @Query("SELECT * FROM food_table WHERE id = :foodId")
    suspend fun getFoodById(foodId: Int): FoodEntity?

    @Query("SELECT COUNT(*) FROM food_table")
    suspend fun getFoodCount(): Int

    @Query("DELETE FROM food_table WHERE id = :foodId")
    suspend fun deleteFood(foodId: Int)

    @Query("DELETE FROM food_table")
    suspend fun clearAllFoods()

    @Update
    suspend fun updateFood(food: FoodEntity)
}

