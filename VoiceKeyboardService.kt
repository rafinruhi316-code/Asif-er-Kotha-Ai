package com.asif.kothaai

import android.inputmethodservice.InputMethodService
import android.content.Intent
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.view.View
import android.view.inputmethod.InputConnection
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast
import java.util.Locale

class VoiceKeyboardService : InputMethodService() {
    private var recognizer: SpeechRecognizer? = null
    private var language = "bn-BD"
    private var micButton: Button? = null

    override fun onCreateInputView(): View {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(8, 8, 8, 8)
            setBackgroundColor(0xFF172033.toInt())
        }
        val top = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
        val brand = Button(this).apply { text = "Asif er Kotha Ai"; isAllCaps = false; isEnabled = false }
        micButton = Button(this).apply { text = "🎙 বলুন"; isAllCaps = false; setOnClickListener { startVoiceInput() } }
        val lang = Button(this).apply {
            text = "বাংলা"
            isAllCaps = false
            setOnClickListener {
                language = if (language == "bn-BD") "en-US" else "bn-BD"
                text = if (language == "bn-BD") "বাংলা" else "English"
                Toast.makeText(this@VoiceKeyboardService, "ভাষা: $text", Toast.LENGTH_SHORT).show()
            }
        }
        top.addView(brand, LinearLayout.LayoutParams(0, -2, 1f)); top.addView(lang); top.addView(micButton)
        root.addView(top)
        val rows = listOf(listOf("১","২","৩","৪","৫","৬","৭","৮","৯","০"), listOf("ক","খ","গ","ঘ","চ","জ","ট","ড","ত"), listOf("া","ি","ী","ু","ূ","ে","ৈ","ো","ৌ"), listOf("⌫","?","!","।",",","␣","↵"))
        rows.forEach { row ->
            val line = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            row.forEach { key ->
                val b = Button(this).apply {
                    text = key; isAllCaps = false; textSize = 16f
                    setOnClickListener { insertKey(key) }
                }
                line.addView(b, LinearLayout.LayoutParams(0, -2, 1f))
            }
            root.addView(line)
        }
        return root
    }

    private fun insertKey(key: String) {
        val ic: InputConnection = currentInputConnection ?: return
        when (key) {
            "⌫" -> ic.deleteSurroundingText(1, 0)
            "␣" -> ic.commitText(" ", 1)
            "↵" -> ic.commitText("\n", 1)
            else -> ic.commitText(key, 1)
        }
    }

    private fun startVoiceInput() {
        if (!SpeechRecognizer.isRecognitionAvailable(this)) {
            Toast.makeText(this, "এই ফোনে Speech Recognition সেবা পাওয়া যায়নি", Toast.LENGTH_LONG).show(); return
        }
        recognizer?.destroy()
        recognizer = SpeechRecognizer.createSpeechRecognizer(this).also { sr ->
            sr.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) { micButton?.text = "শুনছি…" }
                override fun onBeginningOfSpeech() {}
                override fun onRmsChanged(rmsdB: Float) {}
                override fun onBufferReceived(buffer: ByteArray?) {}
                override fun onEndOfSpeech() { micButton?.text = "🎙 বলুন" }
                override fun onError(error: Int) {
                    micButton?.text = "🎙 আবার বলুন"
                    Toast.makeText(this@VoiceKeyboardService, "কথা বোঝা যায়নি বা নেটওয়ার্ক সমস্যা হয়েছে। আবার চেষ্টা করুন।", Toast.LENGTH_SHORT).show()
                }
                override fun onResults(results: Bundle?) {
                    micButton?.text = "🎙 বলুন"
                    val spoken = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)?.firstOrNull().orEmpty()
                    if (spoken.isNotBlank()) currentInputConnection?.commitText(cleanPunctuation(spoken), 1)
                }
                override fun onPartialResults(partialResults: Bundle?) {}
                override fun onEvent(eventType: Int, params: Bundle?) {}
            })
            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, language)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, language)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
                putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, false)
            }
            sr.startListening(intent)
        }
    }

    private fun cleanPunctuation(raw: String): String {
        val s = raw.trim()
        if (s.isEmpty()) return s
        val ending = if (s.endsWith("।") || s.endsWith(".") || s.endsWith("?") || s.endsWith("!")) "" else "।"
        return s + ending + " "
    }

    override fun onDestroy() {
        recognizer?.destroy(); recognizer = null
        super.onDestroy()
    }
}
