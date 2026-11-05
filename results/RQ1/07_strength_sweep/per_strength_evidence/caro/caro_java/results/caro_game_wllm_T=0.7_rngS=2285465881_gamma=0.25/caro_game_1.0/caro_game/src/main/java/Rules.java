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
     * A move is valid if it's within the board boundaries and the cell is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     *
     * @param row The row index where the mark should be placed.
     * @param col The column index where the mark should be placed.
     * @param mark The player's mark ('X' or 'O').
     * @return true if the mark was successfully placed, false otherwise.
     */
    public boolean placeMark(int row, int col, char mark) {
        if (isValidMove(row, col)) {
            board[row][col] = mark;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if a player has won the game by getting five consecutive marks in a row,
     * column, or diagonal.
     *
     * @return true if a player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (checkConsecutiveMarks(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (checkConsecutiveMarks(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonals
        // Main diagonals
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            if (checkConsecutiveMarks(i, 0, 1, 1)) {
                return true;
            }
            if (checkConsecutiveMarks(i, BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        
        // Secondary diagonals
        for (int j = 0; j <= BOARD_SIZE - 5; j++) {
            if (checkConsecutiveMarks(0, j, 1, 1)) {
                return true;
            }
            if (checkConsecutiveMarks(0, BOARD_SIZE - 1 - j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for five consecutive marks in a given direction.
     *
     * @param startRow Starting row index.
     * @param startCol Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return true if five consecutive marks are found, false otherwise.
     */
    private boolean checkConsecutiveMarks(int startRow, int startCol, int deltaRow, int deltaCol) {
        char lastMark = ' ';
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
            char currentMark = board[row][col];
            
            if (currentMark != ' ') {
                if (currentMark == lastMark) {
                    count++;
                    if (count == 5) {
                        return true;
                    }
                } else {
                    lastMark = currentMark;
                    count = 1;
                }
            } else {
                lastMark = ' ';
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
}