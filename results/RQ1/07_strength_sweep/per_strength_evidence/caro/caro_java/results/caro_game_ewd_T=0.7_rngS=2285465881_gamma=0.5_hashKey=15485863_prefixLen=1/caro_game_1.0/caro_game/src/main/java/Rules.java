/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size */
    private static final int DEFAULT_BOARD_SIZE = 10;
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. Coordinates are within the board boundaries
     * 2. The cell at the specified position is empty (contains 0)
     *
     * @param board the game board represented as a 2D array
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int[][] board, int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is empty (assuming 0 means empty)
        return board[row][col] == 0;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @param board the game board represented as a 2D array
     * @param playerId the ID of the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int[][] board, int playerId) {
        int rows = board.length;
        int cols = board[0].length;
        
        // Check all possible winning patterns
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // Skip empty cells
                if (board[i][j] != playerId) {
                    continue;
                }
                
                // Check horizontal pattern (right)
                if (j + 4 < cols) {
                    boolean win = true;
                    for (int k = 1; k <= 4; k++) {
                        if (board[i][j + k] != playerId) {
                            win = false;
                            break;
                        }
                    }
                    if (win) {
                        return true;
                    }
                }
                
                // Check vertical pattern (down)
                if (i + 4 < rows) {
                    boolean win = true;
                    for (int k = 1; k <= 4; k++) {
                        if (board[i + k][j] != playerId) {
                            win = false;
                            break;
                        }
                    }
                    if (win) {
                        return true;
                    }
                }
                
                // Check diagonal pattern (down-right)
                if (i + 4 < rows && j + 4 < cols) {
                    boolean win = true;
                    for (int k = 1; k <= 4; k++) {
                        if (board[i + k][j + k] != playerId) {
                            win = false;
                            break;
                        }
                    }
                    if (win) {
                        return true;
                    }
                }
                
                // Check diagonal pattern (down-left)
                if (i + 4 < rows && j - 4 >= 0) {
                    boolean win = true;
                    for (int k = 1; k <= 4; k++) {
                        if (board[i + k][j - k] != playerId) {
                            win = false;
                            break;
                        }
                    }
                    if (win) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
}