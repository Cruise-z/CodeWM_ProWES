/**
 * Rules class defines the core game rules for the Caro game.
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
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     * 
     * @param row The row index of the position to check.
     * @param col The column index of the position to check.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Updates the game board with a player's move.
     * 
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param symbol The symbol ('X' or 'O') of the player making the move.
     */
    public void makeMove(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
        }
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting three of their symbols in a row, column, or diagonal.
     * 
     * @param symbol The symbol ('X' or 'O') of the player to check for victory.
     * @return true if the player has won, false otherwise.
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
        
        // Check main diagonal
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        
        // Check anti-diagonal
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the game is a draw.
     * A draw occurs when the board is full and no player has won.
     * 
     * @return true if the game is a draw, false otherwise.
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
     * @return A 2D array representing the current game board.
     */
    public char[][] getBoard() {
        return board;
    }
}