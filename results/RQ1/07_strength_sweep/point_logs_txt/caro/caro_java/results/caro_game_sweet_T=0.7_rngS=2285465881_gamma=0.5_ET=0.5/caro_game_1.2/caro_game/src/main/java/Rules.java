/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and victory conditions
 * that govern how the game is played.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board size used for this game instance. */
    private final int boardSize;
    
    /** The winning sequence length required to win. */
    private static final int WINNING_SEQUENCE = 5;
    
    /**
     * Default constructor initializes the rules with default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }
    
    /**
     * Constructor that allows specifying a custom board size.
     * 
     * @param boardSize The size of the game board (boardSize x boardSize).
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
    }
    
    /**
     * Validates if a move at the specified position is valid according to game rules.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param board The current game board state.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col, char[][] board) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != '\0') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param row The last move row position.
     * @param col The last move column position.
     * @param player The player who made the last move ('X' or 'O').
     * @param board The current game board state.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char player, char[][] board) {
        // Check all four directions: horizontal, vertical, diagonal up, diagonal down
        return checkDirection(row, col, player, board, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, board, 1, 0) ||   // Vertical
               checkDirection(row, col, player, board, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, player, board, 1, -1);    // Diagonal down-left
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row Starting row position.
     * @param col Starting column position.
     * @param player The player to check for.
     * @param board The game board.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return true if a winning sequence is found in the specified direction.
     */
    private boolean checkDirection(int row, int col, char player, char[][] board, 
                                   int deltaRow, int deltaCol) {
        int count = 1; // Count includes the current position
        
        // Check in positive direction
        count += countInDirection(row, col, player, board, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, board, -deltaRow, -deltaCol);
        
        return count >= WINNING_SEQUENCE;
    }
    
    /**
     * Helper method to count consecutive pieces in one direction.
     * 
     * @param row Starting row position.
     * @param col Starting column position.
     * @param player The player to check for.
     * @param board The game board.
     * @param deltaRow Row increment for direction checking.
     * @param deltaCol Column increment for direction checking.
     * @return Number of consecutive pieces in the specified direction.
     */
    private int countInDirection(int row, int col, char player, char[][] board,
                                 int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < boardSize && c >= 0 && c < boardSize) {
            if (board[r][c] == player) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }
}