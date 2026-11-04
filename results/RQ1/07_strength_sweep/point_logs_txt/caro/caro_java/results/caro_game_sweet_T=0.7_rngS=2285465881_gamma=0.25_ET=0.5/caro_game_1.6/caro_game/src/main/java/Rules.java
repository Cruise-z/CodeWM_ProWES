/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (either 'X' or 'O'). */
    private char currentPlayer;
    
    /**
     * Constructs a new Rules instance with a default-sized game board.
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
     * Checks if a move at the specified position is valid.
     *
     * @param row The row index of the move
     * @param col The column index of the move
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
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        switchPlayer();
        return true;
    }
    
    /**
     * Switches the current player to the other player.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    /**
     * Checks for a winning condition in rows.
     *
     * @return true if a player has won in any row, false otherwise
     */
    private boolean checkRows() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkConsecutiveInLine(board[i])) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning condition in columns.
     *
     * @return true if a player has won in any column, false otherwise
     */
    private boolean checkColumns() {
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            char[] column = new char[DEFAULT_BOARD_SIZE];
            for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
                column[i] = board[i][j];
            }
            if (checkConsecutiveInLine(column)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning condition in diagonals.
     *
     * @return true if a player has won in any diagonal, false otherwise
     */
    private boolean checkDiagonals() {
        // Check main diagonals
        for (int offset = -(DEFAULT_BOARD_SIZE - 1); offset <= DEFAULT_BOARD_SIZE - 1; offset++) {
            char[] diagonal = new char[Math.max(0, Math.min(DEFAULT_BOARD_SIZE, DEFAULT_BOARD_SIZE - Math.abs(offset)))];
            int index = 0;
            
            for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
                int j = i + offset;
                if (j >= 0 && j < DEFAULT_BOARD_SIZE) {
                    diagonal[index++] = board[i][j];
                }
            }
            
            if (checkConsecutiveInLine(diagonal)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Helper method to check if there are 5 consecutive identical symbols in a line.
     *
     * @param line The line to check
     * @return true if there are 5 consecutive identical symbols, false otherwise
     */
    private boolean checkConsecutiveInLine(char[] line) {
        if (line.length < 5) {
            return false;
        }
        
        char lastSymbol = ' ';
        int count = 0;
        
        for (char c : line) {
            if (c != ' ') {
                if (c == lastSymbol) {
                    count++;
                    if (count >= 5) {
                        return true;
                    }
                } else {
                    lastSymbol = c;
                    count = 1;
                }
            } else {
                lastSymbol = ' ';
                count = 0;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return The current player symbol ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row The row index
     * @param col The column index
     * @return The character at the specified position (' ', 'X', or 'O')
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}