/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The winning length required to win the game (default 5). */
    private static final int WINNING_LENGTH = 5;

    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }

    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates if a move is allowed at the specified position.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the specified player has won the game.
     *
     * @param player The player to check for a win condition.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(Player player) {
        char symbol = player.getSymbol();
        
        // Check all possible directions for a winning sequence
        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] == symbol) {
                    // Check horizontal
                    if (checkDirection(row, col, 0, 1, symbol)) {
                        return true;
                    }
                    // Check vertical
                    if (checkDirection(row, col, 1, 0, symbol)) {
                        return true;
                    }
                    // Check diagonal (top-left to bottom-right)
                    if (checkDirection(row, col, 1, 1, symbol)) {
                        return true;
                    }
                    // Check diagonal (top-right to bottom-left)
                    if (checkDirection(row, col, 1, -1, symbol)) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @param symbol The player's symbol to check for.
     * @return true if a winning sequence is found in this direction, false otherwise.
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Count consecutive symbols in the given direction
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && board[row][col] == symbol) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        return count >= WINNING_LENGTH;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param player The player making the move.
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     * @return true if the symbol was successfully placed, false otherwise.
     */
    public boolean placeSymbol(Player player, int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = player.getSymbol();
        return true;
    }

    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current game board state.
     */
    public char[][] getBoard() {
        return board;
    }
}