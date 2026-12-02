package com.denisxit.app
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.webkit.JavascriptInterface
import android.widget.Toast
import androidx.core.app.NotificationCompat

class DenisxitBridge(private val context: Context) {

    private val channelId = "denisxit_overlay_channel"

    init {
        createNotificationChannel()
    }

    // 1. Fungsi untuk memunculkan notifikasi di layar HP
    @JavascriptInterface
    fun showNotification(title: String, message: String) {
        val notificationManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setOngoing(true) // Notifikasi tetap menempel selama aktif
            .build()

        notificationManager.notify(101, notification)
    }

    // 2. Fungsi Koneksi Tidak Langsung (Membuka aplikasi target lewat Package Name)
    @JavascriptInterface
    fun launchTargetApp(packageName: String, aimlockValue: Int) {
        val launchIntent: Intent? = context.packageManager.getLaunchIntentForPackage(packageName)
        if (launchIntent != null) {
            launchIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launchIntent)
        } else {
            Toast.makeText(
                context,
                "Aplikasi target tidak terinstal di HP ini",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    // 3. Fungsi mengatur status aktif/mati (menghapus notif jika OFF)
    @JavascriptInterface
    fun setServiceState(isActive: Boolean, aimlockValue: Int, multiplier: Float) {
        if (!isActive) {
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.cancel(101)
        }
    }

    @JavascriptInterface
    fun setTouchSensitivity(aimlockValue: Int, multiplier: Float) {
        // Menyimpan profil konfigurasi lokal di aplikasi
    }

    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Denisxit Status"
            val importance = NotificationManager.IMPORTANCE_HIGH
            val channel = NotificationChannel(channelId, name, importance)
            val notificationManager =
                context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
}
