/**
 * Rules class defines the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representing the game state. */
    private final char[][] board;
    
    /** Current player symbol. */
    private char currentPlayerSymbol;

    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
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
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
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
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayerSymbol;
        // Switch player symbol for next turn
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
        return true;
    }

    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise.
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
     * Helper method to check if there's a winning line starting from (row, col)
     * in the direction specified by (deltaRow, deltaCol).
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return true if a winning line is found, false otherwise.
     */
    private boolean checkLine(int row, int col, int deltaRow, int deltaCol) {
        char symbol = board[row][col];
        if (symbol == ' ') {
            return false;
        }

        int count = 1;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;

        // Count consecutive symbols in positive direction
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE &&
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }

        // Reset to starting position and count in negative direction
        currentRow = row - deltaRow;
        currentCol = col - deltaCol;
        while (currentRow >= 0 && currentRow < DEFAULT_BOARD_SIZE &&
               currentCol >= 0 && currentCol < DEFAULT_BOARD_SIZE &&
               board[currentRow][currentCol] == symbol) {
            count++;
            currentRow -= deltaRow;
            currentCol -= deltaCol;
        }

        // A win occurs when there are 5 or more consecutive symbols
        return count >= 5;
    }

    /**
     * Gets the current player symbol.
     *
     * @return The symbol ('X' or 'O') of the current player.
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }

    /**
     * Gets the character at a specific position on the board.
     *
     * @param row The row index.
     * @param col The column index.
     * @return The character at the specified position (' ', 'X', or 'O').
     */
    public char getCell(int row, int col) {
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return ' ';
        }
        return board[row][col];
    }
}