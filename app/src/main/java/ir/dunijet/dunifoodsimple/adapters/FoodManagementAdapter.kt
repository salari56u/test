package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import ir.dunijet.dunifoodsimple.data.Food
import ir.dunijet.dunifoodsimple.databinding.ListItemFoodManagementBinding

class FoodManagementAdapter(
    private var foods: List<Food>,
    private val onEditClick: (Food) -> Unit,
    private val onDeleteClick: (Food) -> Unit
) : RecyclerView.Adapter<FoodManagementAdapter.FoodViewHolder>() {

    inner class FoodViewHolder(private val binding: ListItemFoodManagementBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(food: Food) {
            binding.txtFoodName.text = food.txtSubject
            binding.txtFoodPrice.text = "قیمت: ${food.txtPrice.toInt()} هزار تومان"


            binding.btnEdit.setOnClickListener {
                onEditClick(food)
            }

            binding.btnDelete.setOnClickListener {
                onDeleteClick(food)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ListItemFoodManagementBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        holder.bind(foods[position])
    }

    override fun getItemCount(): Int = foods.size

    // متد به‌روزرسانی لیست
    fun updateFoodList(newFoods: List<Food>) {
        foods = newFoods
        notifyDataSetChanged()
    }
}
