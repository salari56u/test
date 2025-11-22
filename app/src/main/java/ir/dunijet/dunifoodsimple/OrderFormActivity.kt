package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.OrderEntity
import ir.dunijet.dunifoodsimple.databinding.ActivityOrderFormBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class OrderFormActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderFormBinding
    private lateinit var database: AppDatabase

    private var totalPrice: Double = 0.0
    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderFormBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        totalPrice = intent.getDoubleExtra("TOTAL_PRICE", 0.0)
        userId = intent.getIntExtra("USER_ID", 0)

        binding.btnSubmitOrder.setOnClickListener {

            val address = "آدرس فرضی کاربر"

            if (address.isNotEmpty() && totalPrice > 0 && userId > 0) {
                lifecycleScope.launch(Dispatchers.IO) {
                    val isOrderSuccessful = try {
                        val newOrder = OrderEntity(
                            userId = userId,
                            totalPrice = totalPrice,
                            orderDate = System.currentTimeMillis(),
                            status = "در حال پردازش"
                        )
                        database.orderDao().insertOrder(newOrder)
                        database.cartItemDao().deleteAllCartItems(userId)
                        true
                    } catch (e: Exception) {
                        e.printStackTrace()
                        false
                    }

                    withContext(Dispatchers.Main) {
                        if (isOrderSuccessful) {
                            Toast.makeText(this@OrderFormActivity, "سفارش با موفقیت ثبت شد...", Toast.LENGTH_SHORT).show()


                            val intent = Intent(this@OrderFormActivity, PaymentGatewayActivity::class.java)
                            startActivity(intent)
                            finish()


                        } else {
                            Toast.makeText(this@OrderFormActivity, "خطا در ثبت سفارش. لطفاً دوباره تلاش کنید.", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            } else {
                Toast.makeText(this, "اطلاعات سفارش ناقص است.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

