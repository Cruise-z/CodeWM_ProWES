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
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkConsecutiveMarks(row, col, 0, 1)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkConsecutiveMarks(row, col, 1, 0)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkConsecutiveMarks(row, col, 1, 1)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkConsecutiveMarks(row, col, 1, -1)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive marks in a given direction.
     *
     * @param startRow starting row index
     * @param startCol starting column index
     * @param deltaRow row increment per step
     * @param deltaCol column increment per step
     * @return true if there are five consecutive marks, false otherwise
     */
    private boolean checkConsecutiveMarks(int startRow, int startCol, int deltaRow, int deltaCol) {
        char firstMark = board[startRow][startCol];
        
        // If the first position is empty, no win is possible
        if (firstMark == ' ') {
            return false;
        }
        
        // Check the next four positions in the specified direction
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // If any position doesn't match the first mark, no win
            if (board[row][col] != firstMark) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Places a mark on the board at the specified position.
     * This method assumes the move is valid (should be validated before calling).
     *
     * @param row the row coordinate where the mark should be placed
     * @param col the column coordinate where the mark should be placed
     * @param mark the mark ('X' or 'O') to place on the board
     */
    public void placeMark(int row, int col, char mark) {
        board[row][col] = mark;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return the 2D character array representing the board
     */
    public char[][] getBoard() {
        return board;
    }
}