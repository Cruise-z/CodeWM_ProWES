/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (X or O). */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is valid according to Caro game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the current player.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        // Switch to the other player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkLine(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkLine(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonals
        if (checkLine(0, 0, 1, 1) || checkLine(0, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there's a winning line in a given direction.
     *
     * @param startRow starting row index
     * @param startCol starting column index
     * @param deltaRow row increment per step
     * @param deltaCol column increment per step
     * @return true if a winning line exists, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char player = board[startRow][startCol];
        if (player == ' ') {
            return false;
        }
        
        int count = 1;
        int row = startRow + deltaRow;
        int col = startCol + deltaCol;
        
        while (row >= 0 && row < DEFAULT_BOARD_SIZE && 
               col >= 0 && col < DEFAULT_BOARD_SIZE && 
               board[row][col] == player) {
            count++;
            row += deltaRow;
            col += deltaCol;
        }
        
        return count >= 5;
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return the current player symbol ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row the row index
     * @param col the column index
     * @return the character at the specified position (' ', 'X', or 'O')
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}