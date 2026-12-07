package com.example.sightspeak

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast

import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

// CameraX imports.
import androidx.camera.core.CameraSelector
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView

import androidx.core.content.ContextCompat

import java.io.File
import java.text.SimpleDateFormat
import java.util.Locale

class CameraActivity : AppCompatActivity() {

    //stores the camera preview from the XML layout
    private lateinit var previewView: PreviewView

    //used by CameraX to capture photographs
    private var imageCapture: ImageCapture? = null
    //request camera permission from user, if permission is given the camera starts
    //if not a message is displayed
    private val cameraPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted ->

            if (isGranted) {
                startCamera()
            } else {
                Toast.makeText(
                    this,
                    "Camera permission is required",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

    //runs when the camera screen is opened
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //loads the XML camera layout
        setContentView(R.layout.activity_camera)

        //connects Kotlin to the XML components
        previewView = findViewById(R.id.previewView)

        val takePhotoButton =
            findViewById<Button>(R.id.takePhotoButton)

        val backButton =
            findViewById<Button>(R.id.backButton)

        //checks whether camera permission is granted
        if (ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            startCamera()
        } else {
            //requests permission if it has not been granted
            cameraPermissionLauncher.launch(
                Manifest.permission.CAMERA
            )
        }

        //takes a photo when the button is pressed
        takePhotoButton.setOnClickListener {
            takePhoto()
        }

        //returns to the home screen
        backButton.setOnClickListener {
            finish()
        }
    }

    //starts the camera using CameraX, used android developers tutorial for this
    private fun startCamera() {

        //gets the CameraX camera provider
        val cameraProviderFuture =
            ProcessCameraProvider.getInstance(this)

        cameraProviderFuture.addListener({

            try {
                //gets the camera provider
                val cameraProvider =
                    cameraProviderFuture.get()

                //creates the live camera previe
                val preview = Preview.Builder()
                    .build()
                    .also {
                        //connects the preview to the XML view
                        it.setSurfaceProvider(
                            previewView.surfaceProvider
                        )
                    }

                //creates the photo capture functionality
                imageCapture = ImageCapture.Builder()
                    .build()

                //selects the rear camera
                val cameraSelector =
                    CameraSelector.DEFAULT_BACK_CAMERA

                // removes previously connected camera use cases
                cameraProvider.unbindAll()

                //connects to a live camera preview
                cameraProvider.bindToLifecycle(
                    this,
                    cameraSelector,
                    preview,
                    imageCapture
                )

            } catch (exception: Exception) {
                //records the error for debugging
                Log.e(
                    "SightSpeak",
                    "Camera failed to start",
                    exception
                )
                //tells user camera couldnt start
                Toast.makeText(
                    this,
                    "Unable to start camera",
                    Toast.LENGTH_LONG
                ).show()
            }

        }, ContextCompat.getMainExecutor(this))
    }

    //takes  a photo using CameraX image capture
    private fun takePhoto() {

        //stops if the camera is not ready
        val imageCapture = imageCapture ?: return

        //creates a unique filename using the current time
        val filename = SimpleDateFormat(
            "yyyy-MM-dd-HH-mm-ss-SSS",
            Locale.US
        ).format(System.currentTimeMillis()) + ".jpg"

        //gets the app pictures directory (to store images)
        val photoDirectory = File(
            filesDir,
            "pictures"
        )

        //creates the directory if it does not exist
        if (!photoDirectory.exists() &&
            !photoDirectory.mkdirs()
        ) {
            Toast.makeText(
                this,
                "Unable to create photo folder",
                Toast.LENGTH_SHORT
            ).show()
            return
        }

        //creates a file for the captured photograph
        val photoFile = File(
            photoDirectory,
            filename
        )

        //tells CameraX where to save the photograph
        val outputOptions =
            ImageCapture.OutputFileOptions.Builder(
                photoFile
            ).build()

        //captures and saves photograph
        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(this),

            object : ImageCapture.OnImageSavedCallback {
                //runs if photo capture fails
                override fun onError(
                    exception: ImageCaptureException
                ) {
                    Log.e(
                        "SightSpeak",
                        "Photo capture failed",
                        exception
                    )

                    Toast.makeText(
                        this@CameraActivity,
                        "Unable to take photo",
                        Toast.LENGTH_SHORT
                    ).show()
                }
                //runs when the photo is saved successfully
                override fun onImageSaved(
                    output: ImageCapture.OutputFileResults
                ) {
                    //records the file location for fixing errors
                    Log.d(
                        "SightSpeak",
                        "Photo saved: ${photoFile.absolutePath}"
                    )

                    //gives the user feedback
                    Toast.makeText(
                        this@CameraActivity,
                        "Photo captured successfully",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        )
    }
}
