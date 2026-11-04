/**
 * Rules class defines the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current board size. */
    private final int boardSize;

    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }

    /**
     * Constructor initializes the game rules with a specified board size.
     * 
     * @param boardSize The size of the square game board.
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new char[boardSize][boardSize];
        
        // Initialize the board with empty spaces
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates whether a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if a player has won the game by forming a line of five consecutive symbols.
     * 
     * @param playerSymbol The symbol representing the player to check for victory.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkLine(row, col, 0, 1, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check vertical lines
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 0; col < boardSize; col++) {
                if (checkLine(row, col, 1, 0, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (checkLine(row, col, 1, 1, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 4; col < boardSize; col++) {
                if (checkLine(row, col, 1, -1, playerSymbol)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper method to check if there are five consecutive symbols in a given direction.
     * 
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param playerSymbol The symbol to check for.
     * @return True if five consecutive symbols are found, false otherwise.
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        return true;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move is valid and does not perform validation.
     * 
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     * @param playerSymbol The symbol to place on the board.
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }

    /**
     * Gets the current state of the game board.
     * 
     * @return A 2D array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
}