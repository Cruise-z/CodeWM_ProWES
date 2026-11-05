/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Initializes a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the specified player.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @param player The player making the move ('X' or 'O')
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, char player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param player The player to check for winning condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char player) {
        // Check horizontal, vertical, and diagonal lines for five consecutive pieces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == player) {
                    // Check horizontal
                    if (j <= BOARD_SIZE - 5) {
                        boolean win = true;
                        for (int k = 1; k < 5; k++) {
                            if (board[i][j + k] != player) {
                                win = false;
                                break;
                            }
                        }
                        if (win) return true;
                    }
                    
                    // Check vertical
                    if (i <= BOARD_SIZE - 5) {
                        boolean win = true;
                        for (int k = 1; k < 5; k++) {
                            if (board[i + k][j] != player) {
                                win = false;
                                break;
                            }
                        }
                        if (win) return true;
                    }
                    
                    // Check diagonal (top-left to bottom-right)
                    if (i <= BOARD_SIZE - 5 && j <= BOARD_SIZE - 5) {
                        boolean win = true;
                        for (int k = 1; k < 5; k++) {
                            if (board[i + k][j + k] != player) {
                                win = false;
                                break;
                            }
                        }
                        if (win) return true;
                    }
                    
                    // Check diagonal (top-right to bottom-left)
                    if (i <= BOARD_SIZE - 5 && j >= 4) {
                        boolean win = true;
                        for (int k = 1; k < 5; k++) {
                            if (board[i + k][j - k] != player) {
                                win = false;
                                break;
                            }
                        }
                        if (win) return true;
                    }
                }
            }
        }
        return false;
    }
}