/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;

    /**
     * Default constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move is valid according to Caro game rules.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Check if the player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }

    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive symbols in a row, column, or diagonal.
     *
     * @param row The row coordinate of the last move
     * @param col The column coordinate of the last move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal
        if (checkDirection(row, col, 0, 1, playerSymbol)) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(row, col, 1, 0, playerSymbol)) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, playerSymbol)) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, playerSymbol)) {
            return true;
        }
        
        return false;
    }

    /**
     * Helper method to check for winning condition in a specific direction.
     *
     * @param row Starting row
     * @param col Starting column
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerSymbol The symbol representing the player
     * @return true if five consecutive symbols are found in the specified direction
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 1; // Count the current piece
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol, playerSymbol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol, playerSymbol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param row Starting row
     * @param col Starting column
     * @param deltaRow Row increment for direction checking
     * @param deltaCol Column increment for direction checking
     * @param playerSymbol The symbol representing the player
     * @return number of consecutive symbols in the specified direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == playerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param row The row coordinate
     * @param col The column coordinate
     * @param playerSymbol The symbol representing the player
     */
    public void placeSymbol(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }

    /**
     * Checks if the board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}