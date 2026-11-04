/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /** 
     * Default constructor initializes an empty game board.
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
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     *
     * @param player the player to check for win condition
     * @param row the row coordinate of the last move
     * @param col the column coordinate of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(Player player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        
        // Check horizontal line
        if (checkDirection(playerSymbol, row, col, 0, 1)) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(playerSymbol, row, col, 1, 0)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(playerSymbol, row, col, 1, 1)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        return checkDirection(playerSymbol, row, col, 1, -1);
    }
    
    /**
     * Updates the game board with a player's move.
     * This method should be called after validating the move.
     *
     * @param player the player making the move
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     */
    public void makeMove(Player player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        board[row][col] = playerSymbol;
    }
    
    /**
     * Helper method to get the symbol representing a player on the board.
     *
     * @param player the player whose symbol is needed
     * @return the character representing the player ('X' or 'O')
     */
    private char getPlayerSymbol(Player player) {
        // Simple assignment: Player 1 uses 'X', Player 2 uses 'O'
        // In a more complex implementation, this could be more sophisticated
        return player.getName().equals("Player 1") ? 'X' : 'O';
    }
    
    /**
     * Helper method to check if there are five consecutive symbols in a given direction.
     *
     * @param symbol the symbol to look for
     * @param startRow the starting row position
     * @param startCol the starting column position
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @return true if five consecutive symbols are found, false otherwise
     */
    private boolean checkDirection(char symbol, int startRow, int startCol, int deltaRow, int deltaCol) {
        int count = 0;
        
        // Count in the positive direction
        int row = startRow;
        int col = startCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && board[row][col] == symbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Count in the negative direction
        row = startRow - deltaRow;
        col = startCol - deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && board[row][col] == symbol) {
            count++;
            row -= deltaRow;
            col -= deltaCol;
        }
        
        // If we found at least 5 consecutive symbols, we have a win
        return count >= 5;
    }
}