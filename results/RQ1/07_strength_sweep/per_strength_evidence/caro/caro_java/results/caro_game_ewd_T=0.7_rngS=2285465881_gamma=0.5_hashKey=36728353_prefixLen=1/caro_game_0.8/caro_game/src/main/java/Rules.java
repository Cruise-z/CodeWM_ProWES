/**
 * Rules class defines the core rules of the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The size of the game board (15x15). */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty strings
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param playerSymbol The symbol representing the player making the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, String playerSymbol) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        // Additional rule checks can be added here
        // For example, checking for adjacent stones or other constraints
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player who made the last move.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, String playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for five consecutive stones
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal /
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerSymbol The symbol representing the player.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, String playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move itself
        
        // Check in positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }
    
    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerSymbol The symbol representing the player.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @return The number of consecutive stones in the specified direction.
     */
    private int countInDirection(int row, int col, String playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < BOARD_SIZE && 
               currentCol >= 0 && currentCol < BOARD_SIZE) {
            
            if (board[currentRow][currentCol].equals(playerSymbol)) {
                count++;
                currentRow += deltaRow;
                currentCol += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * 
     * @param row The row index where the stone is placed.
     * @param col The column index where the stone is placed.
     * @param playerSymbol The symbol representing the player placing the stone.
     */
    public void placeStone(int row, int col, String playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A copy of the board state.
     */
    public String[][] getBoardState() {
        String[][] copy = new String[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                copy[i][j] = board[i][j];
            }
        }
        return copy;
    }
}