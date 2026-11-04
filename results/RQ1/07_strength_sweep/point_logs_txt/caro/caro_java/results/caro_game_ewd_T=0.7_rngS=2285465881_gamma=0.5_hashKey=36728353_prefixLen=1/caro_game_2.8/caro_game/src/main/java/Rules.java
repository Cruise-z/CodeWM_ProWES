/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;

    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move is valid according to Caro game rules.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * Checks if a player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @param player The player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(Player player) {
        // For simplicity, we'll check all possible winning patterns
        // In a real implementation, this would be more optimized
        
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 0, 1, player)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, 0, player)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkLine(row, col, 1, 1, player)) {
                    return true;
                }
            }
        }
        
        // Check anti-diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkLine(row, col, 1, -1, player)) {
                    return true;
                }
            }
        }
        
        return false;
    }

    /**
     * Helper method to check if a sequence of 5 stones exists in a given direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @param player The player whose stones we're checking for
     * @return true if a sequence of 5 consecutive stones is found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, Player player) {
        char playerSymbol = getPlayerSymbol(player);
        
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current cell matches the player's symbol
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Gets the symbol representing the player on the board.
     *
     * @param player The player
     * @return The character representing the player ('X' for player1, 'O' for player2)
     */
    private char getPlayerSymbol(Player player) {
        // Assuming player1 uses 'X' and player2 uses 'O'
        // In a real implementation, this might be passed as a parameter or stored in the player object
        return player.getName().equals("Player 1") ? 'X' : 'O';
    }
}