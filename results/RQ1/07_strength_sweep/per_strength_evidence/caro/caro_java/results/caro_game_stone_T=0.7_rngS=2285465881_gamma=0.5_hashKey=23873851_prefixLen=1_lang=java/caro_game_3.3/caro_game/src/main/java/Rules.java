/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (X or O). */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index where the move is to be made.
     * @param col The column index where the move is to be made.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the current player.
     * 
     * @param row The row index where the move is to be made.
     * @param col The column index where the move is to be made.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch to the other player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check horizontal, vertical, and diagonal lines for five in a row
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Checks for five consecutive symbols horizontally.
     * 
     * @return true if a win condition is met horizontally, false otherwise.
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
     * Checks for five consecutive symbols vertically.
     * 
     * @return true if a win condition is met vertically, false otherwise.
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
     * Checks for five consecutive symbols diagonally.
     * 
     * @return true if a win condition is met diagonally, false otherwise.
     */
    private boolean checkDiagonal() {
        // Check main diagonal (top-left to bottom-right)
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
        
        // Check anti-diagonal (top-right to bottom-left)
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
     * Checks if the game board is full (no more moves possible).
     * 
     * @return true if the board is full, false otherwise.
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Gets the current player symbol.
     * 
     * @return The current player symbol ('X' or 'O').
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specified position on the board.
     * 
     * @param row The row index.
     * @param col The column index.
     * @return The character at the specified position (' ', 'X', or 'O').
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return ' '; // Invalid position
        }
        return board[row][col];
    }
}