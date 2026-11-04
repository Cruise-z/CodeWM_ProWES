/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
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
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's symbol at the specified position on the board.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param symbol The symbol ('X' or 'O') to place on the board.
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param symbol The symbol ('X' or 'O') of the player to check for victory.
     * @return true if the player has won, false otherwise.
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
}