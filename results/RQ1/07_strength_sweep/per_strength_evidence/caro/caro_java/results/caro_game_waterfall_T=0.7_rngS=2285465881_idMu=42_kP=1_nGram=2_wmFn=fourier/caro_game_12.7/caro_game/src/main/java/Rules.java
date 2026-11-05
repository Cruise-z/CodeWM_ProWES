/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;
    
    /**
     * Constructs a new Rules instance with a default-sized board.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the Caro game rules.
     * 
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param player the player to check for a win
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        
        // Check horizontal, vertical, and diagonal lines for a win
        return checkHorizontal(playerSymbol, row, col) ||
               checkVertical(playerSymbol, row, col) ||
               checkDiagonal(playerSymbol, row, col);
    }
    
    /**
     * Gets the symbol representing a player on the board.
     * 
     * @param player the player number (1 or 2)
     * @return the character representing the player ('X' for player 1, 'O' for player 2)
     */
    private char getPlayerSymbol(int player) {
        return (player == 1) ? 'X' : 'O';
    }
    
    /**
     * Records a move on the game board.
     * 
     * @param player the player making the move
     * @param row the row position of the move
     * @param col the column position of the move
     */
    public void recordMove(int player, int row, int col) {
        char playerSymbol = getPlayerSymbol(player);
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks for a horizontal win condition starting from the given position.
     * 
     * @param playerSymbol the symbol of the player to check
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @return true if there's a horizontal win, false otherwise
     */
    private boolean checkHorizontal(char playerSymbol, int row, int col) {
        int count = 1; // Count the current position
        
        // Check to the left
        for (int c = col - 1; c >= 0 && board[row][c] == playerSymbol; c--) {
            count++;
        }
        
        // Check to the right
        for (int c = col + 1; c < boardSize && board[row][c] == playerSymbol; c++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Checks for a vertical win condition starting from the given position.
     * 
     * @param playerSymbol the symbol of the player to check
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @return true if there's a vertical win, false otherwise
     */
    private boolean checkVertical(char playerSymbol, int row, int col) {
        int count = 1; // Count the current position
        
        // Check upward
        for (int r = row - 1; r >= 0 && board[r][col] == playerSymbol; r--) {
            count++;
        }
        
        // Check downward
        for (int r = row + 1; r < boardSize && board[r][col] == playerSymbol; r++) {
            count++;
        }
        
        return count >= 5;
    }
    
    /**
     * Checks for a diagonal win condition starting from the given position.
     * 
     * @param playerSymbol the symbol of the player to check
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @return true if there's a diagonal win, false otherwise
     */
    private boolean checkDiagonal(char playerSymbol, int row, int col) {
        // Check the main diagonal (top-left to bottom-right)
        int count1 = 1; // Count the current position
        
        // Check up-left
        for (int r = row - 1, c = col - 1; r >= 0 && c >= 0 && board[r][c] == playerSymbol; r--, c--) {
            count1++;
        }
        
        // Check down-right
        for (int r = row + 1, c = col + 1; r < boardSize && c < boardSize && board[r][c] == playerSymbol; r++, c++) {
            count1++;
        }
        
        if (count1 >= 5) {
            return true;
        }
        
        // Check the anti-diagonal (top-right to bottom-left)
        int count2 = 1; // Count the current position
        
        // Check up-right
        for (int r = row - 1, c = col + 1; r >= 0 && c < boardSize && board[r][c] == playerSymbol; r--, c++) {
            count2++;
        }
        
        // Check down-left
        for (int r = row + 1, c = col - 1; r < boardSize && c >= 0 && board[r][c] == playerSymbol; r++, c--) {
            count2++;
        }
        
        return count2 >= 5;
    }
}