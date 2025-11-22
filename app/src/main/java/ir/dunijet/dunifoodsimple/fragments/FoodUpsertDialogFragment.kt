package ir.dunijet.dunifoodsimple.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.lifecycle.lifecycleScope
import ir.dunijet.dunifoodsimple.data.Food
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.FoodEntity
import ir.dunijet.dunifoodsimple.databinding.DialogAddFoodBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class FoodUpsertDialogFragment(private val foodToEdit: Food? = null) : DialogFragment() {

    private var _binding: DialogAddFoodBinding? = null
    private val binding get() = _binding!!
    private val database by lazy { AppDatabase.getDatabase(requireContext()) }

    var onFoodUpserted: (() -> Unit)? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = DialogAddFoodBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (foodToEdit != null) {
            binding.txtDialogTitle.text = "ویرایش غذا"
            binding.btnSave.text = "ذخیره تغییرات"
            binding.edtFoodName.setText(foodToEdit.txtSubject)
            binding.edtFoodPrice.setText(foodToEdit.txtPrice.toString())
            binding.edtFoodCalories.setText(foodToEdit.txtCalories.toString())
            binding.edtImageUrl.setText(foodToEdit.urlImage)
        } else {
            binding.txtDialogTitle.text = "افزودن غذای جدید"
            binding.btnSave.text = "افزودن"
        }

        binding.btnSave.setOnClickListener {
            val foodName = binding.edtFoodName.text.toString()
            val foodPrice = binding.edtFoodPrice.text.toString().toDoubleOrNull()
            val foodCalories = binding.edtFoodCalories.text.toString().toDoubleOrNull()
            val imageUrl = binding.edtImageUrl.text.toString()

            if (foodName.isEmpty() || foodPrice == null || foodCalories == null || imageUrl.isEmpty()) {
                Toast.makeText(requireContext(), "لطفا همه فیلدها را پر کنید.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val foodEntity = if (foodToEdit != null) {
                FoodEntity(
                    id = foodToEdit.id,
                    txtSubject = foodName,
                    txtCity = foodToEdit.txtCity,
                    urlImage = imageUrl,
                    txtPrice = foodPrice,
                    txtCalories = foodCalories.toString(),
                    rating = foodToEdit.rating,
                    numOfRating = foodToEdit.numOfRating,
                    reviewerName = foodToEdit.reviewerName,
                    reviewText = foodToEdit.reviewText,
                    category = foodToEdit.category
                )
            } else {
                FoodEntity(
                    txtSubject = foodName,
                    txtCity = "Tehran",
                    urlImage = imageUrl,
                    txtPrice = foodPrice,
                    txtCalories = foodCalories.toString(),
                    rating = 0.0f, // *** این خط برای حل خطای Type mismatch اصلاح شد ***
                    numOfRating = 0,
                    reviewerName = "",
                    reviewText = "",
                    category = "Fast Food"
                )
            }

            lifecycleScope.launch(Dispatchers.IO) {
                if (foodToEdit != null) {
                    database.foodDao().updateFood(foodEntity)
                } else {
                    database.foodDao().insertFood(foodEntity)
                }
                withContext(Dispatchers.Main) {
                    onFoodUpserted?.invoke()
                    dismiss()
                }
            }
        }

        binding.btnCancel.setOnClickListener {
            dismiss()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
