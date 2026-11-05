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
        
        // Additional rule checks can be added here if needed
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
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal /
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param playerSymbol The symbol representing the player
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in the positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        // A win occurs when there are 5 or more consecutive symbols
        return count >= 5;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     * 
     * @param row Starting row coordinate
     * @param col Starting column coordinate
     * @param playerSymbol The symbol representing the player
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @return Number of consecutive symbols in the given direction
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == playerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row coordinate where the symbol should be placed
     * @param col The column coordinate where the symbol should be placed
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the symbol was successfully placed, false otherwise
     */
    public boolean placeSymbol(int row, int col, char playerSymbol) {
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
     * @return A 2D character array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}