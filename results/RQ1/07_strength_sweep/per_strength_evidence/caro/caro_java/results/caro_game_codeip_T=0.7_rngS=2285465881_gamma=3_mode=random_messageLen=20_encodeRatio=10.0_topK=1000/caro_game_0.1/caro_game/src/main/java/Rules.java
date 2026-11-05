/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /** The current player's symbol (used for win condition checking). */
    private char currentPlayerSymbol;

    /**
     * Constructor initializes the game board with empty cells.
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
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     *
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the move is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param row The row index of the last move.
     * @param col The column index of the last move.
     * @param symbol The symbol of the current player.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(int row, int col, char symbol) {
        // Store the current symbol for win checking
        currentPlayerSymbol = symbol;
        
        // Check all four directions: horizontal, vertical, diagonal down-right,
        // and diagonal down-left
        return checkDirection(row, col, 0, 1) ||   // Horizontal
               checkDirection(row, col, 1, 0) ||   // Vertical
               checkDirection(row, col, 1, 1) ||   // Diagonal down-right
               checkDirection(row, col, 1, -1);    // Diagonal down-left
    }

    /**
     * Helper method to check for a winning sequence in a given direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return true if a winning sequence is found, false otherwise.
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 1; // Count the last move
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param row Starting row index.
     * @param col Starting column index.
     * @param deltaRow Row increment per step.
     * @param deltaCol Column increment per step.
     * @return Number of consecutive symbols in the specified direction.
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE) {
            if (board[r][c] == currentPlayerSymbol) {
                count++;
                r += deltaRow;
                c += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
    }

    /**
     * Places a symbol on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row The row index where the symbol should be placed.
     * @param col The column index where the symbol should be placed.
     * @param symbol The symbol to place on the board.
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    /**
     * Gets the current state of the board.
     *
     * @return A copy of the board as a 2D character array.
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[BOARD_SIZE][BOARD_SIZE];
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
        }
        return boardCopy;
    }
}