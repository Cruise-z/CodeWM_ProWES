/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 3x3). */
    private static final int BOARD_SIZE = 3;
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row the row index where the move is attempted
     * @param col the column index where the move is attempted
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
     * Updates the game board with a player's move.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     * @param symbol the symbol of the player making the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMove(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param symbol the symbol of the player to check for a win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the game is a draw (board is full and no winner).
     *
     * @return true if the game is a draw, false otherwise
     */
    public boolean isDraw() {
        // Check if all cells are filled
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}