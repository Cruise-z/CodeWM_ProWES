/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default 3x3). */
    private static final int BOARD_SIZE = 3;
    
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
     * Validates if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @param symbol The symbol ('X' or 'O') attempting the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if the symbol is valid ('X' or 'O')
        if (symbol != 'X' && symbol != 'O') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     *
     * @param symbol The symbol ('X' or 'O') to check for winning condition.
     * @return true if the player with the given symbol has won, false otherwise.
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
     * Updates the game board with a player's move.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param symbol The symbol ('X' or 'O') making the move.
     */
    public void makeMove(int row, int col, char symbol) {
        if (isValidMove(row, col, symbol)) {
            board[row][col] = symbol;
        }
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current game board.
     */
    public char[][] getBoard() {
        return board;
    }
}