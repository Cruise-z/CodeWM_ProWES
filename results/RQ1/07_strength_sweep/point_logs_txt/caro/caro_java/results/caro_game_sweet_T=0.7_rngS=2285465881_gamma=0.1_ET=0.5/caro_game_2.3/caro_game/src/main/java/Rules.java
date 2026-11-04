/**
 * Rules class encapsulates the game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /**
     * Validates if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The row and column indices are within the board boundaries
     * 2. The position on the board is empty ('-')
     *
     * @param board The current state of the game board
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(char[][] board, int row, int col) {
        // Check if row and column indices are within bounds
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == '-';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting three of their symbols in a row, column, or diagonal.
     *
     * @param board The current state of the game board
     * @param playerSymbol The symbol of the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char[][] board, char playerSymbol) {
        int size = board.length;
        
        // Check rows
        for (int i = 0; i < size; i++) {
            boolean rowWin = true;
            for (int j = 0; j < size; j++) {
                if (board[i][j] != playerSymbol) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < size; j++) {
            boolean colWin = true;
            for (int i = 0; i < size; i++) {
                if (board[i][j] != playerSymbol) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) {
                return true;
            }
        }
        
        // Check main diagonal (top-left to bottom-right)
        boolean diag1Win = true;
        for (int i = 0; i < size; i++) {
            if (board[i][i] != playerSymbol) {
                diag1Win = false;
                break;
            }
        }
        if (diag1Win) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        boolean diag2Win = true;
        for (int i = 0; i < size; i++) {
            if (board[i][size - 1 - i] != playerSymbol) {
                diag2Win = false;
                break;
            }
        }
        if (diag2Win) {
            return true;
        }
        
        // No winning condition met
        return false;
    }
}