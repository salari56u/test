
package ir.dunijet.dunifoodsimple

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import ir.dunijet.dunifoodsimple.databinding.ActivityOrderConfirmationBinding
import java.util.UUID // برای تولید کد شناسه منحصر به فرد

class OrderConfirmationActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOrderConfirmationBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOrderConfirmationBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val trackingCode = generateTrackingCode()
        binding.txtTrackingCode.text = trackingCode


        binding.btnBackToMain.setOnClickListener {

            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }


    private fun generateTrackingCode(): String {

        val uniqueId = UUID.randomUUID().toString().substring(0, 8).uppercase()

        return "DLV-$uniqueId"
    }


    override fun onBackPressed() {

        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)
        finish()
    }
}