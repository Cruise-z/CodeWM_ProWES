/**
 * Rules class implements the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private char[][] board;
    
    /**
     * Initializes the game board with empty spaces.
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
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Additional rule checks can be added here
        
        return true;
    }

    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }

    /**
     * Placeholder method to check win condition for a simple case.
     * 
     * @return Always returns false for now as a placeholder implementation
     */
    public boolean checkWinCondition() {
        // This method exists for compatibility with existing code,
        // but the actual win checking should be done with the more detailed version
        return false;
    }

    /**
     * Checks for a winning condition horizontally.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check left side
        int c = col - 1;
        while (c >= 0 && board[row][c] == playerSymbol) {
            count++;
            c--;
        }
        
        // Check right side
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c] == playerSymbol) {
            count++;
            c++;
        }
        
        return count >= 5;
    }

    /**
     * Checks for a winning condition vertically.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check above
        int r = row - 1;
        while (r >= 0 && board[r][col] == playerSymbol) {
            count++;
            r--;
        }
        
        // Check below
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == playerSymbol) {
            count++;
            r++;
        }
        
        return count >= 5;
    }

    /**
     * Checks for a winning condition diagonally.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count includes the current position
        
        // Check upper-left direction
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r--;
            c--;
        }
        
        // Check lower-right direction
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r++;
            c++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Reset count for new direction
        
        // Check upper-right direction
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == playerSymbol) {
            count++;
            r--;
            c++;
        }
        
        // Check lower-left direction
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol) {
            count++;
            r++;
            c--;
        }
        
        return count >= 5;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row coordinate where the symbol will be placed
     * @param col The column coordinate where the symbol will be placed
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }

    /**
     * Checks if the board is full (no more moves possible).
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
}