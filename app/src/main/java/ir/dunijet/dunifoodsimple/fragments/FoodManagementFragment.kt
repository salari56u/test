package ir.dunijet.dunifoodsimple.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import ir.dunijet.dunifoodsimple.adapters.FoodManagementAdapter
import ir.dunijet.dunifoodsimple.data.Food
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.FoodEntity
import ir.dunijet.dunifoodsimple.databinding.FragmentFoodManagementBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FoodManagementFragment : Fragment() {

    private var _binding: FragmentFoodManagementBinding? = null
    private val binding get() = _binding!!
    private val database by lazy { AppDatabase.getDatabase(requireContext()) }
    private lateinit var foodManagementAdapter: FoodManagementAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFoodManagementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadFoods() // شروع به مشاهده تغییرات دیتابیس

        binding.fabAddFood.setOnClickListener {
            // برای افزودن غذا، دیالوگ را بدون ارسال شیء Food باز می‌کنیم
            val dialog = FoodUpsertDialogFragment()
            dialog.onFoodUpserted = {
                Toast.makeText(requireContext(), "غذا با موفقیت اضافه شد", Toast.LENGTH_SHORT).show()
                // LiveData به طور خودکار UI را به‌روزرسانی می‌کند، نیازی به فراخوانی دستی loadFoods نیست
            }
            dialog.show(childFragmentManager, "FoodAddDialog")
        }
    }

    private fun setupRecyclerView() {
        foodManagementAdapter = FoodManagementAdapter(emptyList(),
            onEditClick = { food ->
                // برای ویرایش غذا، دیالوگ را با ارسال شیء Food مورد نظر باز می‌کنیم
                val dialog = FoodUpsertDialogFragment(food)
                dialog.onFoodUpserted = {
                    Toast.makeText(requireContext(), "غذا با موفقیت ویرایش شد", Toast.LENGTH_SHORT).show()
                    // LiveData به طور خودکار UI را به‌روزرسانی می‌کند
                }
                dialog.show(childFragmentManager, "FoodEditDialog")
            },
            onDeleteClick = { food ->
                deleteFood(food) // فراخوانی تابع حذف
            }
        )
        binding.foodRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.foodRecyclerView.adapter = foodManagementAdapter
    }

    private fun loadFoods() {
        // مشاهده تغییرات دیتابیس با LiveData
        // هر زمان که لیست غذاها در دیتابیس تغییر کند، این بلاک اجرا می‌شود و لیست UI را به‌روز می‌کند
        database.foodDao().getAllFoods().observe(viewLifecycleOwner) { foodEntities ->
            val foods = foodEntities.map { entity ->
                Food(
                    id = entity.id,
                    txtSubject = entity.txtSubject,
                    txtCity = entity.txtCity,
                    urlImage = entity.urlImage,
                    txtPrice = entity.txtPrice,
                    txtCalories = entity.txtCalories,
                    rating = entity.rating,
                    numOfRating = entity.numOfRating,
                    reviewerName = entity.reviewerName,
                    reviewText = entity.reviewText,
                    category = entity.category
                )
            }
            foodManagementAdapter.updateFoodList(foods)
        }
    }

    private fun deleteFood(food: Food) {
        lifecycleScope.launch(Dispatchers.IO) {
            database.foodDao().deleteFood(food.id) // حذف غذا از دیتابیس
            withContext(Dispatchers.Main) {
                Toast.makeText(requireContext(), "${food.txtSubject} حذف شد", Toast.LENGTH_SHORT).show()
                // LiveData به طور خودکار UI را به‌روزرسانی می‌کند
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
