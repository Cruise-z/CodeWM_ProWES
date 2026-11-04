/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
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
     * and the position is currently empty.
     * 
     * @param row the row index of the position
     * @param col the column index of the position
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
     * Checks if the specified player has won the game.
     * A player wins by getting five of their pieces in a row horizontally,
     * vertically, or diagonally.
     * 
     * @param player the player to check for win condition
     * @param row the row of the last placed piece
     * @param col the column of the last placed piece
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(Player player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        
        // Check horizontal
        if (checkDirection(playerSymbol, row, col, 0, 1)) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(playerSymbol, row, col, 1, 0)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(playerSymbol, row, col, 1, 1)) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(playerSymbol, row, col, 1, -1)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places a player's piece on the board at the specified position.
     * 
     * @param player the player placing the piece
     * @param row the row index of the position
     * @param col the column index of the position
     */
    public void placePiece(Player player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        board[row][col] = playerSymbol;
    }
    
    /**
     * Helper method to get the symbol representing a player on the board.
     * 
     * @param player the player to get the symbol for
     * @return the character symbol for the player
     */
    private char getPlayerSymbol(Player player) {
        // For simplicity, we'll use 'X' for player1 and 'O' for player2
        // In a more complex implementation, this could be more sophisticated
        return player.getName().equals("Player 1") ? 'X' : 'O';
    }
    
    /**
     * Helper method to check if there are five consecutive pieces of the same type
     * in a given direction from a starting position.
     * 
     * @param playerSymbol the symbol representing the player
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @return true if five consecutive pieces are found, false otherwise
     */
    private boolean checkDirection(char playerSymbol, int startRow, int startCol, 
                                   int deltaRow, int deltaCol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count in the positive direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == playerSymbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Reset to starting position and count in the negative direction
        row = startRow - deltaRow;
        col = startCol - deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == playerSymbol) {
            count++;
            row -= deltaRow;
            col -= deltaCol;
        }
        
        // If we found at least 5 pieces in a row, the player has won
        return count >= 5;
    }
}