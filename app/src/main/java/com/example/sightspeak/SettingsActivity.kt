
package com.example.sightspeak

import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup

//allows users to change their font size and colour preferences
class SettingsActivity : BaseActivity() {

    private val settings = Settings()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //displays the accessibility settings layout
        setContentView(R.layout.activity_settings)

        //finds the theme and font size options
        val themeRadioGroup =
            findViewById<RadioGroup>(R.id.themeRadioGroup)
        val fontRadioGroup =
            findViewById<RadioGroup>(R.id.fontRadioGroup)

        //finds the Back button
        val backButton =
            findViewById<Button>(R.id.backFromSettingsButton)

        //gets users selected theme, light mode is the default
        if (settings.isDarkMode(this)) {
            themeRadioGroup.check(R.id.darkModeRadio)
        } else {
            themeRadioGroup.check(R.id.lightModeRadio)
        }

        //gets users selected font size, medium is the default
        when (settings.getFontSize(this)) {
            "Large" -> fontRadioGroup.check(R.id.largeFontRadio)
            "Extra Large" -> fontRadioGroup.check(R.id.extraLargeFontRadio)
            else -> fontRadioGroup.check(R.id.mediumFontRadio)
        }

        //saves and applies preferences
        themeRadioGroup.setOnCheckedChangeListener { _, checkedId ->
            //checks if dark mode was selected
            val darkModeSelected = checkedId == R.id.darkModeRadio

            //saves selected theme
            settings.saveDarkMode(this, darkModeSelected)

            //applies selected theme
            settings.applyTheme(this)
        }

       //saves selected font size
        fontRadioGroup.setOnCheckedChangeListener { _, checkedId ->

            //checks which font size was selected
            val selectedSize = when (checkedId) {
                R.id.largeFontRadio -> "Large"
                R.id.extraLargeFontRadio -> "Extra Large"
                else -> "Medium"
            }

            //saves selected font size
            settings.saveFontSize(this, selectedSize)

            //refreshes the screen to apply the new font size
            recreate()
        }

        //return to the last screen
        backButton.setOnClickListener {
            finish()
        }
    }
}
