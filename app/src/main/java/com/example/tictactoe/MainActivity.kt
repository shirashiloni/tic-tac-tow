package com.example.tictactoe

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var activePlayer = "X"
    private var gameBoard = mutableListOf("", "", "", "", "", "", "", "", "")
    private var isGameActive = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val statusText = findViewById<TextView>(R.id.statusTextView)
        val restartBtn = findViewById<Button>(R.id.restartButton)

        for (i in 0..8) {
            val buttonId = resources.getIdentifier("btn$i", "id", packageName)
            val btn = findViewById<Button>(buttonId)

            btn.setOnClickListener {
                if (gameBoard[i] == "" && isGameActive) {
                    gameBoard[i] = activePlayer
                    btn.text = activePlayer

                    if (checkWinner()) {
                        statusText.text = "Player $activePlayer Wins!"
                        isGameActive = false
                        restartBtn.visibility = android.view.View.VISIBLE
                    } else if (!gameBoard.contains("")) {
                        statusText.text = "Draw!"
                        restartBtn.visibility = android.view.View.VISIBLE
                    } else {
                        activePlayer = if (activePlayer == "X") "O" else "X"
                        statusText.text = if (activePlayer == "X") getString(R.string.x_turn) else getString(R.string.o_turn)
                    }
                }
            }
        }

        restartBtn.setOnClickListener {
            resetGame(statusText, restartBtn)
        }
    }

    private fun checkWinner(): Boolean {
        val winPositions = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8),
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8),
            listOf(0, 4, 8), listOf(2, 4, 6)
        )
        for (pos in winPositions) {
            if (gameBoard[pos[0]] != "" && gameBoard[pos[0]] == gameBoard[pos[1]] && gameBoard[pos[1]] == gameBoard[pos[2]]) {
                return true
            }
        }
        return false
    }

    private fun resetGame(statusText: TextView, restartBtn: Button) {
        activePlayer = "X"
        gameBoard = mutableListOf("", "", "", "", "", "", "", "", "")
        isGameActive = true
        statusText.text = getString(R.string.x_turn)
        restartBtn.visibility = android.view.View.GONE
        for (i in 0..8) {
            val id = resources.getIdentifier("btn$i", "id", packageName)
            findViewById<Button>(id).text = ""
        }
    }
}