/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    /** The size of the game board (assumed to be 3x3 for this implementation). */
    private static final int BOARD_SIZE = 3;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /** 
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
    }
    
    /**
     * Validates if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The cell at the specified coordinates is empty (contains 0)
     * 
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == 0;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting three of their marks in a row, column, or diagonal.
     * 
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] != 0 && board[0][j] == board[1][j] && board[1][j] == board[2][j]) {
                return true;
            }
        }
        
        // Check main diagonal
        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return true;
        }
        
        // Check anti-diagonal
        if (board[0][2] != 0 && board[0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Records a move on the game board.
     * This method updates the board state after a valid move is made.
     * 
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param player the player ID (1 or 2) making the move
     * @return true if the move was successfully recorded, false otherwise
     */
    public boolean recordMove(int row, int col, int player) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player;
        return true;
    }
}