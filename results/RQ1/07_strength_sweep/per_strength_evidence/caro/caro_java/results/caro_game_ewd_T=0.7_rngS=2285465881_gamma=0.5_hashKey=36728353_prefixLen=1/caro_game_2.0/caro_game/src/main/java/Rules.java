/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** The current player who is about to make a move. */
    private char currentPlayer;
    
    /**
     * Initializes the game rules with a default-sized board.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Makes a move at the specified position for the current player.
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
        switchPlayer();
        return true;
    }
    
    /**
     * Switches the current player to the other player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check for a winning condition in rows, columns, and diagonals
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    /**
     * Checks if the current player has won by completing a line in any row.
     *
     * @return true if a winning row exists, false otherwise
     */
    private boolean checkRows() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLineForWin(i, 0, 0, 1)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the current player has won by completing a line in any column.
     *
     * @return true if a winning column exists, false otherwise
     */
    private boolean checkColumns() {
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLineForWin(0, j, 1, 0)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if the current player has won by completing a line in any diagonal.
     *
     * @return true if a winning diagonal exists, false otherwise
     */
    private boolean checkDiagonals() {
        // Check main diagonal (top-left to bottom-right)
        if (checkLineForWin(0, 0, 1, 1)) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        if (checkLineForWin(0, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check a line for a winning sequence.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkLineForWin(int startRow, int startCol, int deltaRow, int deltaCol) {
        char player = currentPlayer;
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && 
               col >= 0 && col < DEFAULT_BOARD_SIZE) {
            
            if (board[row][col] == player) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
}