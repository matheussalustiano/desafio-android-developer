package com.example.smarttest.presentation

import android.bluetooth.BluetoothAdapter
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.example.smarttest.R
import com.example.smarttest.ui.theme.SmartTestTheme

class BluetoothControlActivity : ComponentActivity() {
    private lateinit var enableButton: Button
    private lateinit var disableButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SmartTestTheme {
                Text(
                    text = "Bluetooth Control Screen",
                    modifier = Modifier.Companion.fillMaxSize()
                )
            }
        }

        enableButton = findViewById(R.id.enableButton)
        disableButton = findViewById(R.id.disableButton)

        val bluetoothAdapter: BluetoothAdapter? = BluetoothAdapter.getDefaultAdapter()

        enableButton.setOnClickListener {
            if (bluetoothAdapter?.isEnabled == false) {
                bluetoothAdapter.enable()
                Toast.makeText(this, "Bluetooth Enabled", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Bluetooth is already enabled", Toast.LENGTH_SHORT).show()
            }
        }

        disableButton.setOnClickListener {
            if (bluetoothAdapter?.isEnabled == true) {
                bluetoothAdapter.disable()
                Toast.makeText(this, "Bluetooth Disabled", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Bluetooth is already disabled", Toast.LENGTH_SHORT).show()
            }
        }
    }
}