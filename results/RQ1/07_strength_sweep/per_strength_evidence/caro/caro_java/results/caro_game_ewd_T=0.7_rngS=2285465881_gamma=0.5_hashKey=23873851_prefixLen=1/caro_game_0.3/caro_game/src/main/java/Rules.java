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
     * Checks if a move at the specified coordinates is valid.
     * A move is valid if:
     * 1. Coordinates are within the board boundaries
     * 2. The position is empty
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Updates the game board with a player's move.
     * This method assumes the move has already been validated.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @param playerNumber The player number (1 or 2) making the move
     */
    public void makeMove(int row, int col, int playerNumber) {
        char mark = (playerNumber == 1) ? 'X' : 'O';
        board[row][col] = mark;
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there is a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            if (checkLine(i, 0, 1, 1)) {
                return true;
            }
        }
        for (int j = 0; j <= BOARD_SIZE - 5; j++) {
            if (checkLine(0, j, 1, 1)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            if (checkLine(i, BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        for (int j = 4; j < BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are five consecutive marks in a given direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment per step
     * @param deltaCol Column increment per step
     * @return true if five consecutive marks are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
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