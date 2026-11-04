/**
 * Rules class implements the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;
    
    /**
     * Default constructor for Rules.
     * Initializes the game board with default size.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }
    
    /**
     * Constructor for Rules with custom board size.
     *
     * @param boardSize the size of the game board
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
     * Checks if a move is valid according to the game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // In a real implementation, additional validation could be added here
        // such as checking if the move follows any special rules
        
        return true;
    }
    
    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < boardSize; i++) {
            if (checkLine(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < boardSize; j++) {
            if (checkLine(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }
        
        // Check diagonals
        if (checkLine(0, 0, 1, 1, playerSymbol) || 
            checkLine(0, boardSize - 1, 1, -1, playerSymbol)) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Helper method to check if there's a winning line in a particular direction.
     *
     * @param startRow the starting row index
     * @param startCol the starting column index
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if there's a line of 5 consecutive symbols, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < boardSize && col >= 0 && col < boardSize) {
            if (board[row][col] == playerSymbol) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }
    
    /**
     * Updates the game board with a player's move.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return a 2D array representing the current game board
     */
    public char[][] getBoard() {
        return board;
    }
    
    /**
     * Checks if the game board is full (no more moves possible).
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