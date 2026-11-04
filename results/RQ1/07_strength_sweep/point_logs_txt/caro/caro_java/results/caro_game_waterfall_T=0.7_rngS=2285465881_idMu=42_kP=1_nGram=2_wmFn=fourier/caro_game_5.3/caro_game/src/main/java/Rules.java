/**
 * Rules class encapsulates the core game rules for Caro.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current player symbol. */
    private char currentPlayer;
    
    /** Constructor initializes the game board with empty cells. */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /** Initializes the game board with empty cells. */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to Caro game rules.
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
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param playerSymbol the symbol of the current player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(row, col, playerSymbol) ||
               checkVertical(row, col, playerSymbol) ||
               checkDiagonal(row, col, playerSymbol);
    }
    
    /**
     * Checks for a winning condition in the horizontal direction.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param playerSymbol the symbol of the current player ('X' or 'O')
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check to the left
        for (int c = col - 1; c >= 0 && board[row][c] == playerSymbol; c--) {
            count++;
        }
        
        // Check to the right
        for (int c = col + 1; c < DEFAULT_BOARD_SIZE && board[row][c] == playerSymbol; c++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Checks for a winning condition in the vertical direction.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param playerSymbol the symbol of the current player ('X' or 'O')
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(int row, int col, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check upward
        for (int r = row - 1; r >= 0 && board[r][col] == playerSymbol; r--) {
            count++;
        }
        
        // Check downward
        for (int r = row + 1; r < DEFAULT_BOARD_SIZE && board[r][col] == playerSymbol; r++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Checks for a winning condition in the diagonal directions.
     *
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @param playerSymbol the symbol of the current player ('X' or 'O')
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(int row, int col, char playerSymbol) {
        // Check the main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the current piece
        
        // Check up-left
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0 && board[r][c] == playerSymbol; r--, c--) {
            count1++;
        }
        
        // Check down-right
        for (int r = row + 1, c = col + 1; r < DEFAULT_BOARD_SIZE && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol; r++, c++) {
            count1++;
        }
        
        // Check the anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current piece
        
        // Check up-right
        for (int r = row - 1, c = col + 1; r >= 0 && c < DEFAULT_BOARD_SIZE && board[r][c] == playerSymbol; r--, c++) {
            count2++;
        }
        
        // Check down-left
        for (int r = row + 1, c = col - 1; r < DEFAULT_BOARD_SIZE && c >= 0 && board[r][c] == playerSymbol; r++, c--) {
            count2++;
        }
        
        return count1 >= 5 || count2 >= 5;
    }
    
    /**
     * Places a move on the board.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @param playerSymbol the symbol of the current player ('X' or 'O')
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        return true;
    }
}