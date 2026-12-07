
package com.example.sightspeak

import android.content.Intent
import android.os.Bundle
import android.widget.Button

class MainActivity : BaseActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //displays the home screen layout
        setContentView(R.layout.activity_main)

        //finds the buttons in the home screen
        val cameraButton = findViewById<Button>(R.id.openCameraButton)
        val settingsButton = findViewById<Button>(R.id.settingsButton)

        //opens the camera screen when selected
        cameraButton.setOnClickListener {
            val intent = Intent(this, CameraActivity::class.java)
            startActivity(intent)
        }

        //opens the accessibility settings screen
        settingsButton.setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }
    }
}
