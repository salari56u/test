package ir.dunijet.dunifoodsimple.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ir.dunijet.dunifoodsimple.models.Order
import ir.dunijet.dunifoodsimple.databinding.ItemOrderHistoryBinding

class OrderHistoryAdapter(
    private var orders: List<Order>
) : RecyclerView.Adapter<OrderHistoryAdapter.OrderViewHolder>() {

    fun updateOrders(newOrders: List<Order>) {
        orders = newOrders
        notifyDataSetChanged()
    }

    inner class OrderViewHolder(val binding: ItemOrderHistoryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): OrderViewHolder {
        val binding = ItemOrderHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return OrderViewHolder(binding)
    }

    override fun onBindViewHolder(holder: OrderViewHolder, position: Int) {
        val order = orders[position]
        holder.binding.apply {
            txtOrderId.text = "سفارش شماره: ${order.userId}"
            txtOrderDate.text = "تاریخ: ${order.orderDate}"
            txtOrderTotalPrice.text = "مبلغ کل: ${order.totalPrice} تومان"
            txtOrderStatus.text = "وضعیت: ${order.status}"
        }
    }

    override fun getItemCount(): Int = orders.size
}
