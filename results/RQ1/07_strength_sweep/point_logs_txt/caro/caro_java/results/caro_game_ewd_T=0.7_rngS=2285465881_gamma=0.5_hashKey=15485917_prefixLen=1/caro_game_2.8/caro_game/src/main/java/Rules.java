/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default is 3x3). */
    private static final int BOARD_SIZE = 3;
    
    /**
     * Constructor initializes the game rules with an empty board.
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
     * Makes a move on the board for the specified player at the given position.
     *
     * @param row the row index where the move is made
     * @param col the column index where the move is made
     * @param player the player making the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col, Player player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player.getSymbol();
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     *
     * @param player the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(Player player) {
        char symbol = player.getSymbol();
        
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
     * Checks if the game is a draw (board is full and no winner).
     *
     * @return true if the game is a draw, false otherwise
     */
    public boolean isDraw() {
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
     * @return the 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}