package com.example.core

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.Locale

data class SpeechState(
    val isAvailable: Boolean = false,
    val isInitialized: Boolean = false,
    val activeUtteranceId: String? = null
)

class SpeechHelper(context: Context) {
    private val _state = MutableStateFlow(SpeechState())
    val state: StateFlow<SpeechState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    val engine = tts
                    val res = engine?.setLanguage(Locale.US)
                    val supported = res != TextToSpeech.LANG_MISSING_DATA &&
                        res != TextToSpeech.LANG_NOT_SUPPORTED
                    if (supported) {
                        engine?.setSpeechRate(0.88f)
                        engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) {
                                _state.value = _state.value.copy(activeUtteranceId = utteranceId)
                            }

                            override fun onDone(utteranceId: String?) {
                                if (_state.value.activeUtteranceId == utteranceId) {
                                    _state.value = _state.value.copy(activeUtteranceId = null)
                                }
                            }

                            @Deprecated("Deprecated in Java")
                            override fun onError(utteranceId: String?) {
                                if (_state.value.activeUtteranceId == utteranceId) {
                                    _state.value = _state.value.copy(activeUtteranceId = null)
                                }
                            }
                        })
                    }
                    _state.value = SpeechState(
                        isAvailable = supported,
                        isInitialized = true,
                        activeUtteranceId = null
                    )
                } else {
                    _state.value = SpeechState(
                        isAvailable = false,
                        isInitialized = true,
                        activeUtteranceId = null
                    )
                }
            }
        } catch (_: Exception) {
            _state.value = SpeechState(
                isAvailable = false,
                isInitialized = true,
                activeUtteranceId = null
            )
        }
    }

    fun speak(text: String, utteranceId: String = "tts_${System.currentTimeMillis()}") {
        val engine = tts ?: return
        if (!_state.value.isAvailable) return
        _state.value = _state.value.copy(activeUtteranceId = utteranceId)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
    }

    fun stop() {
        tts?.stop()
        _state.value = _state.value.copy(activeUtteranceId = null)
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}
