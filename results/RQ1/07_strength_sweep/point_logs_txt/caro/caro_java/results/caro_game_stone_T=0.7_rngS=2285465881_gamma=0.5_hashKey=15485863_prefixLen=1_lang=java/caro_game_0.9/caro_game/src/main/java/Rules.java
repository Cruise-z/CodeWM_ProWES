/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;

    /**
     * Default constructor initializes the game board.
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
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their stones in a row horizontally, vertically, or diagonally.
     *
     * @return true if there's a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkConsecutiveStones(row, col, 0, 1)) {
                    return true;
                }
            }
        }

        // Check vertical lines
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (checkConsecutiveStones(row, col, 1, 0)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 0; col <= BOARD_SIZE - 5; col++) {
                if (checkConsecutiveStones(row, col, 1, 1)) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-right to bottom-left)
        for (int row = 0; row <= BOARD_SIZE - 5; row++) {
            for (int col = 4; col < BOARD_SIZE; col++) {
                if (checkConsecutiveStones(row, col, 1, -1)) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Helper method to check for consecutive stones in a given direction.
     *
     * @param startRow starting row index
     * @param startCol starting column index
     * @param deltaRow row increment for each step
     * @param deltaCol column increment for each step
     * @return true if 5 consecutive stones are found, false otherwise
     */
    private boolean checkConsecutiveStones(int startRow, int startCol, int deltaRow, int deltaCol) {
        char firstStone = board[startRow][startCol];
        
        // Skip if the first stone is empty
        if (firstStone == ' ') {
            return false;
        }
        
        // Check 5 consecutive positions
        for (int i = 1; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if position is valid and contains the same stone
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE || 
                board[row][col] != firstStone) {
                return false;
            }
        }
        
        return true;
    }

    /**
     * Places a stone on the board at the specified position.
     * This method assumes the move has been validated.
     *
     * @param row the row coordinate where the stone is placed
     * @param col the column coordinate where the stone is placed
     * @param player the player ID (1 or 2) placing the stone
     */
    public void placeStone(int row, int col, int player) {
        if (player == 1) {
            board[row][col] = 'X';
        } else if (player == 2) {
            board[row][col] = 'O';
        }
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