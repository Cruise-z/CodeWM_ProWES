/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int DEFAULT_BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /** Current player symbol (used for win condition checking) */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = ' ';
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
     * Validates if a move is allowed at the specified position.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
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
     * Records a move on the board for the specified player.
     * 
     * @param row The row index where the move is made
     * @param col The column index where the move is made
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move was successfully recorded, false otherwise
     */
    public boolean recordMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        this.currentPlayer = playerSymbol;
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Helper method to check for horizontal winning lines.
     * 
     * @return true if there's a horizontal line of 5 consecutive symbols, false otherwise
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i][j+1] && 
                    board[i][j] == board[i][j+2] && 
                    board[i][j] == board[i][j+3] && 
                    board[i][j] == board[i][j+4]) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for vertical winning lines.
     * 
     * @return true if there's a vertical line of 5 consecutive symbols, false otherwise
     */
    private boolean checkVertical() {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j] && 
                    board[i][j] == board[i+2][j] && 
                    board[i][j] == board[i+3][j] && 
                    board[i][j] == board[i+4][j]) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check for diagonal winning lines.
     * 
     * @return true if there's a diagonal line of 5 consecutive symbols, false otherwise
     */
    private boolean checkDiagonal() {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j+1] && 
                    board[i][j] == board[i+2][j+2] && 
                    board[i][j] == board[i+3][j+3] && 
                    board[i][j] == board[i+4][j+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonals from top-right to bottom-left
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j-1] && 
                    board[i][j] == board[i+2][j-2] && 
                    board[i][j] == board[i+3][j-3] && 
                    board[i][j] == board[i+4][j-4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}