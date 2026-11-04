/**
 * Rules class defines the core rules of the Caro game.
 * It handles validation of moves and checking for win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** The current size of the game board. */
    private final int boardSize;
    
    /**
     * Constructs a new Rules instance with a default-sized game board.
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
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Records a move on the game board.
     * 
     * @param row The row index of the move
     * @param col The column index of the move
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the move was successfully recorded, false otherwise
     */
    public boolean recordMove(int row, int col, char playerSymbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = playerSymbol;
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row,
     * either horizontally, vertically, or diagonally.
     * 
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            if (checkLine(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < boardSize; j++) {
            if (checkLine(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, 0, 1, 1, playerSymbol)) {
                return true;
            }
        }
        
        for (int j = 0; j <= boardSize - 5; j++) {
            if (checkLine(0, j, 1, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, boardSize - 1, 1, -1, playerSymbol)) {
                return true;
            }
        }
        
        for (int j = 4; j < boardSize; j++) {
            if (checkLine(0, j, 1, -1, playerSymbol)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Helper method to check for a winning line in a specific direction.
     * 
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @param playerSymbol The symbol representing the player ('X' or 'O')
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if current position is within board boundaries
            if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
                return false;
            }
            
            // Check if the current cell matches the player symbol
            if (board[row][col] != playerSymbol) {
                return false;
            }
        }
        return true;
    }
    
    /**
     * Checks if the game board is full (no empty cells left).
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
    
    /**
     * Gets the current state of the game board.
     * 
     * @return A 2D array representing the current game board state
     */
    public char[][] getBoard() {
        return board;
    }
}