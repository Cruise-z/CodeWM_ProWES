/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It handles move validation and win condition checking.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current player symbol to check for winning conditions. */
    private char currentPlayerSymbol;

    /**
     * Default constructor for Rules.
     * Initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayerSymbol = ' ';
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move is valid according to Caro game rules.
     * A move is valid if:
     * 1. The coordinates are within the board boundaries.
     * 2. The cell at the specified position is empty.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five or more of their symbols in a row,
     * either horizontally, vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // In a real implementation, this would check all possible lines
        // For now, we'll just return false to indicate no win condition met
        // This method should be expanded with actual win checking logic
        return false;
    }

    /**
     * Sets the current player symbol for win condition checking.
     *
     * @param symbol the symbol of the current player
     */
    public void setCurrentPlayerSymbol(char symbol) {
        this.currentPlayerSymbol = symbol;
    }

    /**
     * Gets the current player symbol.
     *
     * @return the current player symbol
     */
    public char getCurrentPlayerSymbol() {
        return this.currentPlayerSymbol;
    }

    /**
     * Updates the game board with a player's move.
     *
     * @param row the row position of the move
     * @param col the column position of the move
     * @param symbol the symbol to place on the board
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMoveOnBoard(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = symbol;
        return true;
    }

    /**
     * Gets the current state of the game board.
     *
     * @return a copy of the current game board
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}