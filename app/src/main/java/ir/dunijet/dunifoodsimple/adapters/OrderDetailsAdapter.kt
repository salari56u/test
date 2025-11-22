package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.R
import ir.dunijet.dunifoodsimple.models.OrderDetails
import java.text.SimpleDateFormat
import java.util.*

class OrderDetailsAdapter(private val orderList: MutableList<OrderDetails>) :
    RecyclerView.Adapter<OrderDetailsAdapter.OrderViewHolder>() {

    class OrderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvUserName: TextView = itemView.findViewById(R.id.tvUserName)
        val tvFoodName: TextView = itemView.findViewById(R.id.tvFoodName)
        val tvQuantity: TextView = itemView.findViewById(R.id.tvQuantity)
        val tvFoodPrice: TextView = itemView.findViewById(R.id.tvFoodPrice)
        val tvOrderTimestamp: TextView = itemView.findViewById(R.id.tvOrderTimestamp)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_order_detail, parent, false)
        return OrderViewHolder(view)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orderList[position]
        holder.tvUserName.text = "نام کاربر: ${order.userName}"
        holder.tvFoodName.text = "غذا: ${order.foodName}"
        holder.tvQuantity.text = "تعداد: ${order.quantity}"
        holder.tvFoodPrice.text = "قیمت واحد: ${order.foodPrice} تومان"

        // تبدیل timestamp به تاریخ و زمان قابل خواندن
        val sdf = SimpleDateFormat("yyyy/MM/dd - HH:mm", Locale.getDefault())
        val date = Date(order.orderTimestamp)
        holder.tvOrderTimestamp.text = "تاریخ سفارش: ${sdf.format(date)}"
    }

    override fun getItemCount(): Int = orderList.size

    fun updateData(newOrderList: List<OrderDetails>) {
        orderList.clear()
        orderList.addAll(newOrderList)
        notifyDataSetChanged()
    }
}
