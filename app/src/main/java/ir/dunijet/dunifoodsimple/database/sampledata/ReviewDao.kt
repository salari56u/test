package ir.dunijet.dunifoodsimple.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import ir.dunijet.dunifoodsimple.models.Review

@Dao
interface ReviewDao {
    @Insert
    fun insertReview(review: Review)

    @Query("SELECT * FROM reviews WHERE foodName = :foodName LIMIT 1")
    fun getReviewByFoodName(foodName: String?): Review?
}