/**
 * Rules class implements the core game rules for the Caro game.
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
     * Constructs a new Rules instance with a default-sized game board.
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
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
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
     * Makes a move on the board at the specified position for the current player.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch player after successful move
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    /**
     * Checks for a winning condition in rows.
     *
     * @return true if a player has won in any row, false otherwise.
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
     * @return true if a player has won in any column, false otherwise.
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
     * @return true if a player has won in any diagonal, false otherwise.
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
     * Gets the current player who is about to make a move.
     *
     * @return The character representing the current player ('X' or 'O').
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at the specified position on the board.
     *
     * @param row The row index.
     * @param col The column index.
     * @return The character at the specified position (' ', 'X', or 'O').
     */
    public char getCell(int row, int col) {
        return board[row][col];
    }
}