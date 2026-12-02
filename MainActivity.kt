package in.vjmobiles.paymentalert

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 36, 28, 36)
            setBackgroundColor(0xFFF7F5FF.toInt())
        }
        layout.addView(TextView(this).apply {
            text = "VJ PAYMENT ALERT"; textSize = 26f
            setTextColor(0xFF4527A0.toInt()); gravity = Gravity.CENTER
        })
        layout.addView(TextView(this).apply {
            text = "Sound alerts for incoming Google Pay and PhonePe notifications. Enable notification access below."
            textSize = 16f; gravity = Gravity.CENTER
            setPadding(0, 24, 0, 24)
        })
        layout.addView(Button(this).apply {
            text = "ENABLE NOTIFICATION ACCESS"
            setOnClickListener { startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS)) }
        })
        layout.addView(Button(this).apply {
            text = "TEST ALERT SOUND"
            setOnClickListener { PaymentNotificationListener.testAlert(this@MainActivity) }
        })
        layout.addView(TextView(this).apply {
            text = "Supported: Google Pay and PhonePe"; gravity = Gravity.CENTER
            setPadding(0, 18, 0, 0)
        })
        setContentView(layout)
    }
}
