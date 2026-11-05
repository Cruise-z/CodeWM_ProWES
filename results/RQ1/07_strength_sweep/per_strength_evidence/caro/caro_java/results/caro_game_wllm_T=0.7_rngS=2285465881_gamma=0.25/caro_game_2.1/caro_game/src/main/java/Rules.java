/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array of characters. */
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
     * Checks if a move at the specified position is valid.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The position is currently empty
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
     * Makes a move on the board at the specified position with the given player symbol.
     * This method assumes the move is valid (checked by isValidMove).
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @param symbol The symbol ('X' or 'O') of the player making the move
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param symbol The symbol ('X' or 'O') of the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == symbol && 
                    board[i][j+1] == symbol && 
                    board[i][j+2] == symbol && 
                    board[i][j+3] == symbol && 
                    board[i][j+4] == symbol) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == symbol && 
                    board[i+1][j] == symbol && 
                    board[i+2][j] == symbol && 
                    board[i+3][j] == symbol && 
                    board[i+4][j] == symbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == symbol && 
                    board[i+1][j+1] == symbol && 
                    board[i+2][j+2] == symbol && 
                    board[i+3][j+3] == symbol && 
                    board[i+4][j+4] == symbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == symbol && 
                    board[i+1][j-1] == symbol && 
                    board[i+2][j-2] == symbol && 
                    board[i+3][j-3] == symbol && 
                    board[i+4][j-4] == symbol) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     * This indicates a draw if no player has won.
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
     * This is mainly for testing purposes.
     *
     * @return A copy of the game board
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}