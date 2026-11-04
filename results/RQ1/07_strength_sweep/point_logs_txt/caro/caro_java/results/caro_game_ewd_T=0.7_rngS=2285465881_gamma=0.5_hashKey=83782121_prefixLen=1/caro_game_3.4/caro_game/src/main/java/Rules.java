/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The board size for the Caro game. Default is 15x15. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final String[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new String[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = "";
            }
        }
    }
    
    /**
     * Validates if a move is valid according to the Caro game rules.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (!board[row][col].isEmpty()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if a player has won the game by forming a line of five stones.
     *
     * @param row the row position of the last move
     * @param col the column position of the last move
     * @param player the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, String player) {
        // Check horizontal line
        if (checkDirection(row, col, 0, 1, player) >= 5) {
            return true;
        }
        
        // Check vertical line
        if (checkDirection(row, col, 1, 0, player) >= 5) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, player) >= 5) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, player) >= 5) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to count consecutive stones in a specific direction.
     *
     * @param row starting row position
     * @param col starting column position
     * @param deltaRow row increment for direction
     * @param deltaCol column increment for direction
     * @param player the player whose stones we're counting
     * @return number of consecutive stones in the given direction
     */
    private int checkDirection(int row, int col, int deltaRow, int deltaCol, String player) {
        int count = 1; // Count the current stone
        
        // Count in positive direction
        int r = row + deltaRow;
        int c = col + deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE 
               && board[r][c].equals(player)) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        // Count in negative direction
        r = row - deltaRow;
        c = col - deltaCol;
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE 
               && board[r][c].equals(player)) {
            count++;
            r -= deltaRow;
            c -= deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a stone on the board at the specified position.
     *
     * @param row the row position to place the stone
     * @param col the column position to place the stone
     * @param player the player placing the stone
     * @return true if the stone was placed successfully, false otherwise
     */
    public boolean placeStone(int row, int col, String player) {
        if (isValidMove(row, col)) {
            board[row][col] = player;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the board.
     *
     * @return a copy of the board
     */
    public String[][] getBoard() {
        String[][] boardCopy = new String[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}