/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified coordinates.
     * A move is valid if the position is within the board boundaries
     * and the position is not already occupied.
     *
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return true if the move is valid, false otherwise.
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
     * Checks if the current player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there is a winner, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        // This is a simplified version - in a full implementation,
        // this would check all directions from each placed piece
        
        // For demonstration purposes, we'll check a simple pattern
        // Check horizontal win
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != ' ' && 
                    board[row][col] == board[row][col+1] &&
                    board[row][col] == board[row][col+2] &&
                    board[row][col] == board[row][col+3] &&
                    board[row][col] == board[row][col+4]) {
                    return true;
                }
            }
        }
        
        // Check vertical win
        for (int col = 0; col < BOARD_SIZE; col++) {
            for (int row = 0; row <= BOARD_SIZE - 5; row++) {
                if (board[row][col] != ' ' && 
                    board[row][col] == board[row+1][col] &&
                    board[row][col] == board[row+2][col] &&
                    board[row][col] == board[row+3][col] &&
                    board[row][col] == board[row+4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal win (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (board[row][col] != ' ' && 
                    board[row][col] == board[row+1][col+1] &&
                    board[row][col] == board[row+2][col+2] &&
                    board[row][col] == board[row+3][col+3] &&
                    board[row][col] == board[row+4][col+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal win (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (board[row][col] != ' ' && 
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
     * Places a player's mark on the board at the specified coordinates.
     * This method assumes the move is valid and does not perform validation.
     *
     * @param row The row coordinate where the mark is placed.
     * @param col The column coordinate where the mark is placed.
     * @param player The player identifier (1 or 2).
     */
    public void placeMark(int row, int col, int player) {
        if (player == 1) {
            board[row][col] = 'X';
        } else if (player == 2) {
            board[row][col] = 'O';
        }
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return A 2D character array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
}