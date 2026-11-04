/**
 * Rules class defines the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /**
     * Validates if a move is allowed at the specified position on the board.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries (0-2 for both rows and columns)
     * 2. The specified position is empty (contains a space character)
     *
     * @param board the current state of the game board
     * @param row the row index of the proposed move
     * @param col the column index of the proposed move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(char[][] board, int row, int col) {
        // Check if row and column are within bounds
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by placing three of their symbols in a horizontal, vertical, or diagonal line.
     *
     * @param board the current state of the game board
     * @param playerSymbol the symbol of the player to check for a win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, char playerSymbol) {
        // Check rows
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == playerSymbol && board[i][1] == playerSymbol && board[i][2] == playerSymbol) {
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < 3; i++) {
            if (board[0][i] == playerSymbol && board[1][i] == playerSymbol && board[2][i] == playerSymbol) {
                return true;
            }
        }

        // Check main diagonal (top-left to bottom-right)
        if (board[0][0] == playerSymbol && board[1][1] == playerSymbol && board[2][2] == playerSymbol) {
            return true;
        }

        // Check anti-diagonal (top-right to bottom-left)
        if (board[0][2] == playerSymbol && board[1][1] == playerSymbol && board[2][0] == playerSymbol) {
            return true;
        }

        // No winning condition found
        return false;
    }
}