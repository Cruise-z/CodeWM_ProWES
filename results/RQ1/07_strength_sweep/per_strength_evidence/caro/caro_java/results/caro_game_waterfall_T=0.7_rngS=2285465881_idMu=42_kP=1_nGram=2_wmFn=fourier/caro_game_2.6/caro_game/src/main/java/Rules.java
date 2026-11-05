/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** 2D array representing the game board. */
    private final int[][] board;
    
    /** Current player turn (1 for player1, 2 for player2). */
    private int currentPlayer;

    /**
     * Default constructor for Rules.
     * Initializes the game board and sets the starting player.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
    }

    /**
     * Validates if a move at the given position is valid.
     * A move is valid if the position is within the board boundaries
     * and the position is currently empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == 0;
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five consecutive stones in a row,
     * column, or diagonal.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }

    /**
     * Checks for a winning condition in horizontal lines.
     *
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal() {
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col+1] &&
                    board[row][col] == board[row][col+2] &&
                    board[row][col] == board[row][col+3] &&
                    board[row][col] == board[row][col+4]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks for a winning condition in vertical lines.
     *
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical() {
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks for a winning condition in diagonal lines.
     *
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal() {
        // Check main diagonals (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col+1] &&
                    board[row][col] == board[row+2][col+2] &&
                    board[row][col] == board[row+3][col+3] &&
                    board[row][col] == board[row+4][col+4]) {
                    return true;
                }
            }
        }
        
        // Check anti-diagonals (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row+1][col-1] &&
                    board[row][col] == board[row+2][col-2] &&
                    board[row][col] == board[row+3][col-3] &&
                    board[row][col] == board[row+4][col-4]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Places a stone for the current player at the specified position.
     * Assumes the move is valid.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     */
    public void placeStone(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch player turn
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }

    /**
     * Gets the current player turn.
     *
     * @return 1 for player1, 2 for player2
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}