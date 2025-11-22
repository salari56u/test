package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import ir.dunijet.dunifoodsimple.MainActivity
import ir.dunijet.dunifoodsimple.RegisterActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({


            val sharedPreferences = getSharedPreferences("user_prefs", MODE_PRIVATE)
            val isLoggedIn = sharedPreferences.getBoolean("isLoggedIn", false)

            if (isLoggedIn) {
                startActivity(Intent(this,MainActivity::class.java))
            } else {
                startActivity(Intent(this,RegisterActivity::class.java))
            }

            finish()

        }, 2000)
    }
}

