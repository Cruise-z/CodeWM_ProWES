/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array */
    private static final int BOARD_SIZE = 15;
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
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
     * Validates if a move is allowed according to the game rules.
     * 
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param symbol The symbol to be placed (e.g., 'X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char symbol) {
        // Check if coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Additional rule checks can be added here if needed
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Check horizontal, vertical, and diagonal lines for five consecutive symbols
        return checkHorizontal(row, col, symbol) ||
               checkVertical(row, col, symbol) ||
               checkDiagonal(row, col, symbol);
    }
    
    /**
     * Helper method to check for horizontal winning line.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if there are five consecutive symbols horizontally, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char symbol) {
        int count = 1; // Count includes the current position
        
        // Check leftward
        int c = col - 1;
        while (c >= 0 && board[row][c] == symbol) {
            count++;
            c--;
        }
        
        // Check rightward
        c = col + 1;
        while (c < BOARD_SIZE && board[row][c] == symbol) {
            count++;
            c++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for vertical winning line.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if there are five consecutive symbols vertically, false otherwise
     */
    private boolean checkVertical(int row, int col, char symbol) {
        int count = 1; // Count includes the current position
        
        // Check upward
        int r = row - 1;
        while (r >= 0 && board[r][col] == symbol) {
            count++;
            r--;
        }
        
        // Check downward
        r = row + 1;
        while (r < BOARD_SIZE && board[r][col] == symbol) {
            count++;
            r++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for diagonal winning lines.
     * 
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param symbol The symbol of the player who made the last move
     * @return true if there are five consecutive symbols diagonally, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char symbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count includes the current position
        
        // Check top-left direction
        int r = row - 1;
        int c = col - 1;
        while (r >= 0 && c >= 0 && board[r][c] == symbol) {
            count1++;
            r--;
            c--;
        }
        
        // Check bottom-right direction
        r = row + 1;
        c = col + 1;
        while (r < BOARD_SIZE && c < BOARD_SIZE && board[r][c] == symbol) {
            count1++;
            r++;
            c++;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count includes the current position
        
        // Check top-right direction
        r = row - 1;
        c = col + 1;
        while (r >= 0 && c < BOARD_SIZE && board[r][c] == symbol) {
            count2++;
            r--;
            c++;
        }
        
        // Check bottom-left direction
        r = row + 1;
        c = col - 1;
        while (r < BOARD_SIZE && c >= 0 && board[r][c] == symbol) {
            count2++;
            r++;
            c--;
        }
        
        return count1 >= 5 || count2 >= 5;
    }
    
    /**
     * Places a symbol on the board at the specified position.
     * 
     * @param row The row coordinate where the symbol is placed
     * @param col The column coordinate where the symbol is placed
     * @param symbol The symbol to be placed on the board
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}