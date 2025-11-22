package ir.dunijet.dunifoodsimple

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import androidx.appcompat.app.AppCompatActivity
import ir.dunijet.dunifoodsimple.databinding.ActivityPaymentGatewayBinding

class PaymentGatewayActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPaymentGatewayBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPaymentGatewayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // شروع تایمر 10 ثانیه‌ای
        startRedirectTimer()
    }

    private fun startRedirectTimer() {
        object : CountDownTimer(10000, 1000) {

            override fun onTick(millisUntilFinished: Long) {

                val secondsLeft = millisUntilFinished / 1000
                binding.txtTimer.text = "انتقال تا ${secondsLeft} ثانیه دیگر"
            }

            override fun onFinish() {

                val intent = Intent(this@PaymentGatewayActivity, OrderConfirmationActivity::class.java)
                startActivity(intent)
                finish()
            }
        }.start()
    }
}
