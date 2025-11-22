package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.CartItemEntity
import ir.dunijet.dunifoodsimple.databinding.ActivityCartBinding // مطمئن شوید که این ایمپورت درست است
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.lang.StringBuilder

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding
    private val database by lazy { AppDatabase.getDatabase(this) }
    private val currentUserId = 1

    private var calculatedTotal = 0.0 // *** به Double تغییر یافت ***

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarCart)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "سبد خرید"

        observeCartItems()

        binding.btnPlaceOrder.setOnClickListener {
            if (binding.btnPlaceOrder.isEnabled && calculatedTotal > 0) {
                val orderFormActivityIntent = Intent(this, OrderFormActivity::class.java)
                orderFormActivityIntent.putExtra("TOTAL_PRICE", calculatedTotal)
                orderFormActivityIntent.putExtra("USER_ID", currentUserId)
                startActivity(orderFormActivityIntent)
            } else {
                Toast.makeText(
                    this,
                    "سبد خرید شما خالی است. نمی‌توانید ثبت سفارش کنید.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun observeCartItems() {
        database.cartItemDao().getAllCartItems().observe(this, Observer { cartItems ->
            displayCartItems(cartItems)
        })
    }

    private fun displayCartItems(cartItems: List<CartItemEntity>?) {
        if (cartItems.isNullOrEmpty()) {
            binding.txtCartItems.text = "سبد خرید شما خالی است."
            binding.txtCartTotal.text = "مجموع: 0 هزار تومان"
            binding.btnPlaceOrder.isEnabled = false
            calculatedTotal = 0.0
        } else {
            val itemsText = StringBuilder()
            lifecycleScope.launch(Dispatchers.IO) {
                var totalInCents = 0.0 // *** به Double تغییر یافت ***
                for (cartItem in cartItems) {
                    val food = database.foodDao().getFoodById(cartItem.foodId)
                    if (food != null) {
                        itemsText.append("- ${food.txtSubject} (${cartItem.quantity} عدد) - ${food.txtPrice.toInt()} هزار تومان\n")
                        totalInCents += food.txtPrice * cartItem.quantity.toDouble() // *** food.txtPrice اکنون Double است ***
                    } else {
                        itemsText.append("- غذای نامشخص (ID: ${cartItem.foodId}, تعداد: ${cartItem.quantity})\n")
                    }
                }
                withContext(Dispatchers.Main) {
                    calculatedTotal = totalInCents
                    binding.txtCartItems.text = itemsText.toString()
                    binding.txtCartTotal.text = "مجموع: ${calculatedTotal.toInt()} هزار تومان" // برای نمایش می‌توانید به Int تبدیل کنید
                    binding.btnPlaceOrder.isEnabled = true
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}

