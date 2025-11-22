package ir.dunijet.dunifoodsimple.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import ir.dunijet.dunifoodsimple.adapters.OrderManagementAdapter
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.OrderEntity
import ir.dunijet.dunifoodsimple.databinding.FragmentOrdersManagementBinding
import ir.dunijet.dunifoodsimple.models.Order

class OrdersManagementFragment : Fragment() {

    private var _binding: FragmentOrdersManagementBinding? = null
    private val binding get() = _binding!!
    private val database by lazy { AppDatabase.getDatabase(requireContext()) }
    private lateinit var orderManagementAdapter: OrderManagementAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrdersManagementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadOrders()
    }

    private fun setupRecyclerView() {
        orderManagementAdapter = OrderManagementAdapter(emptyList())
        binding.ordersRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.ordersRecyclerView.adapter = orderManagementAdapter
    }

    private fun loadOrders() {
        // مشاهده LiveData از دیتابیس برای سفارشات
        database.orderDao().getAllOrders().observe(viewLifecycleOwner) { orderEntities: List<OrderEntity> ->
            // تبدیل OrderEntity به Order مدل برای آداپتر
            val orders = orderEntities.map { entity ->
                Order(
                    id = entity.id,
                    userId = entity.userId,
                    orderDate = entity.orderDate,
                    totalPrice = entity.totalPrice,
                    status = entity.status
                )
            }
            orderManagementAdapter.updateOrderList(orders)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
