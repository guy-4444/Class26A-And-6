package com.guy.class26a_and_6

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.guy.class26a_and_6.databinding.ActivityGameBinding
import com.guy.class26a_and_6.databinding.ActivitySensorBinding
import java.util.Locale

class SensorActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySensorBinding
    private lateinit var accSensorApi: AccSensorApi

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivitySensorBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        accSensorApi = AccSensorApi(this, object : AccSensorCallBack {
            override fun data(x: Float, y: Float, z: Float) {
                values(x, y, z)
            }
        })

    }


    private fun values(x: Float, y: Float, z: Float) {
        binding.lblTitle.text = String.format(Locale.US, "%.2f\n%.2f\n%.2f", x, y, z)
    }

    override fun onPause() {
        super.onPause()
        accSensorApi.stop()
    }

    override fun onResume() {
        super.onResume()
        accSensorApi.start()

    }
}