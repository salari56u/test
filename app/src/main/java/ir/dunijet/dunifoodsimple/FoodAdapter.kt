package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Filter
import android.widget.Filterable
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide // این خط را اضافه کنید
import ir.dunijet.dunifoodsimple.R
import ir.dunijet.dunifoodsimple.data.Food
import ir.dunijet.dunifoodsimple.databinding.ItemFoodBinding // مطمئن شوید ایمپورت binding صحیح است
import java.util.Locale

class FoodAdapter(
    private var foodList: List<Food>,
    private val onItemClicked: (Food) -> Unit
) : RecyclerView.Adapter<FoodAdapter.FoodViewHolder>(), Filterable {

    private var originalFoodList: ArrayList<Food> = ArrayList(foodList)
    private var filteredFoodList: ArrayList<Food> = ArrayList(foodList)

    fun updateFoodList(newFoodList: List<Food>) {
        foodList = newFoodList
        originalFoodList = ArrayList(newFoodList)
        filteredFoodList = ArrayList(newFoodList)
        notifyDataSetChanged()
    }

    inner class FoodViewHolder(val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val currentFood = filteredFoodList[position]
        holder.binding.apply {
            // *** این بخش از کد را اضافه کنید ***
            Glide.with(root.context)
                .load(currentFood.urlImage)
                .placeholder(R.drawable.food_placeholder) // مطمئن شوید این drawable در پروژه شما وجود دارد
                .error(R.drawable.food_placeholder) // مطمئن شوید این drawable در پروژه شما وجود دارد
            // مطمئن شوید ID ImageView در item_food.xml برابر itemImg است
            // **********************************

            itemTxtSubject.text = currentFood.txtSubject
            itemTxtCity.text = currentFood.txtCity
            itemTxtPrice.text = "${currentFood.txtPrice} هزار تومان"
            itemTxtCalories.text = "کالری: ${currentFood.txtCalories}"
            itemRatingMain.rating = currentFood.rating
            itemTxtRating.text = "(${currentFood.numOfRating} Ratings)"

            if (!currentFood.reviewerName.isNullOrEmpty() && !currentFood.reviewText.isNullOrEmpty()) {
                itemTxtReviewerName.text = "نقد از: ${currentFood.reviewerName}"
                itemTxtReviewText.text = currentFood.reviewText
                itemTxtReviewerName.visibility = View.VISIBLE
                itemTxtReviewText.visibility = View.VISIBLE
            } else {
                itemTxtReviewerName.visibility = View.GONE
                itemTxtReviewText.visibility = View.GONE
            }

            root.setOnClickListener {
                onItemClicked(currentFood)
            }
        }
    }

    override fun getItemCount(): Int = filteredFoodList.size

    override fun getFilter(): Filter {
        return object : Filter() {
            override fun performFiltering(constraint: CharSequence?): FilterResults {
                val charSearch = constraint.toString().lowercase(Locale.getDefault())
                val results = FilterResults()

                if (charSearch.isEmpty()) {
                    results.values = originalFoodList
                } else {
                    val resultList = ArrayList<Food>()
                    for (row in originalFoodList) {
                        if (row.txtSubject.lowercase(Locale.getDefault()).contains(charSearch) ||
                            row.txtCity.lowercase(Locale.getDefault()).contains(charSearch) ||
                            (row.reviewerName?.lowercase(Locale.getDefault())?.contains(charSearch) == true) ||
                            (row.reviewText?.lowercase(Locale.getDefault())?.contains(charSearch) == true) ||
                            (row.category?.lowercase(Locale.getDefault())?.contains(charSearch) == true)
                        ) {
                            resultList.add(row)
                        }
                    }
                    results.values = resultList
                }
                return results
            }

            @Suppress("UNCHECKED_CAST")
            override fun publishResults(constraint: CharSequence?, results: FilterResults?) {
                filteredFoodList = results?.values as ArrayList<Food>
                notifyDataSetChanged()
            }
        }
    }
}
