package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.models.Order // فرض بر وجود این دیتا کلاس
import ir.dunijet.dunifoodsimple.databinding.ListItemOrderBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class OrderManagementAdapter(private var orders: List<Order>) :
    RecyclerView.Adapter<OrderManagementAdapter.OrderViewHolder>() {

    class OrderViewHolder(private val binding: ListItemOrderBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(order: Order) {
            binding.txtOrderId.text = "شماره سفارش: #${order.id}"
            // تبدیل زمان UNIX به تاریخ قابل خواندن
            val dateFormat = SimpleDateFormat("yyyy/MM/dd HH:mm:ss", Locale.getDefault())
            val date = Date(order.orderDate)
            binding.txtOrderDate.text = "تاریخ سفارش: ${dateFormat.format(date)}"
            binding.txtOrderUser.text = "کاربر: ${order.userId}"
            binding.txtOrderTotal.text = "مبلغ کل: ${order.totalPrice.toInt()} تومان"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ListItemOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        holder.bind(orders[position])
    }

    override fun getItemCount() = orders.size

    fun updateOrderList(newOrders: List<Order>) {
        orders = newOrders
        notifyDataSetChanged()
    }
}
