package com.example.mobileapllication1_xo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var gameBoard: Array<Array<Button>>
    private lateinit var playerTurnIndicator: TextView
    private lateinit var gameResultMessage: TextView
    private lateinit var resetGameButton: Button

    private var currentPlayerSymbol = "X"
    private var totalMovesPlayed = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        playerTurnIndicator = findViewById<TextView>(R.id.playerTurn)
        playerTurnIndicator.text = "התור של $currentPlayerSymbol"

        gameResultMessage = findViewById<TextView>(R.id.winnerMsg)
        resetGameButton = findViewById<Button>(R.id.resetGame)

        resetGameButton.isEnabled = false
        resetGameButton.setOnClickListener { resetBoard() }

        gameBoard = Array(3) { row ->
            Array(3) { col ->
                val buttonId = resources.getIdentifier("button_$row$col", "id", packageName)
                findViewById<Button>(buttonId).apply {
                    setOnClickListener { onCellClicked(this, row, col) }
                }
            }
        }
    }

    private fun onCellClicked(button: Button, row: Int, col: Int) {
        if (button.text.isNotEmpty()) return

        button.text = currentPlayerSymbol
        totalMovesPlayed++

        if (checkWinner()) {
            gameResultMessage.text = "$currentPlayerSymbol ניצח!!! "
            resetGameButton.isEnabled = true
        } else if (totalMovesPlayed == 9) {
            gameResultMessage.text = "יש תיקו!"
            resetGameButton.isEnabled = true
        } else {
            currentPlayerSymbol = if (currentPlayerSymbol == "X") "O" else "X"
            playerTurnIndicator.text = "התור של $currentPlayerSymbol"
        }
    }


    private fun checkWinner(): Boolean {
        // Check rows
        for (i in 0..2) {
            if (gameBoard[i][0].text == currentPlayerSymbol &&
                gameBoard[i][1].text == currentPlayerSymbol &&
                gameBoard[i][2].text == currentPlayerSymbol
            ) return true
        }

        // Check columns
        for (i in 0..2) {
            if (gameBoard[0][i].text == currentPlayerSymbol &&
                gameBoard[1][i].text == currentPlayerSymbol &&
                gameBoard[2][i].text == currentPlayerSymbol
            ) return true
        }

        // Check diagonal (top-left to bottom-right)
        if (gameBoard[0][0].text == currentPlayerSymbol &&
            gameBoard[1][1].text == currentPlayerSymbol &&
            gameBoard[2][2].text == currentPlayerSymbol
        ) return true

        // Check diagonal (top-right to bottom-left)
        if (gameBoard[0][2].text == currentPlayerSymbol &&
            gameBoard[1][1].text == currentPlayerSymbol &&
            gameBoard[2][0].text == currentPlayerSymbol
        ) return true

        return false
    }

    private fun resetBoard() {
        for (i in 0..2) {
            for (j in 0..2) {
                gameBoard[i][j].text = ""
            }
        }

        currentPlayerSymbol = "X"
        playerTurnIndicator.text = "התור של $currentPlayerSymbol"
        gameResultMessage.text = ""
        resetGameButton.isEnabled = false
        totalMovesPlayed = 0
    }
}