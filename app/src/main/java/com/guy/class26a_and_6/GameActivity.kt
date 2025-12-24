package com.guy.class26a_and_6

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.guy.class26a_and_6.databinding.ActivityGameBinding

class GameActivity : AppCompatActivity() {

    companion object {
        val GAME_TYPE_KEY = "GAME_TYPE_KEY"
        val GAME_TYPE_SENSORS = 0
        val GAME_TYPE_BUTTONS = 1
    }

    private lateinit var binding: ActivityGameBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityGameBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        var bundle = intent.getBundleExtra("BUNDLE")

        val gameType = bundle?.getInt(GAME_TYPE_KEY)
        binding.lblTitle.text = if (gameType == GAME_TYPE_SENSORS) "Sensors Mode" else "Buttons Mode"


        binding.btnClose.setOnClickListener { closeScreen() }
    }

    private fun closeScreen() {
        finish()
    }
}