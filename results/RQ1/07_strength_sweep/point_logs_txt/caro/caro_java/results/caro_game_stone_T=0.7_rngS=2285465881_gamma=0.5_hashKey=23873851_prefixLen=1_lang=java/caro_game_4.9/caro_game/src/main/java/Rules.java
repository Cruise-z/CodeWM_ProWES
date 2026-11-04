/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** 
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries 
     * and the cell is currently empty.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the current game state satisfies the win condition.
     * A player wins by getting five or more consecutive stones in a row,
     * column, or diagonal.
     *
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            if (checkLine(i, 0, 1, 1)) {
                return true;
            }
        }
        for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
            if (checkLine(0, j, 1, 1)) {
                return true;
            }
        }
        
        // Check anti-diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            if (checkLine(i, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
        }
        for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive stones in a given direction.
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @return true if 5 consecutive stones are found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char lastStone = ' ';
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && 
               col >= 0 && col < DEFAULT_BOARD_SIZE) {
            
            char currentStone = board[row][col];
            
            if (currentStone != ' ') {
                if (currentStone == lastStone) {
                    count++;
                } else {
                    lastStone = currentStone;
                    count = 1;
                }
                
                if (count >= 5) {
                    return true;
                }
            } else {
                lastStone = ' ';
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Places a stone at the specified position on the board.
     * This method assumes the move has already been validated.
     *
     * @param row the row position to place the stone
     * @param col the column position to place the stone
     * @param stone the stone to place ('X' or 'O')
     */
    public void placeStone(int row, int col, char stone) {
        board[row][col] = stone;
    }
}