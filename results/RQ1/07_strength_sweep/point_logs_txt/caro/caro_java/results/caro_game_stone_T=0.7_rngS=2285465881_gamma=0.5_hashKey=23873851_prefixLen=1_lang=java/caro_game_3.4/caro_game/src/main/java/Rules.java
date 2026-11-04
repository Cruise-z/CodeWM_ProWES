/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** The current size of the game board. */
    private final int boardSize;

    /**
     * Constructor initializes the rules with a default-sized board.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }

    /**
     * Constructor initializes the rules with a specified board size.
     * 
     * @param boardSize The size of the square game board.
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }

    /**
     * Initializes the game board with empty spaces.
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
     * 
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the move is valid, false otherwise.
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
        
        // Check if the player symbol is valid
        if (playerSymbol != 'X' && playerSymbol != 'O') {
            return false;
        }
        
        return true;
    }

    /**
     * Places a move on the board.
     * 
     * @param row The row index where the move is to be placed.
     * @param col The column index where the move is to be placed.
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     */
    public void placeMove(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
        }
    }

    /**
     * Checks if the specified player has won the game.
     * 
     * @param playerSymbol The symbol representing the player ('X' or 'O').
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i][j+1] == playerSymbol &&
                    board[i][j+2] == playerSymbol &&
                    board[i][j+3] == playerSymbol &&
                    board[i][j+4] == playerSymbol) {
                    return true;
                }
            }
        }

        // Check vertical lines
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j] == playerSymbol &&
                    board[i+2][j] == playerSymbol &&
                    board[i+3][j] == playerSymbol &&
                    board[i+4][j] == playerSymbol) {
                    return true;
                }
            }
        }

        // Check diagonal (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j+1] == playerSymbol &&
                    board[i+2][j+2] == playerSymbol &&
                    board[i+3][j+3] == playerSymbol &&
                    board[i+4][j+4] == playerSymbol) {
                    return true;
                }
            }
        }

        // Check diagonal (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 4; j < boardSize; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j-1] == playerSymbol &&
                    board[i+2][j-2] == playerSymbol &&
                    board[i+3][j-3] == playerSymbol &&
                    board[i+4][j-4] == playerSymbol) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Checks if the board is full (no more moves can be made).
     * 
     * @return true if the board is full, false otherwise.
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
     * Gets the current state of the board.
     * 
     * @return A 2D char array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }

    /**
     * Gets the size of the board.
     * 
     * @return The size of the square board.
     */
    public int getBoardSize() {
        return boardSize;
    }
}