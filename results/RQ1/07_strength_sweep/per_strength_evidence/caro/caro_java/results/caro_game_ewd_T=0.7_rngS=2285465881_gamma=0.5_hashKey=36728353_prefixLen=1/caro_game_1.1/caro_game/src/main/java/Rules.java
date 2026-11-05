/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 3x3). */
    private static final int BOARD_SIZE = 3;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row The row index of the move (0-2).
     * @param col The column index of the move (0-2).
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game.
     * 
     * @param playerSymbol The symbol representing the player ('X' or 'O').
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
        
        // Check diagonals
        if (board[0][0] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][2] == playerSymbol) {
            return true;
        }
        
        if (board[0][2] == playerSymbol && 
            board[1][1] == playerSymbol && 
            board[2][0] == playerSymbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * 
     * @param row The row index where the mark should be placed.
     * @param col The column index where the mark should be placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the mark was successfully placed, false otherwise.
     */
    public boolean placeMark(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the game is a draw (board is full with no winner).
     * 
     * @return true if the game is a draw, false otherwise.
     */
    public boolean isDraw() {
        // Check if all positions are filled
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return !checkWinCondition('X') && !checkWinCondition('O');
    }
    
    /**
     * Gets the current state of the board.
     * 
     * @return A 2D array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
}