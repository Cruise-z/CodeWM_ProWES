/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representing the game state. */
    private final char[][] board;
    
    /** Current board size. */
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
     * @param boardSize The size of the square board.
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
     * Validates if a move is valid according to Caro game rules.
     *
     * @param row The row index where the move is to be made.
     * @param col The column index where the move is to be made.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }

    /**
     * Checks if a player has won the game based on the current board state.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for five in a row
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }

    /**
     * Records a move on the board.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void recordMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }

    /**
     * Checks for five consecutive symbols horizontally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if five in a row horizontally, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check left side
        for (int i = col - 1; i >= 0 && board[row][i] == playerSymbol; i--) {
            count++;
        }
        
        // Check right side
        for (int i = col + 1; i < boardSize && board[row][i] == playerSymbol; i++) {
            count++;
        }
        
        return count >= 5;
    }

    /**
     * Checks for five consecutive symbols vertically.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if five in a row vertically, false otherwise.
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count includes the current position
        
        // Check upward
        for (int i = row - 1; i >= 0 && board[i][col] == playerSymbol; i--) {
            count++;
        }
        
        // Check downward
        for (int i = row + 1; i < boardSize && board[i][col] == playerSymbol; i++) {
            count++;
        }
        
        return count >= 5;
    }

    /**
     * Checks for five consecutive symbols diagonally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if five in a row diagonally, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count = 1; // Count includes the current position
        
        // Check top-left
        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0 && board[i][j] == playerSymbol; i--, j--) {
            count++;
        }
        
        // Check bottom-right
        for (int i = row + 1, j = col + 1; i < boardSize && j < boardSize && board[i][j] == playerSymbol; i++, j++) {
            count++;
        }
        
        if (count >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        count = 1; // Reset count for new direction
        
        // Check top-right
        for (int i = row - 1, j = col + 1; i >= 0 && j < boardSize && board[i][j] == playerSymbol; i--, j++) {
            count++;
        }
        
        // Check bottom-left
        for (int i = row + 1, j = col - 1; i < boardSize && j >= 0 && board[i][j] == playerSymbol; i++, j--) {
            count++;
        }
        
        return count >= 5;
    }
}