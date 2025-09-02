package com.example.smarttest.presentation

import android.bluetooth.BluetoothAdapter
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import com.example.smarttest.R

class BluetoothControlActivity : ComponentActivity() {
    private lateinit var enableButton: Button
    private lateinit var disableButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bluetooth_control)

        enableButton = findViewById(R.id.enableButton)
        disableButton = findViewById(R.id.disableButton)

        enableButton.setOnClickListener {

        }

        disableButton.setOnClickListener {

        }
    }
}