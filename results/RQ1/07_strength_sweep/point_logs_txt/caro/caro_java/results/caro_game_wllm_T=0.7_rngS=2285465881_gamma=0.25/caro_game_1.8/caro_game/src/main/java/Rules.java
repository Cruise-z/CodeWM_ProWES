/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. */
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
     * A move is valid if the position is within the board boundaries
     * and the cell at that position is empty.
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
     * Records a move on the game board.
     * This method assumes the move is already validated.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row,
     * either horizontally, vertically, or diagonally.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i][j+1] == playerSymbol && 
                    board[i][j+2] == playerSymbol && 
                    board[i][j+3] == playerSymbol && 
                    board[i][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j] == playerSymbol && 
                    board[i+2][j] == playerSymbol && 
                    board[i+3][j] == playerSymbol && 
                    board[i+4][j] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j+1] == playerSymbol && 
                    board[i+2][j+2] == playerSymbol && 
                    board[i+3][j+3] == playerSymbol && 
                    board[i+4][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j-1] == playerSymbol && 
                    board[i+2][j-2] == playerSymbol && 
                    board[i+3][j-3] == playerSymbol && 
                    board[i+4][j-4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise.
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