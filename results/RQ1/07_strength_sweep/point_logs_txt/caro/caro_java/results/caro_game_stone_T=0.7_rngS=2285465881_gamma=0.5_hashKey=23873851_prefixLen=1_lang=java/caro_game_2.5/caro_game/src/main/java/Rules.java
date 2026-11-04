/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /**
     * Validates if a move is valid according to the game rules.
     * 
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param board the game board state
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char[][] board) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != '\0') {
            return false;
        }
        
        // If all checks pass, the move is valid
        return true;
    }
    
    /**
     * Checks if a player has won the game based on the current board state.
     * 
     * @param board the current game board
     * @param player the player symbol to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, char player) {
        int rows = board.length;
        int cols = board[0].length;
        
        // Check horizontal lines
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= cols - 5; j++) {
                if (board[i][j] == player && 
                    board[i][j+1] == player && 
                    board[i][j+2] == player && 
                    board[i][j+3] == player && 
                    board[i][j+4] == player) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= rows - 5; i++) {
            for (int j = 0; j < cols; j++) {
                if (board[i][j] == player && 
                    board[i+1][j] == player && 
                    board[i+2][j] == player && 
                    board[i+3][j] == player && 
                    board[i+4][j] == player) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-left to bottom-right)
        for (int i = 0; i <= rows - 5; i++) {
            for (int j = 0; j <= cols - 5; j++) {
                if (board[i][j] == player && 
                    board[i+1][j+1] == player && 
                    board[i+2][j+2] == player && 
                    board[i+3][j+3] == player && 
                    board[i+4][j+4] == player) {
                    return true;
                }
            }
        }
        
        // Check diagonal (top-right to bottom-left)
        for (int i = 0; i <= rows - 5; i++) {
            for (int j = 4; j < cols; j++) {
                if (board[i][j] == player && 
                    board[i+1][j-1] == player && 
                    board[i+2][j-2] == player && 
                    board[i+3][j-3] == player && 
                    board[i+4][j-4] == player) {
                    return true;
                }
            }
        }
        
        // No winning condition found
        return false;
    }
    
    /**
     * Default implementation for checking win condition without specifying player.
     * This is a simplified version that checks for any win condition.
     * 
     * @param board the current game board
     * @return true if any player has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board) {
        // Check for both players (X and O)
        return checkWinCondition(board, 'X') || checkWinCondition(board, 'O');
    }
}