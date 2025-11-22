package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import ir.dunijet.dunifoodsimple.database.AppDatabase
import ir.dunijet.dunifoodsimple.database.UserEntity
import ir.dunijet.dunifoodsimple.databinding.ActivityRegisterBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val database by lazy { AppDatabase.getDatabase(this) }
    private lateinit var sharedPrefManager: SharedPrefManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sharedPrefManager = SharedPrefManager(this)

        // ساخت ادمین پیش‌فرض فقط یک بار
        createDefaultAdminIfNeeded()

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // --- دکمه ثبت نام (برای ثبت نام مشتریان جدید) ---
        binding.btnSignUp.setOnClickListener {
            val username = binding.edtUsername.text.toString().trim()
            val password = binding.edtPassword.text.toString().trim()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    val existingUser = database.userDao().getUserByUsername(username)
                    if (existingUser == null) {
                        val passwordHash = password.hashCode().toString()
                        val newUser = UserEntity(
                            username = username,
                            passwordHash = passwordHash,
                            role = "customer", // نقش پیش‌فرض برای ثبت نام جدید همیشه "customer" است
                            firstName = "",
                            lastName = "",
                            email = "",
                            phone = ""
                        )
                        database.userDao().insertUser(newUser)
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@RegisterActivity, "ثبت نام موفق بود!", Toast.LENGTH_SHORT).show()
                            sharedPrefManager.saveUser(newUser.username, newUser.role)
                            navigateToAppropriateScreen(newUser.role)
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@RegisterActivity, "این نام کاربری قبلاً ثبت شده است.", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            } else {
                Toast.makeText(this, "لطفاً نام کاربری و رمز عبور را وارد کنید.", Toast.LENGTH_SHORT).show()
            }
        }

        // --- دکمه ورود (برای ورود کاربران ثبت نام شده، شامل سایر ادمین‌ها اگر از قبل ثبت شده باشند) ---
        binding.btnSignIn.setOnClickListener {
            val username = binding.edtUsername.text.toString().trim()
            val password = binding.edtPassword.text.toString().trim()
            val passwordHash = password.hashCode().toString()

            if (username.isNotEmpty() && password.isNotEmpty()) {
                lifecycleScope.launch(Dispatchers.IO) {
                    val user = database.userDao().getUserByUsername(username)
                    if (user != null && user.passwordHash == passwordHash) {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@RegisterActivity, "ورود موفقیت‌آمیز بود!", Toast.LENGTH_SHORT).show()
                            sharedPrefManager.saveUser(user.username, user.role)
                            navigateToAppropriateScreen(user.role)
                        }
                    } else {
                        withContext(Dispatchers.Main) {
                            Toast.makeText(this@RegisterActivity, "نام کاربری یا رمز عبور اشتباه است.", Toast.LENGTH_SHORT).show()
                        }
                    }
                }
            } else {
                Toast.makeText(this, "لطفاً نام کاربری و رمز عبور را وارد کنید.", Toast.LENGTH_SHORT).show()
            }
        }

        // --- دکمه ورود مهمان ---
        binding.btnGuestLogin.setOnClickListener {
            sharedPrefManager.saveUser("guest", "guest")
            navigateToAppropriateScreen("guest")
            Toast.makeText(this, "ورود به عنوان مهمان", Toast.LENGTH_SHORT).show()
        }

        // *** منطق دکمه جدید "ورود به پنل ادمین" ***
        binding.btnAdminLogin.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                val defaultAdminUsername = "admin"
                val defaultAdminPasswordHash = "admin".hashCode().toString() // رمز عبور: "admin"

                val adminUser = database.userDao().getUserByUsername(defaultAdminUsername)

                if (adminUser != null && adminUser.passwordHash == defaultAdminPasswordHash && adminUser.role == "admin") {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(this@RegisterActivity, "ورود ادمین موفقیت‌آمیز بود!", Toast.LENGTH_SHORT).show()
                        sharedPrefManager.saveUser(adminUser.username, adminUser.role)
                        navigateToAppropriateScreen(adminUser.role)
                    }
                } else {
                    withContext(Dispatchers.Main) {
                        // این پیام نمایش داده می‌شود اگر کاربر ادمین پیش‌فرض به هر دلیلی در دیتابیس نباشد
                        // (که نباید اتفاق بیفتد اگر createDefaultAdminIfNeeded درست کار کند)
                        Toast.makeText(this@RegisterActivity, "کاربر ادمین پیش‌فرض یافت نشد یا اطلاعات اشتباه است.", Toast.LENGTH_LONG).show()
                    }
                }
            }
        }
    }

    private fun navigateToAppropriateScreen(role: String) {
        val intent = if (role == "admin") {
            Intent(this, AdminPanelActivity::class.java)
        } else {
            Intent(this, MainActivity::class.java)
        }
        startActivity(intent)
        finish()
    }

    private fun createDefaultAdminIfNeeded() {
        lifecycleScope.launch(Dispatchers.IO) {
            val adminUser = database.userDao().getUserByUsername("admin")
            if (adminUser == null) {
                val admin = UserEntity(
                    username = "admin",
                    passwordHash = "admin".hashCode().toString(),
                    role = "admin",
                    firstName = "ادمین",
                    lastName = "",
                    email = "",
                    phone = ""
                )
                database.userDao().insertUser(admin)

            }
        }
    }
}
