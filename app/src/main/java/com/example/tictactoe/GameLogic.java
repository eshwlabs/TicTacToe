package com.example.tictactoe;

/**
 * GameLogic holds the core data structure (the 3x3 board) and the
 * game rules: move validation, win detection, draw detection, and
 * a simple computer opponent.
 *
 * This class is deliberately kept free of any Android UI code so that
 * it directly mirrors the JSP "data structure" and "logic structure"
 * diagrams produced during design - the board is the data structure,
 * and checkWinner()/computeAiMove() are the logic structure.
 *
 * Board indices are laid out as:
 *   0 | 1 | 2
 *   3 | 4 | 5
 *   6 | 7 | 8
 */
public class GameLogic {

    public static final char EMPTY = ' ';
    public static final char PLAYER = 'X';
    public static final char AI = 'O';

    // The single data structure for the whole game: a 9-cell board.
    private final char[] board = new char[9];

    // All eight possible winning lines (rows, columns, diagonals).
    private static final int[][] WIN_LINES = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // rows
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // columns
            {0, 4, 8}, {2, 4, 6}             // diagonals
    };

    public GameLogic() {
        reset();
    }

    /** Clears the board back to all-empty (start of a new game). */
    public void reset() {
        for (int i = 0; i < board.length; i++) {
            board[i] = EMPTY;
        }
    }

    public char getCell(int index) {
        return board[index];
    }

    /** A move is legal only if the index is on the board and the cell is empty. */
    public boolean isValidMove(int index) {
        return index >= 0 && index < board.length && board[index] == EMPTY;
    }

    /** Places a mark for the given player at the given index, if legal. */
    public boolean placeMark(int index, char mark) {
        if (!isValidMove(index)) {
            return false;
        }
        board[index] = mark;
        return true;
    }

    /** Returns true if the board has no empty cells left. */
    public boolean isFull() {
        for (char c : board) {
            if (c == EMPTY) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks all eight winning lines for three matching, non-empty marks.
     * Returns the winning mark ('X' or 'O') or EMPTY if there is no winner yet.
     */
    public char checkWinner() {
        for (int[] line : WIN_LINES) {
            char a = board[line[0]];
            char b = board[line[1]];
            char c = board[line[2]];
            if (a != EMPTY && a == b && b == c) {
                return a;
            }
        }
        return EMPTY;
    }

    /** The game is over if there is a winner or the board is full (draw). */
    public boolean isGameOver() {
        return checkWinner() != EMPTY || isFull();
    }

    /**
     * Computes the computer's next move using a simple, deterministic strategy:
     *   1. If the computer can win this turn, take that move.
     *   2. Otherwise, if the player would win next turn, block that move.
     *   3. Otherwise, take the centre if free.
     *   4. Otherwise, take the first free corner.
     *   5. Otherwise, take the first free cell.
     * Returns -1 if no move is possible (board full).
     */
    public int computeAiMove() {
        Integer winMove = findLineCompletionMove(AI);
        if (winMove != null) {
            return winMove;
        }

        Integer blockMove = findLineCompletionMove(PLAYER);
        if (blockMove != null) {
            return blockMove;
        }

        if (board[4] == EMPTY) {
            return 4;
        }

        int[] corners = {0, 2, 6, 8};
        for (int corner : corners) {
            if (board[corner] == EMPTY) {
                return corner;
            }
        }

        for (int i = 0; i < board.length; i++) {
            if (board[i] == EMPTY) {
                return i;
            }
        }

        return -1;
    }

    /**
     * Helper: looks through every winning line for one that already has
     * two cells filled with 'mark' and one empty cell - that empty cell
     * would complete (or block) a line for that mark.
     */
    private Integer findLineCompletionMove(char mark) {
        for (int[] line : WIN_LINES) {
            int countMark = 0;
            int emptyIndex = -1;
            for (int index : line) {
                if (board[index] == mark) {
                    countMark++;
                } else if (board[index] == EMPTY) {
                    emptyIndex = index;
                }
            }
            if (countMark == 2 && emptyIndex != -1) {
                return emptyIndex;
            }
        }
        return null;
    }
}
