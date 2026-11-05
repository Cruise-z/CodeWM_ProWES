/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (typically 'X' or 'O'). */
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
     * @param row the row index where the move is to be placed
     * @param col the column index where the move is to be placed
     * @return true if the move is valid, false otherwise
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
     * @param row the row index where the move is to be placed
     * @param col the column index where the move is to be placed
     * @return true if the move was successfully placed, false otherwise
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
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    /**
     * Checks for a winning condition in rows.
     *
     * @return true if a player has five consecutive stones in a row, false otherwise
     */
    private boolean checkRows() {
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
     * Checks for a winning condition in columns.
     *
     * @return true if a player has five consecutive stones in a column, false otherwise
     */
    private boolean checkColumns() {
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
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
     * Checks for a winning condition in diagonals.
     *
     * @return true if a player has five consecutive stones in a diagonal, false otherwise
     */
    private boolean checkDiagonals() {
        // Check main diagonals (top-left to bottom-right)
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
        
        // Check anti-diagonals (top-right to bottom-left)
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
     * Gets the current player symbol.
     *
     * @return the current player symbol
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row the row index
     * @param col the column index
     * @return the character at the specified position
     */
    public char getBoardPosition(int row, int col) {
        return board[row][col];
    }
}