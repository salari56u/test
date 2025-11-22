package ir.dunijet.dunifoodsimple

import android.content.Context
import android.content.SharedPreferences

class SharedPrefManager(context: Context) {

    private val PREF_NAME = "UserSession"
    private val KEY_USERNAME = "username"
    private val KEY_ROLE = "role"
    private val KEY_IS_LOGGED_IN = "isLoggedIn" // یک کلید برای وضعیت ورود

    private val sharedPref: SharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    private val editor: SharedPreferences.Editor = sharedPref.edit()

    fun saveUser(username: String, role: String) {
        editor.putString(KEY_USERNAME, username)
        editor.putString(KEY_ROLE, role)
        editor.putBoolean(KEY_IS_LOGGED_IN, true) // وقتی کاربر ذخیره می‌شود، وضعیت ورود را true می‌کنیم
        editor.apply()
    }

    fun getUser(): String? {
        return sharedPref.getString(KEY_USERNAME, null)
    }

    fun getRole(): String {
        // اگر نقشی پیدا نشد، یک مقدار پیش‌فرض (مثلاً "guest" یا یک رشته خالی) برمی‌گرداند
        return sharedPref.getString(KEY_ROLE, "guest") ?: "guest"
    }

    fun isLoggedIn(): Boolean {
        // بررسی می‌کند که آیا کلید isLoggedIn true است یا خیر
        // و همچنین نام کاربری ذخیره شده باشد.
        return sharedPref.getBoolean(KEY_IS_LOGGED_IN, false) && sharedPref.contains(KEY_USERNAME)
    }

    fun clearUser() {
        editor.clear() // پاک کردن تمام اطلاعات ذخیره شده
        editor.apply()
    }
}
