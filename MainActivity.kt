package com.asif.kothaai

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Settings
import android.speech.RecognizerIntent
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val pad = (22 * resources.displayMetrics.density).toInt()
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(pad, pad * 2, pad, pad)
            setBackgroundColor(0xFF101827.toInt())
        }
        fun text(value: String, size: Float, color: Int, bold: Boolean = false) = TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(typeface, android.graphics.Typeface.BOLD)
            gravity = Gravity.CENTER
            setPadding(0, pad / 2, 0, pad / 2)
        }
        root.addView(text("🎙  Asif er Kotha Ai", 26f, 0xFFFFC247.toInt(), true))
        root.addView(text("আপনার কথা, আপনার কিবোর্ডে", 16f, 0xFFFFFFFF.toInt()))
        root.addView(text("প্রথমে মাইক্রোফোন ব্যবহারের অনুমতি দিন। এরপর Android Settings থেকে কিবোর্ডটি চালু করে ডিফল্ট কিবোর্ড হিসেবে নির্বাচন করুন।", 16f, 0xFFD5DCE8.toInt()))
        val permission = Button(this).apply {
            text = "মাইক্রোফোন অনুমতি দিন"
            setOnClickListener {
                if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED)
                    requestPermissions(arrayOf(Manifest.permission.RECORD_AUDIO), 41)
                else Toast.makeText(this@MainActivity, "মাইক্রোফোন অনুমতি আগে থেকেই চালু আছে", Toast.LENGTH_SHORT).show()
            }
        }
        root.addView(permission)
        root.addView(Button(this).apply {
            text = "কিবোর্ড চালু / নির্বাচন করুন"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
        })
        root.addView(Button(this).apply {
            text = "কিবোর্ড সেটিংসে যান"
            setOnClickListener { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SUBTYPE_SETTINGS)) }
        })
        root.addView(text("ব্যবহার: যেকোনো লেখার ঘর খুলুন → কিবোর্ডে 🌐/কিবোর্ড বদলানোর অপশন থেকে Asif er Kotha Ai নির্বাচন করুন → 🎙 চাপুন।", 14f, 0xFFB8C2D4.toInt()))
        setContentView(root)
    }
}
