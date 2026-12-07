
package com.example.sightspeak

import android.os.Bundle
import android.util.TypedValue
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.WeakHashMap

//this class helps the accesibility preferences selected by the user to be saved across all screens
open class BaseActivity : AppCompatActivity() {
    private val settings = Settings()

    //stores original font size
    private val originalFontSizes = WeakHashMap<TextView, Float>()

    override fun onCreate(savedInstanceState: Bundle?) {
        //applies the users selected theme
        settings.applyTheme(this)
        super.onCreate(savedInstanceState)
    }

    override fun onResume() {
        super.onResume()
        //applies users selected font size
        applyFontSize(window.decorView)
    }

    //changes the text size of textViews and buttons
    private fun applyFontSize(view: View) {
        //checks if text is displayed
        if (view is TextView) {
            //gets selected font size preference from settings
            val multiplier = when (settings.getFontSize(this)) {
                "Large" -> 1.25f
                "Extra Large" -> 1.5f
                else -> 1.0f
            }
            //remembers the font size selected
            val originalSize = originalFontSizes.getOrPut(view) {
                view.textSize
            }
            //applies selected font size
            view.setTextSize(
                TypedValue.COMPLEX_UNIT_PX,
                originalSize * multiplier
            )
        }
        //applies correct font scaling
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                applyFontSize(view.getChildAt(i))
            }
        }
    }
}
