
package ir.dunijet.dunifoodsimple

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView // این ایمپورت را اگر فقط برای imgCartItem استفاده میشد میتوانید حذف کنید
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView


class CartAdapter(private val cartItems: List<CartItem>) :
    RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    inner class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // val imgCartItem: ImageView = itemView.findViewById(R.id.imgCartItem) // این خط را حذف کنید
        val txtCartItemName: TextView = itemView.findViewById(R.id.txtCartItemName)
        val txtCartItemPrice: TextView = itemView.findViewById(R.id.txtCartItemPrice)
        val txtCartItemQuantity: TextView = itemView.findViewById(R.id.txtCartItemQuantity)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val currentItem = cartItems[position]



        holder.txtCartItemName.text = currentItem.foodName
        holder.txtCartItemPrice.text = "${currentItem.foodPrice} هزار تومان"
        holder.txtCartItemQuantity.text = "x${currentItem.quantity}"
    }

    override fun getItemCount(): Int {
        return cartItems.size
    }
}
