/**
 * Rules class implements the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
    private final char[][] board;
    
    /** The size of the game board (default 3x3) */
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
     * Checks if a move is valid according to the game rules.
     * 
     * @param row The row where the move is attempted
     * @param col The column where the move is attempted
     * @param playerSymbol The symbol of the player making the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, String playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if the player symbol is valid
        if (!playerSymbol.equals("X") && !playerSymbol.equals("O")) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Records a move on the game board.
     * 
     * @param row The row where the move is made
     * @param col The column where the move is made
     * @param playerSymbol The symbol of the player making the move
     */
    public void recordMove(int row, int col, String playerSymbol) {
        board[row][col] = playerSymbol.charAt(0);
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol The symbol of the player to check for win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(String playerSymbol) {
        char symbol = playerSymbol.charAt(0);
        
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] == symbol && board[1][j] == symbol && board[2][j] == symbol) {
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
     * Checks if the game is a draw (board is full with no winner).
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
     * @return A 2D array representing the current game board
     */
    public char[][] getBoard() {
        return board;
    }
}