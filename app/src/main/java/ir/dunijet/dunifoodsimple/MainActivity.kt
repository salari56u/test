package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager

import ir.dunijet.dunifoodsimple.adapters.FoodAdapter
import ir.dunijet.dunifoodsimple.adapters.CategoryAdapter
import ir.dunijet.dunifoodsimple.data.Food
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.FoodEntity
import ir.dunijet.dunifoodsimple.databinding.ActivityMainBinding
import ir.dunijet.dunifoodsimple.models.Category

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPrefManager: SharedPrefManager
    private lateinit var foodAdapter: FoodAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private var allFoodItems: List<Food> = listOf()
    private val database by lazy { AppDatabase.getDatabase(this) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbarMain)
        supportActionBar?.title = getString(R.string.app_name)

        sharedPrefManager = SharedPrefManager(this)
        val username = sharedPrefManager.getUser()
        val role = sharedPrefManager.getRole()
        val message = "سلام $username عزیز! تو یک $role هستی 🍕"
        binding.txtWelcome.text = message

        val initialFoods = arrayListOf(
            Food(1, "همبرگر", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food1.jpg", 150.0, "3", 4.5f, 20, "سارا حسینی", "طعم خیلی خوبی داشت و داغ به دستم رسید!", "فست فود"),
            Food(2, "ماهی کباب", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food2.jpg", 250.0, "2.1", 4f, 10, null, null, "کباب"),
            Food(3, "لازانیا", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food3.jpg", 350.0, "1.4", 4.0f, 50, null, null, "پیتزا و ساندویچ"),
            Food(4, "پیتزا", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food4.jpg", 220.0, "2.5", 1.5f, 80, "علی رضایی", "پنیرش عالی بود، کمی تند بود ولی خوشمزه.", "پیتزا و ساندویچ"),
            Food(5, "سوشی", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food5.jpg", 400.0, "3.2", 4.8f, 100, null, null, "غذای دریایی"),
            Food(6, "ماهی", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food6.jpg", 400.0, "3.7", 3.5f, 50, null, null, "غذای دریایی"),
            Food(7, "مرغ", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food7.jpg", 280.0, "3.5", 2.5f, 70, null, null, "کباب"),
            Food(8, "سالاد سبزیجات", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food8.jpg", 90.0, "3.6", 4.5f, 40, null, null, "سالاد"),
            Food(9, "مرغ سوخاری", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food9.jpg", 200.0, "3.7", 5f, 15, null, null, "فست فود"),
            Food(10, "بریونی", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food10.jpg", 180.0, "10", 4.5f, 28, null, null, "ایرانی"),
            Food(11, "قورمه سبزی", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food11.jpg", 160.0, "7.5", 5f, 27, null, null, "ایرانی"),
            Food(12, "برنج", "اصفهان ایران", "https://dunijet.ir/YaghootAndroidFiles/DuniFoodSimple/food12.jpg", 50.0, "2.4", 2.5f, 35, null, null, "ایرانی")
        )

        lifecycleScope.launch(Dispatchers.IO) {
            val foodCount = database.foodDao().getFoodCount()
            if (foodCount == 0) {
                val foodEntities = initialFoods.map { food ->
                    FoodEntity(
                        txtSubject = food.txtSubject,
                        urlImage = food.urlImage,
                        txtPrice = food.txtPrice, // اکنون Double است
                        txtCalories = food.txtCalories,
                        txtCity = food.txtCity,
                        rating = food.rating,
                        numOfRating = food.numOfRating,
                        reviewerName = food.reviewerName,
                        reviewText = food.reviewText,
                        category = food.category
                    )
                }
                database.foodDao().insertAllFoods(foodEntities)
            }

            withContext(Dispatchers.Main) {
                database.foodDao().getAllFoods().observe(this@MainActivity) { foodEntitiesFromDb ->
                    allFoodItems = foodEntitiesFromDb.map { foodEntity ->
                        Food(
                            id = foodEntity.id,
                            txtSubject = foodEntity.txtSubject,
                            txtCity = foodEntity.txtCity,
                            urlImage = foodEntity.urlImage,
                            txtPrice = foodEntity.txtPrice, // اکنون Double است
                            txtCalories = foodEntity.txtCalories,
                            rating = foodEntity.rating,
                            numOfRating = foodEntity.numOfRating,
                            reviewerName = foodEntity.reviewerName,
                            reviewText = foodEntity.reviewText,
                            category = foodEntity.category
                        )
                    }
                    setupCategoryRecyclerView()
                    setupFoodRecyclerView()
                }
            }
        }

        setupBottomNavigation()
        setupSearchEditText()
    }

    private fun setupCategoryRecyclerView() {
        val categories = listOf(
            Category("همه", R.drawable.ic_all_food),
            Category("فست فود", R.drawable.ic_fast_food),
            Category("پیتزا و ساندویچ", R.drawable.ic_pizza_sandwich),
            Category("کباب", R.drawable.ic_kebab1),
            Category("غذای دریایی", R.drawable.ic_seafood),
            Category("سالاد", R.drawable.ic_salad),
            Category("ایرانی", R.drawable.ic_iranian_food)
        )

        categoryAdapter = CategoryAdapter(categories) { categoryName ->
            filterFoodsByCategory(categoryName)
        }

        binding.categoriesRecyclerView.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.categoriesRecyclerView.adapter = categoryAdapter
    }

    private fun setupFoodRecyclerView() {
        foodAdapter = FoodAdapter(allFoodItems) { food ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("foodId", food.id)
            intent.putExtra("foodName", food.txtSubject)
            intent.putExtra("foodPrice", food.txtPrice.toInt()) // *** به Int تبدیل شد برای Intent ***
            intent.putExtra("foodDescription", "کالری: ${food.txtCalories}. مکان: ${food.txtCity}")
            intent.putExtra("foodImage", food.urlImage)
            intent.putExtra("foodRating", food.rating)
            intent.putExtra("foodReviewCount", food.numOfRating)
            intent.putExtra("foodAddress", food.txtCity)
            intent.putExtra("reviewerName", food.reviewerName)
            intent.putExtra("reviewText", food.reviewText)
            startActivity(intent)
        }

        binding.foodRecyclerView.layoutManager = GridLayoutManager(this, 2)
        binding.foodRecyclerView.adapter = foodAdapter
    }

    private fun setupSearchEditText() {
        binding.edtSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                foodAdapter.filter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    Toast.makeText(this, "شما در صفحه خانه هستید", Toast.LENGTH_SHORT).show()
                    true
                }
                R.id.nav_profile -> {
                    startActivity(Intent(this, ProfileActivity::class.java))
                    true
                }
                R.id.nav_cart -> {
                    startActivity(Intent(this, CartActivity::class.java))
                    true
                }
                R.id.nav_favorite -> {
                    Toast.makeText(this, "علاقه‌مندی‌ها (هنوز پیاده‌سازی نشده)", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }
    }

    private fun filterFoodsByCategory(category: String) {
        val filteredList = if (category == "همه") {
            allFoodItems
        } else {
            allFoodItems.filter { it.category == category }
        }
        foodAdapter.updateFoodList(filteredList)
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.toolbar_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == R.id.menu_item_cart) {
            startActivity(Intent(this, CartActivity::class.java))
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
