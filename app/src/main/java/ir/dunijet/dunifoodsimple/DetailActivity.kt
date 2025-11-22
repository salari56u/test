package ir.dunijet.dunifoodsimple

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.CartItemEntity
import ir.dunijet.dunifoodsimple.database.ReviewDao
import ir.dunijet.dunifoodsimple.databinding.ActivityDetailBinding
import ir.dunijet.dunifoodsimple.models.Review
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding
    private lateinit var database: AppDatabase
    private lateinit var reviewDao: ReviewDao
    private var foodName: String? = null
    private var userName: String? = null // برای ذخیره نام کاربر

    // 1. اضافه کردن متغیر برای تعداد غذا
    private var foodQuantity = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)
        reviewDao = database.reviewDao()

        val sharedPref = getSharedPreferences("user_data", Context.MODE_PRIVATE)
        userName = sharedPref.getString("userName", "کاربر ناشناس")

        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.setHomeButtonEnabled(true)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "جزئیات غذا"

        val foodId = intent.getIntExtra("foodId", -1)
        foodName = intent.getStringExtra("foodName")
        val foodPrice = intent.getIntExtra("foodPrice", 0)
        val foodDescription = intent.getStringExtra("foodDescription")
        val foodImage = intent.getStringExtra("foodImage")
        val foodRating = intent.getFloatExtra("foodRating", 0f)
        val foodReviewCount = intent.getIntExtra("foodReviewCount", 0)
        val foodAddress = intent.getStringExtra("foodAddress")

        if (foodId == -1) {
            Toast.makeText(this, "خطا: شناسه غذا نامعتبر است.", Toast.LENGTH_LONG).show()
            finish()
            return
        }

        Glide.with(this)
            .load(foodImage)
            .placeholder(R.drawable.food_placeholder)
            .error(R.drawable.food_placeholder)
            .into(binding.imgDetailMain)

        binding.txtDetailFoodName.text = foodName
        binding.txtDetailFoodPrice.text = "$foodPrice هزار تومان"
        binding.txtDetailFoodDescription.text = foodDescription
        binding.txtDetailFoodReviewCount.text = "(${foodReviewCount} Ratings)"
        binding.txtDetailFoodAddress.text = foodAddress
        binding.ratingDetailFood.rating = foodRating

        // 2. منطق مربوط به دکمه‌های مثبت و منفی
        setupQuantityButtons()

        loadReview(foodName)

        binding.btnSubmitReview.setOnClickListener {
            val userRating = binding.ratingBar.rating
            val userReviewText = binding.edtReview.text.toString()

            if (userRating > 0 && userReviewText.isNotEmpty()) {
                val review = Review(
                    foodName = foodName ?: "نام غذا",
                    rating = userRating,
                    reviewText = userReviewText,
                    userId = "userId",
                    userName = userName ?: "کاربر ناشناس"
                )

                lifecycleScope.launch(Dispatchers.IO) {
                    try {
                        reviewDao.insertReview(review)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@DetailActivity, "نظر شما با موفقیت ثبت شد!", Toast.LENGTH_SHORT).show()
                            binding.edtReview.text?.clear()
                            binding.ratingBar.rating = 0f
                            loadReview(foodName)
                        }
                    } catch (e: Exception) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@DetailActivity, "خطا در ثبت نظر: ${e.message}", Toast.LENGTH_LONG).show()
                        }
                    }
                }
            } else {
                Toast.makeText(this@DetailActivity, "لطفا نظر و امتیاز خود را وارد کنید.", Toast.LENGTH_SHORT).show()
            }
        }

        // 3. منطق افزودن به سبد خرید - با استفاده از foodQuantity
        binding.btnAddToCart.setOnClickListener {
            val userId = 1 // این را از سیستم احراز هویت خود بگیرید
            val orderTimestamp = System.currentTimeMillis()
            // استفاده از foodQuantity برای تعیین تعداد
            val cartItemEntity = CartItemEntity(
                userId = userId,
                foodId = foodId,
                quantity = foodQuantity,
                orderTimestamp = orderTimestamp
            )

            lifecycleScope.launch(Dispatchers.IO) {
                try {
                    val existingCartItem = database.cartItemDao().getCartItemByFoodId(foodId, userId)
                    if (existingCartItem != null) {
                        // به جای +1، تعداد جدید را اضافه می‌کنیم
                        val newQuantity = existingCartItem.quantity + foodQuantity
                        database.cartItemDao().updateCartItemQuantity(foodId, userId, newQuantity)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@DetailActivity, "تعداد ${foodName} در سبد خرید افزایش یافت.", Toast.LENGTH_SHORT).show()
                        }
                    } else {
                        database.cartItemDao().insertCartItem(cartItemEntity)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@DetailActivity, "${foodName} به سبد خرید اضافه شد.", Toast.LENGTH_SHORT).show()
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@DetailActivity, "خطا در افزودن به سبد خرید: ${e.message}", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    // متد جدید برای مدیریت دکمه‌های تعداد
    private fun setupQuantityButtons() {
        binding.txtQuantity.text = foodQuantity.toString()

        binding.btnIncreaseQuantity.setOnClickListener {
            foodQuantity++
            binding.txtQuantity.text = foodQuantity.toString()
        }

        binding.btnDecreaseQuantity.setOnClickListener {
            if (foodQuantity > 1) { // جلوگیری از اینکه تعداد کمتر از ۱ شود
                foodQuantity--
                binding.txtQuantity.text = foodQuantity.toString()
            } else {
                Toast.makeText(this, "حداقل تعداد برای سفارش ۱ عدد است.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun loadReview(foodName: String?) {
        if (foodName == null) return

        lifecycleScope.launch(Dispatchers.IO) {
            val review = reviewDao.getReviewByFoodName(foodName)
            withContext(Dispatchers.Main) {
                if (review != null) {
                    binding.txtDetailReviewLabel.visibility = View.VISIBLE
                    binding.txtDetailReviewerName.text = "نقد از: ${review.userName}"
                    binding.txtDetailReviewText.text = review.reviewText
                    binding.txtDetailReviewerName.visibility = View.VISIBLE
                    binding.txtDetailReviewText.visibility = View.VISIBLE
                } else {
                    binding.txtDetailReviewLabel.visibility = View.GONE
                    binding.txtDetailReviewerName.visibility = View.GONE
                    binding.txtDetailReviewText.visibility = View.GONE
                }
            }
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}
