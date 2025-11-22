package ir.dunijet.dunifoodsimple

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import ir.dunijet.dunifoodsimple.adapters.AdminPanelPagerAdapter // اطمینان از وجود این ایمپورت
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.databinding.ActivityAdminPanelBinding

class AdminPanelActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAdminPanelBinding
    private lateinit var database: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminPanelBinding.inflate(layoutInflater)
        setContentView(binding.root)

        database = AppDatabase.getDatabase(this)

        setSupportActionBar(binding.toolbarAdminPanel)
        supportActionBar?.title = ""

        setupViewPagerAndTabs()
    }

    private fun setupViewPagerAndTabs() {
        val adapter = AdminPanelPagerAdapter(this)
        binding.viewPagerAdmin.adapter = adapter

        TabLayoutMediator(binding.tabLayoutAdmin, binding.viewPagerAdmin) { tab, position ->
            tab.text = when (position) {
                0 -> "مدیریت غذاها"
                1 -> "مدیریت کاربران"
                2 -> "سفارشات"
                else -> ""
            }
        }.attach()
    }
}
