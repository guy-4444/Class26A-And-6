package com.guy.class26a_and_6

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.guy.class26a_and_6.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnSensor.setOnClickListener {
            startGame(GameActivity.GAME_TYPE_SENSORS)
        }

        binding.btnButtons.setOnClickListener {
            startGame(GameActivity.GAME_TYPE_BUTTONS)
        }

        binding.btnSensorScreen.setOnClickListener {
            openSensorScreen()
        }

    }

    private fun openSensorScreen() {
        val intent = Intent(this, SensorActivity::class.java)
        startActivity(intent)
    }

    private fun startGame(gameType: Int) {
        val intent = Intent(this, GameActivity::class.java)
        var bundle = Bundle()
        bundle.putInt(GameActivity.GAME_TYPE_KEY, gameType)
        bundle.putInt(GameActivity.GAME_TYPE_KEY, gameType)
        bundle.putInt(GameActivity.GAME_TYPE_KEY, gameType)
        bundle.putInt(GameActivity.GAME_TYPE_KEY, gameType)
        intent.putExtra("BUNDLE", bundle)
        startActivity(intent)
    }
}









