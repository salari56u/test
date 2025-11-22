package ir.dunijet.dunifoodsimple.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import ir.dunijet.dunifoodsimple.models.Order
import ir.dunijet.dunifoodsimple.adapters.OrderHistoryAdapter
import ir.dunijet.dunifoodsimple.databinding.FragmentOrderHistoryBinding

class OrderHistoryFragment : Fragment() {

    private var _binding: FragmentOrderHistoryBinding? = null
    private val binding get() = _binding!!
    private lateinit var orderHistoryAdapter: OrderHistoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentOrderHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        orderHistoryAdapter = OrderHistoryAdapter(emptyList())
        binding.ordersRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.ordersRecyclerView.adapter = orderHistoryAdapter

        loadOrders()
    }

    private fun loadOrders() {
        val orders = listOf(
            Order(1, 101, 50000.0, System.currentTimeMillis(), "تحویل داده شده"),
            Order(2, 102, 30000.0, System.currentTimeMillis(), "در حال پردازش"),
            Order(3, 103, 45000.0, System.currentTimeMillis(), "لغو شده")
        )
        orderHistoryAdapter.updateOrders(orders)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
