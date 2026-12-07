
package com.example.sightspeak

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale


class ResultsActivity : AppCompatActivity() {

    //androids built-in text-to-speech engine
    private var textToSpeech: TextToSpeech? = null

    //checks whether the speech engine is ready
    private var isTtsReady = false

    //displays the recognised text
    private lateinit var recognisedText: TextView
    //runs when results screen is open
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //loads the results screen XML layout
        setContentView(R.layout.activity_results)

        //connects the kotlin to the XML
        recognisedText = findViewById(R.id.recognisedText)

        val readAloudButton =
            findViewById<Button>(R.id.readAloudButton)

        val backToCameraButton =
            findViewById<Button>(R.id.backToCameraButton)

        //sample text is displayed if no recognised text is provided
        val text = intent.getStringExtra("recognised_text")
            ?: ("Welcome to SightSpeak. " +
                    "This is an example of text being read aloud.")

        //displays text on screen
        recognisedText.text = text

        //prepare text to speech to be used
        textToSpeech = TextToSpeech(this) { status ->

            if (status == TextToSpeech.SUCCESS) {

                //sets the spoken language to english
                val result = textToSpeech?.setLanguage(
                    Locale.ENGLISH
                )

                //checks whether english is supported
                isTtsReady =
                    result != TextToSpeech.LANG_MISSING_DATA &&
                            result != TextToSpeech.LANG_NOT_SUPPORTED
            } else {
                isTtsReady = false
            }
        }

        //read aloud button will read text that is currently displayed
        readAloudButton.setOnClickListener {

            val textToRead = recognisedText.text.toString()
            if (isTtsReady && textToRead.isNotBlank()) {
                //speaks the text using the device speaker
                textToSpeech?.speak(
                    textToRead,
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "SightSpeakReading"
                )

            } else {

                //informs the user if speech is unavailable
                Toast.makeText(
                    this,
                    "Text-to-Speech is not ready",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
        //voes back to previous screen
        backToCameraButton.setOnClickListener {
            finish()
        }
    }

    override fun onDestroy() {

        //stops any speech currently playing
        textToSpeech?.stop()

        //releases the speech engine resources
        textToSpeech?.shutdown()

        super.onDestroy()
    }
}
