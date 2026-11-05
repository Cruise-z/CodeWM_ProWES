/**
 * Rules class implements the core game rules for the Caro game.
 * This class validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 15;
    private final int[][] board;
    
    /** 
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new int[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with 0 (empty cells)
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = 0;
            }
        }
    }
    
    /**
     * Validates if a move is valid according to game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The cell at the specified position is empty (contains 0)
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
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
     * A player wins by getting five of their stones in a row horizontally,
     * vertically, or diagonally.
     * 
     * @return true if a win condition is met, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                int player = board[i][j];
                if (player != 0) {
                    // Check horizontal
                    if (j + 4 < BOARD_SIZE) {
                        if (board[i][j+1] == player && 
                            board[i][j+2] == player && 
                            board[i][j+3] == player && 
                            board[i][j+4] == player) {
                            return true;
                        }
                    }
                    
                    // Check vertical
                    if (i + 4 < BOARD_SIZE) {
                        if (board[i+1][j] == player && 
                            board[i+2][j] == player && 
                            board[i+3][j] == player && 
                            board[i+4][j] == player) {
                            return true;
                        }
                    }
                    
                    // Check diagonal (top-left to bottom-right)
                    if (i + 4 < BOARD_SIZE && j + 4 < BOARD_SIZE) {
                        if (board[i+1][j+1] == player && 
                            board[i+2][j+2] == player && 
                            board[i+3][j+3] == player && 
                            board[i+4][j+4] == player) {
                            return true;
                        }
                    }
                    
                    // Check diagonal (top-right to bottom-left)
                    if (i + 4 < BOARD_SIZE && j - 4 >= 0) {
                        if (board[i+1][j-1] == player && 
                            board[i+2][j-2] == player && 
                            board[i+3][j-3] == player && 
                            board[i+4][j-4] == player) {
                            return true;
                        }
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a stone on the board for the specified player at the given coordinates.
     * This method assumes the move has already been validated.
     * 
     * @param row The row coordinate where the stone is placed
     * @param col The column coordinate where the stone is placed
     * @param player The player ID (1 or 2) placing the stone
     */
    public void placeStone(int row, int col, int player) {
        board[row][col] = player;
    }
    
    /**
     * Gets the current state of the board at the specified position.
     * 
     * @param row The row coordinate
     * @param col The column coordinate
     * @return The player ID (1 or 2) if occupied, 0 if empty
     */
    public int getCellState(int row, int col) {
        return board[row][col];
    }
}