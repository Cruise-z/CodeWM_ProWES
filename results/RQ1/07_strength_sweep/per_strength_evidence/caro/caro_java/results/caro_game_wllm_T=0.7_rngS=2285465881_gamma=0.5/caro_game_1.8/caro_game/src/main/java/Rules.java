/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical checks needed to validate moves and determine win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board. */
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
     * @param boardSize The size of the game board
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new char[boardSize][boardSize];
        initializeBoard();
    }

    /**
     * Initializes the game board with empty spaces.
     * Each cell is initialized to a space character to represent an empty position.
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
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row The row index of the position to check
     * @param col The column index of the position to check
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }

    /**
     * Places a player's symbol at the specified position on the board.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the symbol should be placed
     * @param col The column index where the symbol should be placed
     * @param symbol The symbol to place on the board
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @param symbol The symbol of the player to check for a win
     * @return true if the player with the specified symbol has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            if (checkLine(i, 0, 0, 1, symbol)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int j = 0; j < boardSize; j++) {
            if (checkLine(0, j, 1, 0, symbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, 0, 1, 1, symbol)) {
                return true;
            }
        }
        
        for (int j = 0; j <= boardSize - 5; j++) {
            if (checkLine(0, j, 1, 1, symbol)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            if (checkLine(i, boardSize - 1, 1, -1, symbol)) {
                return true;
            }
        }
        
        for (int j = 4; j < boardSize; j++) {
            if (checkLine(0, j, 1, -1, symbol)) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Helper method to check if there are five consecutive symbols in a specified direction.
     *
     * @param startRow The starting row index
     * @param startCol The starting column index
     * @param deltaRow The row increment for each step
     * @param deltaCol The column increment for each step
     * @param symbol The symbol to look for
     * @return true if five consecutive symbols are found in the specified direction, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol, char symbol) {
        int count = 0;
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < boardSize && col >= 0 && col < boardSize) {
            if (board[row][col] == symbol) {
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
     * Checks if the game board is full (no empty cells remaining).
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

    /**
     * Gets the size of the game board.
     *
     * @return The size of the game board
     */
    public int getBoardSize() {
        return boardSize;
    }
}