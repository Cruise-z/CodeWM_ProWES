/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol. */
    private char currentPlayer;
    
    /** Constructor initializes the game board. */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /** Initializes the game board with empty cells. */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified coordinates is valid.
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
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Makes a move at the specified coordinates for the current player.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkLine(i, j, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (checkLine(i, j, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there's a winning line starting at (row, col)
     * in the direction defined by (deltaRow, deltaCol).
     *
     * @param row Starting row index
     * @param col Starting column index
     * @param deltaRow Row increment per step
     * @param deltaCol Column increment per step
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
        char player = board[row][col];
        if (player == ' ') {
            return false;
        }
        
        for (int i = 1; i < 5; i++) {
            int newRow = row + i * deltaRow;
            int newCol = col + i * deltaCol;
            
            // Check if the new position is out of bounds
            if (newRow < 0 || newRow >= BOARD_SIZE || newCol < 0 || newCol >= BOARD_SIZE) {
                return false;
            }
            
            // Check if the cell doesn't match the player
            if (board[newRow][newCol] != player) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return The current player symbol ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row The row index
     * @param col The column index
     * @return The character at the specified position (' ', 'X', or 'O')
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}