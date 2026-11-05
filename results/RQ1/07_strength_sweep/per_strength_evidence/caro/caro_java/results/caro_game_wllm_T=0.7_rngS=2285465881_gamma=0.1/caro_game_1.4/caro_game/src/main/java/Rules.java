/**
 * Rules class encapsulates the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current size of the game board. */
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
        
        // Initialize the board with empty cells
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates whether a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     * 
     * @param row The row coordinate of the move.
     * @param col The column coordinate of the move.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Records a move on the game board.
     * This method assumes the move has already been validated.
     * 
     * @param row The row coordinate where the move is made.
     * @param col The column coordinate where the move is made.
     * @param symbol The symbol to place on the board.
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row,
     * either horizontally, vertically, or diagonally.
     * 
     * @param playerSymbol The symbol of the player to check for a win.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkConsecutiveSymbols(i, j, 0, 1, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check vertical lines
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (checkConsecutiveSymbols(i, j, 1, 0, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (checkConsecutiveSymbols(i, j, 1, 1, playerSymbol)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 4; j < boardSize; j++) {
                if (checkConsecutiveSymbols(i, j, 1, -1, playerSymbol)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper method to check for consecutive symbols in a given direction.
     * 
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step.
     * @param deltaCol The column increment for each step.
     * @param symbol The symbol to look for.
     * @return True if five consecutive symbols are found, false otherwise.
     */
    private boolean checkConsecutiveSymbols(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if the current position is within bounds
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if the symbol matches
            if (board[row][col] != symbol) {
                return false;
            }
        }
        return true;
    }
}