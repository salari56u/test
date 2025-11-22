package ir.dunijet.dunifoodsimple.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import ir.dunijet.dunifoodsimple.fragments.FoodManagementFragment
import ir.dunijet.dunifoodsimple.fragments.OrdersManagementFragment
import ir.dunijet.dunifoodsimple.fragments.UserManagementFragment

class AdminPanelPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int {
        return 3
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> FoodManagementFragment()
            1 -> UserManagementFragment()
            2 -> OrdersManagementFragment()
            else -> FoodManagementFragment()
        }
    }
}