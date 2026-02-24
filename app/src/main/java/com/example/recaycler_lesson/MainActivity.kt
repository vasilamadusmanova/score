package com.example.tapgame

import android.R
import android.content.SharedPreferences
import android.media.MediaPlayer
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var scoreText: TextView? = null
    var timerText: TextView? = null
    var highScoreText: TextView? = null
    var tapButton: Button? = null
    var restartButton: Button? = null
    var score = 0
    var highScore = 0
    var gameOver = false
    var tapSound: MediaPlayer? = null
    var prefs: SharedPreferences? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        scoreText = findViewById<TextView>(R.id.scoreText)
        timerText = findViewById<TextView>(R.id.timerText)
        highScoreText = findViewById<TextView>(R.id.highScoreText)
        tapButton = findViewById<Button>(R.id.tapButton)
        restartButton = findViewById<Button>(R.id.restartButton)
        prefs = getSharedPreferences("GAME", MODE_PRIVATE)
        highScore = prefs.getInt("HIGH_SCORE", 0)
        highScoreText.setText("High Score: $highScore")
        tapSound = MediaPlayer.create(this, R.raw.tap)
        startGame()
        tapButton.setOnClickListener(View.OnClickListener { v: View? ->
            if (!gameOver) {
                score++
                scoreText.setText("Score: $score")
                tapSound!!.start()
            }
        })
        restartButton.setOnClickListener(View.OnClickListener { v: View? -> startGame() })
    }

    fun startGame() {
        score = 0
        gameOver = false
        tapButton!!.isEnabled = true
        restartButton!!.visibility = View.GONE
        scoreText!!.text = "Score: 0"
        startTimer(30000)
    }
}