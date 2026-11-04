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
        // Check horizontal, vertical, and diagonal directions
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal /
    }

    /**
     * Helper method to check consecutive symbols in a given direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerSymbol The symbol to count.
     * @param deltaRow The row step for the direction.
     * @param deltaCol The column step for the direction.
     * @return true if five consecutive symbols are found, false otherwise.
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current cell
        
        // Check in positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param row The starting row index.
     * @param col The starting column index.
     * @param playerSymbol The symbol to count.
     * @param deltaRow The row step for the direction.
     * @param deltaCol The column step for the direction.
     * @return The number of consecutive symbols found in the direction.
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < boardSize && c >= 0 && c < boardSize) {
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
     * Places a move on the board.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }

    /**
     * Checks if the board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise.
     */
    public boolean isBoardFull() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets the current state of the board.
     *
     * @return A copy of the current board state.
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, boardSize);
        }
        return boardCopy;
    }
}