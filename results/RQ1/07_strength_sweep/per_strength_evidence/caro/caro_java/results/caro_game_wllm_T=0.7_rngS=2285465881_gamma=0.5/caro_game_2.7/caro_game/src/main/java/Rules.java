/**
 * Rules class implements the core game rules for the Caro game.
 * This class contains methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int BOARD_SIZE = 15;
    
    /** Board representation - 2D array to store game state */
    private char[][] board;
    
    /**
     * Constructor to initialize the game board.
     * Creates an empty board filled with spaces.
     */
    public Rules() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     * Each cell is initialized to ' ' (space character).
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is not already occupied
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move has been validated.
     *
     * @param row the row coordinate where the mark should be placed
     * @param col the column coordinate where the mark should be placed
     * @param playerMark the mark ('X' or 'O') to place on the board
     */
    public void makeMove(int row, int col, char playerMark) {
        board[row][col] = playerMark;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerMark the mark ('X' or 'O') of the player to check for win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerMark) {
        // Check all possible winning patterns
        return checkHorizontal(playerMark) || 
               checkVertical(playerMark) || 
               checkDiagonal(playerMark);
    }
    
    /**
     * Helper method to check for horizontal winning patterns.
     *
     * @param playerMark the mark to check
     * @return true if a horizontal win pattern is found, false otherwise
     */
    private boolean checkHorizontal(char playerMark) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark &&
                    board[i][j+1] == playerMark &&
                    board[i][j+2] == playerMark &&
                    board[i][j+3] == playerMark &&
                    board[i][j+4] == playerMark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning patterns.
     *
     * @param playerMark the mark to check
     * @return true if a vertical win pattern is found, false otherwise
     */
    private boolean checkVertical(char playerMark) {
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j] == playerMark &&
                    board[i+2][j] == playerMark &&
                    board[i+3][j] == playerMark &&
                    board[i+4][j] == playerMark) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning patterns.
     *
     * @param playerMark the mark to check
     * @return true if a diagonal win pattern is found, false otherwise
     */
    private boolean checkDiagonal(char playerMark) {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j+1] == playerMark &&
                    board[i+2][j+2] == playerMark &&
                    board[i+3][j+3] == playerMark &&
                    board[i+4][j+4] == playerMark) {
                    return true;
                }
            }
        }
        
        // Check diagonals from top-right to bottom-left
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j-1] == playerMark &&
                    board[i+2][j-2] == playerMark &&
                    board[i+3][j-3] == playerMark &&
                    board[i+4][j-4] == playerMark) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     * This indicates a tie if no player has won.
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Gets the current state of the game board.
     * Used for display purposes or analysis.
     *
     * @return a 2D char array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}