/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board used for game state tracking. */
    private final char[][] board;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // In a more complex implementation, additional validation could be added here
        // For now, we just check boundaries and occupied cells
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for a winning sequence
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }
    
    /**
     * Helper method to check for a horizontal winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check left side
        int leftCol = col - 1;
        while (leftCol >= 0 && board[row][leftCol] == playerSymbol) {
            count++;
            leftCol--;
        }
        
        // Check right side
        int rightCol = col + 1;
        while (rightCol < DEFAULT_BOARD_SIZE && board[row][rightCol] == playerSymbol) {
            count++;
            rightCol++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a vertical winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check above
        int topRow = row - 1;
        while (topRow >= 0 && board[topRow][col] == playerSymbol) {
            count++;
            topRow--;
        }
        
        // Check below
        int bottomRow = row + 1;
        while (bottomRow < DEFAULT_BOARD_SIZE && board[bottomRow][col] == playerSymbol) {
            count++;
            bottomRow++;
        }
        
        return count >= 5;
    }
    
    /**
     * Helper method to check for a diagonal winning sequence.
     * 
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the current piece
        
        int r1 = row - 1;
        int c1 = col - 1;
        while (r1 >= 0 && c1 >= 0 && board[r1][c1] == playerSymbol) {
            count1++;
            r1--;
            c1--;
        }
        
        int r2 = row + 1;
        int c2 = col + 1;
        while (r2 < DEFAULT_BOARD_SIZE && c2 < DEFAULT_BOARD_SIZE && board[r2][c2] == playerSymbol) {
            count1++;
            r2++;
            c2++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current piece
        
        int r3 = row - 1;
        int c3 = col + 1;
        while (r3 >= 0 && c3 < DEFAULT_BOARD_SIZE && board[r3][c3] == playerSymbol) {
            count2++;
            r3--;
            c3++;
        }
        
        int r4 = row + 1;
        int c4 = col - 1;
        while (r4 < DEFAULT_BOARD_SIZE && c4 >= 0 && board[r4][c4] == playerSymbol) {
            count2++;
            r4++;
            c4--;
        }
        
        return count2 >= 5;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * 
     * @param row The row index to place the symbol
     * @param col The column index to place the symbol
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the board is full (no empty spaces left).
     * 
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}