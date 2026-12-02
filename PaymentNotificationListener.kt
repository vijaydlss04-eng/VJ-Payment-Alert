package in.vjmobiles.paymentalert

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Bundle
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.app.Notification
import android.speech.tts.TextToSpeech
import java.util.Locale

class PaymentNotificationListener : NotificationListenerService() {
    private var tts: TextToSpeech? = null
    private var lastAlertKey = ""
    private var lastAlertAt = 0L

    override fun onCreate() {
        super.onCreate()
        tts = TextToSpeech(applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) tts?.language = Locale("en", "IN")
        }
    }

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val pkg = sbn.packageName
        if (pkg != GPAY && pkg != PHONEPE) return
        val extras: Bundle = sbn.notification.extras ?: return
        val title = extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
        val text = (extras.getCharSequence(Notification.EXTRA_BIG_TEXT)
            ?: extras.getCharSequence(Notification.EXTRA_TEXT))?.toString().orEmpty()
        val message = "$title $text"
        if (!isIncomingPayment(message)) return

        val now = System.currentTimeMillis()
        val key = "$pkg|$message"
        if (key == lastAlertKey && now - lastAlertAt < 8000) return
        lastAlertKey = key
        lastAlertAt = now

        playTone()
        val amount = Regex("(?:₹|Rs\\.?\\s?)([\\d,]+(?:\\.\\d{1,2})?)", RegexOption.IGNORE_CASE)
            .find(message)?.groupValues?.get(1)
        val appName = if (pkg == GPAY) "Google Pay" else "PhonePe"
        val spoken = if (amount != null) "Payment received. Rupees $amount. Via $appName"
                     else "Payment received via $appName"
        tts?.speak(spoken, TextToSpeech.QUEUE_FLUSH, null, "vj-payment-$now")
    }

    private fun isIncomingPayment(message: String): Boolean {
        val s = message.lowercase(Locale.ROOT)
        val positive = listOf("received", "credited", "sent you", "has paid you", "payment from")
        val negative = listOf("you paid", "you sent", "payment successful", "recharge", "bill paid")
        return positive.any { s.contains(it) } && negative.none { s.contains(it) }
    }

    private fun playTone() {
        try {
            val tone = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
            tone.startTone(ToneGenerator.TONE_PROP_ACK, 500)
            android.os.Handler(mainLooper).postDelayed({ tone.release() }, 700)
        } catch (_: Exception) { }
    }

    override fun onDestroy() {
        tts?.stop(); tts?.shutdown(); tts = null
        super.onDestroy()
    }

    companion object {
        private const val GPAY = "com.google.android.apps.nbu.paisa.user"
        private const val PHONEPE = "com.phonepe.app"

        fun testAlert(context: Context) {
            val tone = ToneGenerator(AudioManager.STREAM_NOTIFICATION, 100)
            tone.startTone(ToneGenerator.TONE_PROP_ACK, 500)
            android.os.Handler(context.mainLooper).postDelayed({ tone.release() }, 700)
        }
    }
}
