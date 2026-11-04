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
    private char currentPlayerSymbol;
    
    /**
     * Constructs a new Rules instance with a default-sized board.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the current player.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayerSymbol;
        switchPlayer();
        return true;
    }
    
    /**
     * Switches the current player symbol between 'X' and 'O'.
     */
    private void switchPlayer() {
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        return checkRows() || checkColumns() || checkDiagonals();
    }
    
    /**
     * Checks for a winning condition in rows.
     * 
     * @return true if a player has won in any row, false otherwise.
     */
    private boolean checkRows() {
        for (int i = 0; i < board.length; i++) {
            if (checkConsecutiveInLine(board[i])) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks for a winning condition in columns.
     * 
     * @return true if a player has won in any column, false otherwise.
     */
    private boolean checkColumns() {
        for (int j = 0; j < board[0].length; j++) {
            char[] column = new char[board.length];
            for (int i = 0; i < board.length; i++) {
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
     * @return true if a player has won in any diagonal, false otherwise.
     */
    private boolean checkDiagonals() {
        // Check main diagonals
        if (checkMainDiagonal()) {
            return true;
        }
        
        // Check anti-diagonals
        return checkAntiDiagonal();
    }
    
    /**
     * Checks for a winning condition in the main diagonal.
     * 
     * @return true if a player has won in the main diagonal, false otherwise.
     */
    private boolean checkMainDiagonal() {
        char[] diagonal = new char[Math.min(board.length, board[0].length)];
        for (int i = 0; i < diagonal.length; i++) {
            diagonal[i] = board[i][i];
        }
        return checkConsecutiveInLine(diagonal);
    }
    
    /**
     * Checks for a winning condition in the anti-diagonal.
     * 
     * @return true if a player has won in the anti-diagonal, false otherwise.
     */
    private boolean checkAntiDiagonal() {
        char[] antiDiagonal = new char[Math.min(board.length, board[0].length)];
        for (int i = 0; i < antiDiagonal.length; i++) {
            antiDiagonal[i] = board[i][board[0].length - 1 - i];
        }
        return checkConsecutiveInLine(antiDiagonal);
    }
    
    /**
     * Checks if there are five consecutive symbols in a line.
     * 
     * @param line An array representing a line on the board.
     * @return true if there are five consecutive symbols, false otherwise.
     */
    private boolean checkConsecutiveInLine(char[] line) {
        if (line.length < 5) {
            return false;
        }
        
        char lastSymbol = ' ';
        int count = 0;
        
        for (char c : line) {
            if (c == ' ') {
                lastSymbol = ' ';
                count = 0;
            } else if (c == lastSymbol) {
                count++;
                if (count >= 5) {
                    return true;
                }
            } else {
                lastSymbol = c;
                count = 1;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the current player symbol.
     * 
     * @return The current player symbol ('X' or 'O').
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }
    
    /**
     * Gets the game board.
     * 
     * @return A 2D array representing the current game board state.
     */
    public char[][] getBoard() {
        return board;
    }
}