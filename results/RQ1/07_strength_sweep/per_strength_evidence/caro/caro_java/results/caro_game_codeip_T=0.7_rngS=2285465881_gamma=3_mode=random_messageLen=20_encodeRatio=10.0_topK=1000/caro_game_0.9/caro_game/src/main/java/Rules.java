/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
    private static final int BOARD_SIZE = 3;
    private String[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Validates if a move is allowed according to the game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, String playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        // Additional rule checks can be added here if needed
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol The symbol of the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(String playerSymbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0].equals(playerSymbol) && 
                board[i][1].equals(playerSymbol) && 
                board[i][2].equals(playerSymbol)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j].equals(playerSymbol) && 
                board[1][j].equals(playerSymbol) && 
                board[2][j].equals(playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0].equals(playerSymbol) && 
            board[1][1].equals(playerSymbol) && 
            board[2][2].equals(playerSymbol)) {
            return true;
        }
        
        if (board[0][2].equals(playerSymbol) && 
            board[1][1].equals(playerSymbol) && 
            board[2][0].equals(playerSymbol)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean updateBoard(int row, int col, String playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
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
                if (board[i][j].isEmpty()) {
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
    public String[][] getBoard() {
        return board;
    }
}