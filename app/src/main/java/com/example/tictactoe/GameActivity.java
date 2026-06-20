package com.example.tictactoe;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * GameActivity is the screen where the prototype level (the single game
 * of Tic-Tac-Toe) is played. It is the UI layer only: all game rules
 * live in GameLogic. This class is responsible for:
 *   - reading taps on the 3x3 button grid
 *   - calling into GameLogic to validate/apply moves
 *   - updating the on-screen board, status text, and score
 *   - triggering the computer's reply move after a short delay
 */
public class GameActivity extends AppCompatActivity {

    private final GameLogic logic = new GameLogic();
    private Button[] cellButtons;
    private TextView textStatus;
    private TextView textScore;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private int wins = 0;
    private int losses = 0;
    private int draws = 0;

    private boolean inputLocked = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        textStatus = findViewById(R.id.textStatus);
        textScore = findViewById(R.id.textScore);

        cellButtons = new Button[]{
                findViewById(R.id.cell0), findViewById(R.id.cell1), findViewById(R.id.cell2),
                findViewById(R.id.cell3), findViewById(R.id.cell4), findViewById(R.id.cell5),
                findViewById(R.id.cell6), findViewById(R.id.cell7), findViewById(R.id.cell8)
        };

        for (int i = 0; i < cellButtons.length; i++) {
            final int index = i;
            cellButtons[i].setOnClickListener(v -> onCellTapped(index));
        }

        Button btnRestart = findViewById(R.id.btnRestart);
        btnRestart.setOnClickListener(v -> startNewGame());

        Button btnBackToMenu = findViewById(R.id.btnBackToMenu);
        btnBackToMenu.setOnClickListener(v ->
                startActivity(new Intent(GameActivity.this, MenuActivity.class)));

        startNewGame();
    }

    /** Resets the data structure and the UI to begin a fresh game. */
    private void startNewGame() {
        logic.reset();
        inputLocked = false;
        for (Button b : cellButtons) {
            b.setText("");
            b.setEnabled(true);
        }
        textStatus.setText(getString(R.string.turn_player));
        updateScoreText();
    }

    /**
     * Handles a tap on a board cell. This is the start of one full
     * turn cycle: player move -> check end -> AI move -> check end.
     */
    private void onCellTapped(int index) {
        if (inputLocked) {
            return;
        }
        if (!logic.placeMark(index, GameLogic.PLAYER)) {
            return; // cell already taken - ignore tap
        }

        cellButtons[index].setText(String.valueOf(GameLogic.PLAYER));
        cellButtons[index].setEnabled(false);

        if (handleGameOverIfAny()) {
            return;
        }

        // Lock input and let the computer reply after a brief delay,
        // so the player can see their move land first.
        inputLocked = true;
        textStatus.setText(getString(R.string.turn_ai));
        handler.postDelayed(this::performAiMove, 500);
    }

    /** Performs the computer's move, then checks for game end again. */
    private void performAiMove() {
        int aiIndex = logic.computeAiMove();
        if (aiIndex != -1) {
            logic.placeMark(aiIndex, GameLogic.AI);
            cellButtons[aiIndex].setText(String.valueOf(GameLogic.AI));
            cellButtons[aiIndex].setEnabled(false);
        }

        if (!handleGameOverIfAny()) {
            inputLocked = false;
            textStatus.setText(getString(R.string.turn_player));
        }
    }

    /**
     * Checks GameLogic for a winner or a draw. If the game has ended,
     * updates the status text, the score, and disables the whole board.
     * Returns true if the game ended (so the caller can stop early).
     */
    private boolean handleGameOverIfAny() {
        char winner = logic.checkWinner();

        if (winner == GameLogic.PLAYER) {
            textStatus.setText(getString(R.string.win_player));
            wins++;
            lockBoard();
            updateScoreText();
            return true;
        }

        if (winner == GameLogic.AI) {
            textStatus.setText(getString(R.string.win_ai));
            losses++;
            lockBoard();
            updateScoreText();
            return true;
        }

        if (logic.isFull()) {
            textStatus.setText(getString(R.string.draw_game));
            draws++;
            lockBoard();
            updateScoreText();
            return true;
        }

        return false;
    }

    /** Disables every cell once the game has finished. */
    private void lockBoard() {
        inputLocked = true;
        for (Button b : cellButtons) {
            b.setEnabled(false);
        }
    }

    private void updateScoreText() {
        textScore.setText(getString(R.string.score_format, wins, losses, draws));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacksAndMessages(null);
    }
}
