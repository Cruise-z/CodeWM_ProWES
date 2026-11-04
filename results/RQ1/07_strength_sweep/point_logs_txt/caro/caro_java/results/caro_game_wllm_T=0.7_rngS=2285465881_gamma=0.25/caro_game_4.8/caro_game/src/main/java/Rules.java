/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructs a new Rules instance with an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Empty cells are represented by a space character.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is not already occupied
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Makes a move on the game board at the specified position.
     * This updates the board state with the player's symbol.
     *
     * @param row The row index where the move is made
     * @param col The column index where the move is made
     * @param symbol The symbol of the player making the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param symbol The symbol of the player to check for a win
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkDirection(i, j, 0, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (checkDirection(i, j, 1, 0, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (checkDirection(i, j, 1, 1, symbol)) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (checkDirection(i, j, 1, -1, symbol)) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @param symbol The symbol to check for
     * @return true if a sequence of 5 matching symbols is found in this direction
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if current position is within bounds
            if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
                return false;
            }
            
            // Check if current cell matches the symbol
            if (board[row][col] != symbol) {
                return false;
            }
        }
        
        return true;
    }
    
    /**
     * Checks if the game board is completely filled (draw condition).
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
    
    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}