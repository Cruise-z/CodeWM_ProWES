/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current size of the game board. */
    private final int boardSize;

    /**
     * Constructor initializes the rules engine with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }

    /**
     * Constructor initializes the rules engine with a specified board size.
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
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param symbol The symbol to be placed on the board.
     * @return True if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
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
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, symbol) ||
               checkVertical(row, col, symbol) ||
               checkDiagonal(row, col, symbol);
    }

    /**
     * Helper method to check for a winning line horizontally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there is a horizontal win, false otherwise.
     */
    private boolean checkHorizontal(int row, int col, char symbol) {
        int count = 1; // Count includes the last move
        
        // Check left side
        for (int c = col - 1; c >= 0 && board[row][c] == symbol; c--) {
            count++;
        }
        
        // Check right side
        for (int c = col + 1; c < boardSize && board[row][c] == symbol; c++) {
            count++;
        }
        
        return count >= 5;
    }

    /**
     * Helper method to check for a winning line vertically.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there is a vertical win, false otherwise.
     */
    private boolean checkVertical(int row, int col, char symbol) {
        int count = 1; // Count includes the last move
        
        // Check upward
        for (int r = row - 1; r >= 0 && board[r][col] == symbol; r--) {
            count++;
        }
        
        // Check downward
        for (int r = row + 1; r < boardSize && board[r][col] == symbol; r++) {
            count++;
        }
        
        return count >= 5;
    }

    /**
     * Helper method to check for a winning line diagonally.
     * 
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the player who made the last move.
     * @return True if there is a diagonal win, false otherwise.
     */
    private boolean checkDiagonal(int row, int col, char symbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count includes the last move
        
        // Check top-left direction
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0 && board[r][c] == symbol; r--, c--) {
            count1++;
        }
        
        // Check bottom-right direction
        for (int r = row + 1, c = col + 1; r < boardSize && c < boardSize && board[r][c] == symbol; r++, c++) {
            count1++;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count includes the last move
        
        // Check top-right direction
        for (int r = row - 1, c = col + 1; r >= 0 && c < boardSize && board[r][c] == symbol; r--, c++) {
            count2++;
        }
        
        // Check bottom-left direction
        for (int r = row + 1, c = col - 1; r < boardSize && c >= 0 && board[r][c] == symbol; r++, c--) {
            count2++;
        }
        
        return count1 >= 5 || count2 >= 5;
    }

    /**
     * Places a symbol on the board at the specified position.
     * 
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param symbol The symbol to be placed on the board.
     * @return True if the symbol was successfully placed, false otherwise.
     */
    public boolean placeSymbol(int row, int col, char symbol) {
        if (isValidMove(row, col, symbol)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current game board.
     */
    public char[][] getBoard() {
        return board;
    }

    /**
     * Gets the size of the game board.
     * 
     * @return The size of the square game board.
     */
    public int getBoardSize() {
        return boardSize;
    }
}