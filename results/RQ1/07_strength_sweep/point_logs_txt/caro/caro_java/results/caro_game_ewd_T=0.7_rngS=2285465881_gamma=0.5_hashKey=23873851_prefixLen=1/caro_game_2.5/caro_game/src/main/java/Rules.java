/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final int[][] board;
    
    /** 
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new int[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < DEFAULT_BOARD_SIZE; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row][col + 1] &&
                    board[row][col] == board[row][col + 2] &&
                    board[row][col] == board[row][col + 3] &&
                    board[row][col] == board[row][col + 4]) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int col = 0; col < DEFAULT_BOARD_SIZE; col++) {
            for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col] &&
                    board[row][col] == board[row + 2][col] &&
                    board[row][col] == board[row + 3][col] &&
                    board[row][col] == board[row + 4][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= DEFAULT_BOARD_SIZE - 5; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col + 1] &&
                    board[row][col] == board[row + 2][col + 2] &&
                    board[row][col] == board[row + 3][col + 3] &&
                    board[row][col] == board[row + 4][col + 4]) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= DEFAULT_BOARD_SIZE - 5; row++) {
            for (int col = 4; col < DEFAULT_BOARD_SIZE; col++) {
                if (board[row][col] != 0 && 
                    board[row][col] == board[row + 1][col - 1] &&
                    board[row][col] == board[row + 2][col - 2] &&
                    board[row][col] == board[row + 3][col - 3] &&
                    board[row][col] == board[row + 4][col - 4]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a move on the board for the specified player.
     * 
     * @param row the row index where the move is placed
     * @param col the column index where the move is placed
     * @param player the player ID (1 or 2) making the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, int player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board at a specific position.
     * 
     * @param row the row index
     * @param col the column index
     * @return the player ID (1 or 2) if the cell is occupied, 0 if empty
     */
    public int getBoardState(int row, int col) {
        return board[row][col];
    }
}