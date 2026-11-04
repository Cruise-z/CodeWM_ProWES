/**
 * Rules class implements the core game rules for the Caro game.
 * This class contains methods to validate moves and check win conditions.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** The current board size. */
    private int boardSize;

    /**
     * Constructs a new Rules instance with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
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
     * Empty cells are represented by a space character ' '.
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
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col, char playerSymbol) {
        // Check if coordinates are within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the position is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        // Additional rule checks can be added here if needed
        // For example, checking for adjacent pieces or other constraints
        
        return true;
    }

    /**
     * Checks if a player has won the game.
     * A player wins by getting five consecutive symbols in a row, column, or diagonal.
     *
     * @param row the row coordinate of the last move
     * @param col the column coordinate of the last move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check all four directions: horizontal, vertical, diagonal (top-left to bottom-right),
        // and diagonal (bottom-left to top-right)
        return checkDirection(row, col, playerSymbol, 0, 1) ||   // Horizontal
               checkDirection(row, col, playerSymbol, 1, 0) ||   // Vertical
               checkDirection(row, col, playerSymbol, 1, 1) ||   // Diagonal \
               checkDirection(row, col, playerSymbol, 1, -1);    // Diagonal /
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row the starting row coordinate
     * @param col the starting column coordinate
     * @param playerSymbol the symbol representing the player
     * @param deltaRow the row increment for each step in the direction
     * @param deltaCol the column increment for each step in the direction
     * @return true if a winning sequence is found in the specified direction, false otherwise
     */
    private boolean checkDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 1; // Count the current piece
        
        // Check in the positive direction
        count += countInDirection(row, col, playerSymbol, deltaRow, deltaCol);
        
        // Check in the negative direction
        count += countInDirection(row, col, playerSymbol, -deltaRow, -deltaCol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive pieces in one direction.
     *
     * @param row the starting row coordinate
     * @param col the starting column coordinate
     * @param playerSymbol the symbol representing the player
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @return the number of consecutive pieces in the specified direction
     */
    private int countInDirection(int row, int col, char playerSymbol, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < boardSize && c >= 0 && c < boardSize) {
            if (board[r][c] == playerSymbol) {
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
     * Updates the game board with a player's move.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param playerSymbol the symbol representing the player
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean updateBoard(int row, int col, char playerSymbol) {
        if (isValidMove(row, col, playerSymbol)) {
            board[row][col] = playerSymbol;
            return true;
        }
        return false;
    }

    /**
     * Gets the current state of the game board.
     *
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }

    /**
     * Gets the size of the game board.
     *
     * @return the board size
     */
    public int getBoardSize() {
        return boardSize;
    }
}