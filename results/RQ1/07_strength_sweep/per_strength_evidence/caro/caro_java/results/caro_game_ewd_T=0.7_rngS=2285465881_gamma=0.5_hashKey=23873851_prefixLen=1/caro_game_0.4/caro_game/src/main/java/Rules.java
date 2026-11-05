/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representing the game state. */
    private final char[][] board;
    
    /** Current board size. */
    private final int boardSize;

    /**
     * Constructs a new Rules instance with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }
    
    /**
     * Constructs a new Rules instance with a specified board size.
     *
     * @param boardSize The size of the square game board
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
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
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if a player has won the game.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @param row The row index of the last move
     * @param col The column index of the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol, int row, int col) {
        // Check horizontal, vertical, and both diagonal directions
        return checkDirection(playerSymbol, row, col, 0, 1) ||   // Horizontal
               checkDirection(playerSymbol, row, col, 1, 0) ||   // Vertical
               checkDirection(playerSymbol, row, col, 1, 1) ||   // Diagonal \
               checkDirection(playerSymbol, row, col, 1, -1);    // Diagonal /
    }

    /**
     * Helper method to check for winning condition in a specific direction.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for checking consecutive symbols
     * @param deltaCol The column increment for checking consecutive symbols
     * @return true if there are 5 consecutive symbols in the specified direction, false otherwise
     */
    private boolean checkDirection(char playerSymbol, int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the current cell
        
        // Check in positive direction
        count += countConsecutive(playerSymbol, row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countConsecutive(playerSymbol, row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @param row The starting row index
     * @param col The starting column index
     * @param deltaRow The row increment for checking consecutive symbols
     * @param deltaCol The column increment for checking consecutive symbols
     * @return The number of consecutive symbols found in the specified direction
     */
    private int countConsecutive(char playerSymbol, int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int currentRow = row + deltaRow;
        int currentCol = col + deltaCol;
        
        while (currentRow >= 0 && currentRow < boardSize && 
               currentCol >= 0 && currentCol < boardSize &&
               board[currentRow][currentCol] == playerSymbol) {
            count++;
            currentRow += deltaRow;
            currentCol += deltaCol;
        }
        
        return count;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     *
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @param row The row index where the symbol should be placed
     * @param col The column index where the symbol should be placed
     * @return true if the symbol was successfully placed, false otherwise
     */
    public boolean placeSymbol(char playerSymbol, int row, int col) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Checks if the board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}