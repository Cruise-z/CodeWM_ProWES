/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is currently empty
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
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all positions on the board for potential wins
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != ' ') {
                    char player = board[row][col];
                    if (checkWinFromPosition(row, col, player)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if a player has won from a specific position.
     * Checks all possible directions (horizontal, vertical, diagonal).
     *
     * @param row the row coordinate of the starting position
     * @param col the column coordinate of the starting position
     * @param player the player symbol to check for a win
     * @return true if the player has won from this position, false otherwise
     */
    private boolean checkWinFromPosition(int row, int col, char player) {
        // Directions: horizontal, vertical, diagonal down-right, diagonal down-left
        int[][] directions = {{0, 1}, {1, 0}, {1, 1}, {1, -1}};
        
        for (int[] direction : directions) {
            int count = 1; // Count the current position
            
            // Check in positive direction
            for (int i = 1; i < 5; i++) {
                int newRow = row + direction[0] * i;
                int newCol = col + direction[1] * i;
                
                if (newRow >= 0 && newRow < BOARD_SIZE && 
                    newCol >= 0 && newCol < BOARD_SIZE && 
                    board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }
            
            // Check in negative direction
            for (int i = 1; i < 5; i++) {
                int newRow = row - direction[0] * i;
                int newCol = col - direction[1] * i;
                
                if (newRow >= 0 && newRow < BOARD_SIZE && 
                    newCol >= 0 && newCol < BOARD_SIZE && 
                    board[newRow][newCol] == player) {
                    count++;
                } else {
                    break;
                }
            }
            
            // If we found 5 in a row, return true
            if (count >= 5) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move is valid (should be validated before calling).
     *
     * @param row the row coordinate where to place the mark
     * @param col the column coordinate where to place the mark
     * @param player the player symbol ('X' or 'O') to place on the board
     */
    public void placeMark(int row, int col, char player) {
        board[row][col] = player;
    }
}