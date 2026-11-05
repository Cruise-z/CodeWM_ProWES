/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col].isEmpty();
    }
    
    /**
     * Checks if a player has won the game based on the current board state.
     * 
     * @param player The player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(String player) {
        // Check all possible win conditions: horizontal, vertical, diagonal
        return checkHorizontal(player) || checkVertical(player) || 
               checkDiagonal(player) || checkAntiDiagonal(player);
    }
    
    /**
     * Checks for a winning sequence in horizontal direction.
     * 
     * @param player The player to check for win condition
     * @return true if player has 5 consecutive stones horizontally, false otherwise
     */
    private boolean checkHorizontal(String player) {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j].equals(player) && 
                    board[i][j+1].equals(player) && 
                    board[i][j+2].equals(player) && 
                    board[i][j+3].equals(player) && 
                    board[i][j+4].equals(player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning sequence in vertical direction.
     * 
     * @param player The player to check for win condition
     * @return true if player has 5 consecutive stones vertically, false otherwise
     */
    private boolean checkVertical(String player) {
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j].equals(player) && 
                    board[i+1][j].equals(player) && 
                    board[i+2][j].equals(player) && 
                    board[i+3][j].equals(player) && 
                    board[i+4][j].equals(player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning sequence in diagonal direction.
     * 
     * @param player The player to check for win condition
     * @return true if player has 5 consecutive stones diagonally, false otherwise
     */
    private boolean checkDiagonal(String player) {
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j].equals(player) && 
                    board[i+1][j+1].equals(player) && 
                    board[i+2][j+2].equals(player) && 
                    board[i+3][j+3].equals(player) && 
                    board[i+4][j+4].equals(player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning sequence in anti-diagonal direction.
     * 
     * @param player The player to check for win condition
     * @return true if player has 5 consecutive stones anti-diagonally, false otherwise
     */
    private boolean checkAntiDiagonal(String player) {
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j].equals(player) && 
                    board[i+1][j-1].equals(player) && 
                    board[i+2][j-2].equals(player) && 
                    board[i+3][j-3].equals(player) && 
                    board[i+4][j-4].equals(player)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    /**
     * Places a stone on the board at the specified position.
     * 
     * @param row The row index where the stone should be placed
     * @param col The column index where the stone should be placed
     * @param player The player placing the stone
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col, String player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
}