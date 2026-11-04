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
     * Constructs a new Rules instance with an empty game board.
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
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param playerSymbol The symbol ('X' or 'O') of the player to check.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == playerSymbol && 
                board[i][1] == playerSymbol && 
                board[i][2] == playerSymbol) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] == playerSymbol && 
                board[1][j] == playerSymbol && 
                board[2][j] == playerSymbol) {
                return true;
            }
        }
        
        // Check main diagonal
        if (board[0][0] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][2] == playerSymbol) {
            return true;
        }
        
        // Check anti-diagonal
        if (board[0][2] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][0] == playerSymbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param row The row index where the symbol is placed.
     * @param col The column index where the symbol is placed.
     * @param playerSymbol The symbol ('X' or 'O') to place on the board.
     */
    public void makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
        }
    }
    
    /**
     * Checks if the game is a draw (i.e., the board is full with no winner).
     *
     * @return true if the game is a draw, false otherwise.
     */
    public boolean isDraw() {
        // Check if there are any empty spaces left on the board
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}