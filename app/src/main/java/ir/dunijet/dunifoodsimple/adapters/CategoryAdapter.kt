package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.databinding.ItemCategoryBinding
import ir.dunijet.dunifoodsimple.models.Category

class CategoryAdapter(
    private val categories: List<Category>,
    private val onCategoryClick: (String) -> Unit
) : RecyclerView.Adapter<CategoryAdapter.CategoryViewHolder>() {

    inner class CategoryViewHolder(val binding: ItemCategoryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CategoryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        val category = categories[position]

        holder.binding.apply {
            txtCategoryName.text = category.name
            imgCategoryIcon.setImageResource(category.iconResId)

            root.setOnClickListener {
                onCategoryClick(category.name)
            }
        }
    }

    override fun getItemCount(): Int = categories.size
}
