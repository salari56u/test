package ir.dunijet.dunifoodsimple.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface CartItemDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(cartItem: CartItemEntity)

    @Query("SELECT * FROM cart_items WHERE userId = :userId AND foodId = :foodId")
    suspend fun getCartItemByFoodId(foodId: Int, userId: Int): CartItemEntity? // متد جدید برای بررسی وجود آیتم

    @Query("UPDATE cart_items SET quantity = :newQuantity WHERE foodId = :foodId AND userId = :userId")
    suspend fun updateCartItemQuantity(foodId: Int, userId: Int, newQuantity: Int) // متد جدید برای به‌روزرسانی تعداد

    @Query("SELECT * FROM cart_items") // getAllCartItems() را اصلاح کردیم
    fun getAllCartItems(): LiveData<List<CartItemEntity>>

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("DELETE FROM cart_items WHERE foodId = :foodId AND userId = :userId")
    suspend fun deleteCartItem(foodId: Int, userId: Int)
    @Query("DELETE FROM cart_items WHERE userId = :userId")
    suspend fun deleteAllCartItems(userId: Int)

    // می‌توانید متدهای دیگری نیز برای حذف آیتم‌های خاص یا محاسبه مجموع اضافه کنید
}

