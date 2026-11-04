/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
    private char[][] board;
    
    /** The size of the game board (default 3x3) */
    private static final int BOARD_SIZE = 3;
    
    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within bounds
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param playerSymbol The symbol of the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == playerSymbol && 
                board[i][1] == playerSymbol && 
                board[i][2] == playerSymbol) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] == playerSymbol && 
                board[1][j] == playerSymbol && 
                board[2][j] == playerSymbol) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][2] == playerSymbol) {
            return true;
        }
        
        if (board[0][2] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][0] == playerSymbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol will be placed
     * @param col The column index where the symbol will be placed
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move was successful, false otherwise
     */
    public boolean placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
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
     * 
     * @return A 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}