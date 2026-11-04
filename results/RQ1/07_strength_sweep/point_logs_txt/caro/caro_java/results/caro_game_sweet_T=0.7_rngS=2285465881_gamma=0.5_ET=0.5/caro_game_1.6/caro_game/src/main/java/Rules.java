/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical checks needed to validate moves and determine win states.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;
    
    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Each cell is initialized with a space character to represent an empty position.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid according to the game rules.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position to check.
     * @param col The column index of the position to check.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five consecutive marks in a row, column, or diagonal.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < boardSize; i++) {
            if (checkConsecutiveMarks(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < boardSize; j++) {
            if (checkConsecutiveMarks(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonals
        // Main diagonal (top-left to bottom-right)
        if (checkConsecutiveMarks(0, 0, 1, 1, playerSymbol)) {
            return true;
        }
        
        // Anti-diagonal (top-right to bottom-left)
        if (checkConsecutiveMarks(0, boardSize - 1, 1, -1, playerSymbol)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places a mark on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the mark should be placed.
     * @param col The column index where the mark should be placed.
     * @param playerSymbol The symbol to place on the board.
     */
    public void placeMark(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Helper method to check for consecutive marks in a specific direction.
     * This method checks whether there are five consecutive marks of the specified symbol
     * starting from the given position and moving in the specified direction.
     *
     * @param startRow The starting row index.
     * @param startCol The starting column index.
     * @param deltaRow The row increment for each step in the direction.
     * @param deltaCol The column increment for each step in the direction.
     * @param playerSymbol The symbol to look for.
     * @return true if there are five consecutive marks, false otherwise.
     */
    private boolean checkConsecutiveMarks(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        // Traverse in the specified direction
        while (row >= 0 && row < boardSize && col >= 0 && col < boardSize) {
            if (board[row][col] == playerSymbol) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
}