package ir.dunijet.dunifoodsimple.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import ir.dunijet.dunifoodsimple.database.OrderEntity
import ir.dunijet.dunifoodsimple.OrderFormActivity

@Dao
interface OrderDao {
    @Insert
    suspend fun insertOrder(order: OrderEntity)

    @Query("SELECT * FROM orders WHERE userId = :userId ORDER BY orderDate DESC")
    fun getAllOrderDetails(userId: Int): LiveData<List<OrderEntity>>
    @Query("SELECT * FROM orders")
    fun getAllOrders(): LiveData<List<OrderEntity>>
}