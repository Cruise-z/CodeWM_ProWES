/**
 * Rules class encapsulates the game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** 
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Each cell is initialized with a space character to represent an empty position.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell at that position is empty.
     *
     * @param row the row index of the position to validate
     * @param col the column index of the position to validate
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game based on the current board state.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player1 the first player
     * @param player2 the second player
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition(Player player1, Player player2) {
        // Check all possible winning patterns on the board
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                char currentCell = board[i][j];
                
                // Skip empty cells
                if (currentCell == ' ') {
                    continue;
                }
                
                // Check horizontal, vertical, and diagonal lines
                if (checkLine(i, j, 0, 1, currentCell) ||   // Horizontal
                    checkLine(i, j, 1, 0, currentCell) ||   // Vertical
                    checkLine(i, j, 1, 1, currentCell) ||   // Diagonal \
                    checkLine(i, j, 1, -1, currentCell)) {  // Diagonal /
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if a sequence of five identical stones exists starting
     * from a given position in a specific direction.
     *
     * @param row the starting row index
     * @param col the starting column index
     * @param deltaRow the row increment for each step in the line
     * @param deltaCol the column increment for each step in the line
     * @param playerSymbol the symbol representing the player (e.g., 'X' or 'O')
     * @return true if five consecutive matching symbols are found, false otherwise
     */
    private boolean checkLine(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int currentRow = row;
        int currentCol = col;
        
        // Count consecutive matching symbols in the given direction
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE &&
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        // Return true if we found exactly 5 consecutive matching symbols
        return count >= 5;
    }
    
    /**
     * Updates the game board with a player's move.
     * This method assumes the move has already been validated.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
}