/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
    /** Game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates whether a move at the specified position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerSymbol The symbol of the player to check for a win.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check all possible winning patterns
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == playerSymbol) {
                    // Check horizontal win
                    if (checkDirection(row, col, 0, 1, playerSymbol)) {
                        return true;
                    }
                    // Check vertical win
                    if (checkDirection(row, col, 1, 0, playerSymbol)) {
                        return true;
                    }
                    // Check diagonal win (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, playerSymbol)) {
                        return true;
                    }
                    // Check diagonal win (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, playerSymbol)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check for a winning pattern in a specific direction.
     *
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param playerSymbol The symbol of the player to check for.
     * @return True if a winning pattern is found, false otherwise.
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive symbols in the specified direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && board[row][col] == playerSymbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Return true if we found at least 5 consecutive symbols
        return count >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the symbol should be placed.
     * @param col The column index where the symbol should be placed.
     * @param playerSymbol The symbol of the player making the move.
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
}