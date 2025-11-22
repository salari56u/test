package ir.dunijet.dunifoodsimple.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import ir.dunijet.dunifoodsimple.adapters.UserManagementAdapter
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.databinding.FragmentUserManagementBinding

class UserManagementFragment : Fragment() {

    private var _binding: FragmentUserManagementBinding? = null
    private val binding get() = _binding!!
    private val database by lazy { AppDatabase.getDatabase(requireContext()) }
    private lateinit var userManagementAdapter: UserManagementAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentUserManagementBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        loadUsers()
    }

    private fun setupRecyclerView() {
        userManagementAdapter = UserManagementAdapter(emptyList()) { user ->
            // می‌توانید در اینجا عملیات کلیک روی آیتم کاربر را پیاده‌سازی کنید
        }
        binding.usersRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.usersRecyclerView.adapter = userManagementAdapter
    }

    private fun loadUsers() {
        database.userDao().getAllUsers().observe(viewLifecycleOwner) { userEntities ->
            userManagementAdapter.updateUserList(userEntities)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
