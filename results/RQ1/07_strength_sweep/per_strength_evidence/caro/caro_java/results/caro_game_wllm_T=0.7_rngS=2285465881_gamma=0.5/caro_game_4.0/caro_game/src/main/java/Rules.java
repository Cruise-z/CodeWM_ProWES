/**
 * Rules class implements the core game rules for the Caro game.
 * This class contains methods to validate moves and check win conditions.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Board representation - 2D array to store game state. */
    private char[][] board;
    
    /** Current board size. */
    private int boardSize;

    /**
     * Constructs a new Rules instance with a default board size.
     */
    public Rules() {
        this.boardSize = DEFAULT_BOARD_SIZE;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }

    /**
     * Constructs a new Rules instance with a specified board size.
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
     * Empty cells are represented by a space character.
     */
    private void initializeBoard() {
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move is valid according to the Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The position is currently empty
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Makes a move on the board.
     * This method assumes the move has already been validated.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }

    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            if (checkLineForWin(i, 0, 0, 1, playerSymbol)) {
                return true;
            }
        }

        // Check vertical lines
        for (int j = 0; j < boardSize; j++) {
            if (checkLineForWin(0, j, 1, 0, playerSymbol)) {
                return true;
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLineForWin(i, 0, 1, 1, playerSymbol)) {
                return true;
            }
        }
        for (int j = 0; j <= boardSize - 5; j++) {
            if (checkLineForWin(0, j, 1, 1, playerSymbol)) {
                return true;
            }
        }

        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLineForWin(i, boardSize - 1, 1, -1, playerSymbol)) {
                return true;
            }
        }
        for (int j = 4; j < boardSize; j++) {
            if (checkLineForWin(0, j, 1, -1, playerSymbol)) {
                return true;
            }
        }

        return false;
    }

    /**
     * Helper method to check if a line (horizontal, vertical, or diagonal) 
     * contains five consecutive matching symbols.
     *
     * @param startRow the starting row index of the line
     * @param startCol the starting column index of the line
     * @param deltaRow the row increment for each step in the line
     * @param deltaCol the column increment for each step in the line
     * @param playerSymbol the symbol to check for
     * @return true if the line contains five consecutive matching symbols, false otherwise
     */
    private boolean checkLineForWin(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        for (int i = 0; i < 5; i++) {
            int row = startRow + i * deltaRow;
            int col = startCol + i * deltaCol;
            
            // Check if we're still within the board bounds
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
     * Checks if the game board is completely filled with no more moves possible.
     * This indicates a draw condition.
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
     * This method returns a deep copy of the board to prevent external modification.
     *
     * @return a 2D array representing the current board state
     */
    public char[][] getBoardState() {
        char[][] boardCopy = new char[boardSize][boardSize];
        for (int i = 0; i < boardSize; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, boardSize);
        }
        return boardCopy;
    }

    /**
     * Clears the game board, resetting all positions to empty.
     */
    public void clearBoard() {
        initializeBoard();
    }
}