/**
 * Rules class implements the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /**
     * Default constructor for Rules.
     * Initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Each cell is initialized to a space character indicating an empty position.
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
     * @param row the row index of the position
     * @param col the column index of the position
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * Assumes the move is already validated.
     *
     * @param row the row index of the position
     * @param col the column index of the position
     * @param mark the player's mark ('X' or 'O')
     */
    public void placeMark(int row, int col, char mark) {
        board[row][col] = mark;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @param lastRow the row index of the last placed mark
     * @param lastCol the column index of the last placed mark
     * @param mark the player's mark ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int lastRow, int lastCol, char mark) {
        // Check horizontal win
        if (checkDirection(lastRow, lastCol, 0, 1, mark) >= 5) {
            return true;
        }
        
        // Check vertical win
        if (checkDirection(lastRow, lastCol, 1, 0, mark) >= 5) {
            return true;
        }
        
        // Check diagonal win (top-left to bottom-right)
        if (checkDirection(lastRow, lastCol, 1, 1, mark) >= 5) {
            return true;
        }
        
        // Check diagonal win (top-right to bottom-left)
        if (checkDirection(lastRow, lastCol, 1, -1, mark) >= 5) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check for a winning sequence in a specific direction.
     * Counts consecutive marks in the given direction from the starting position.
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row step for direction
     * @param deltaCol the column step for direction
     * @param mark the player's mark to count
     * @return the number of consecutive marks found in that direction
     */
    private int checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, char mark) {
        int count = 1; // Count the current position
        
        // Count in positive direction
        int row = startRow + deltaRow;
        int col = startCol + deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == mark) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        // Count in negative direction
        row = startRow - deltaRow;
        col = startCol - deltaCol;
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE && 
               board[row][col] == mark) {
            count++;
            row -= deltaRow;
            col -= deltaCol;
        }
        
        return count;
    }
    
    /**
     * Checks if the game board is full, indicating a draw.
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