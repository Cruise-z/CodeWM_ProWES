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
     * A move is valid if:
     * 1. The coordinates are within the board boundaries
     * 2. The cell at the specified position is empty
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
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }

    /**
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move has been validated.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     */
    public void placeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by placing five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @param row the row coordinate of the last move
     * @param col the column coordinate of the last move
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char playerSymbol) {
        // Check horizontal
        if (checkDirection(row, col, 0, 1, playerSymbol) >= 5) {
            return true;
        }
        
        // Check vertical
        if (checkDirection(row, col, 1, 0, playerSymbol) >= 5) {
            return true;
        }
        
        // Check diagonal (top-left to bottom-right)
        if (checkDirection(row, col, 1, 1, playerSymbol) >= 5) {
            return true;
        }
        
        // Check diagonal (top-right to bottom-left)
        if (checkDirection(row, col, 1, -1, playerSymbol) >= 5) {
            return true;
        }
        
        return false;
    }

    /**
     * Helper method to count consecutive symbols in a given direction.
     *
     * @param startRow the starting row position
     * @param startCol the starting column position
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @param playerSymbol the symbol to count
     * @return the number of consecutive symbols in the specified direction
     */
    private int checkDirection(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 1; // Count the initial position
        
        // Count in the positive direction
        count += countInDirection(startRow, startCol, deltaRow, deltaCol, playerSymbol);
        
        // Count in the negative direction
        count += countInDirection(startRow, startCol, -deltaRow, -deltaCol, playerSymbol);
        
        return count;
    }

    /**
     * Helper method to count consecutive symbols in one direction.
     *
     * @param startRow the starting row position
     * @param startCol the starting column position
     * @param deltaRow the row increment for each step
     * @param deltaCol the column increment for each step
     * @param playerSymbol the symbol to count
     * @return the number of consecutive symbols in the specified direction
     */
    private int countInDirection(int startRow, int startCol, int deltaRow, int deltaCol, char playerSymbol) {
        int count = 0;
        int row = startRow + deltaRow;
        int col = startCol + deltaCol;
        
        while (row >= 0 && row < boardSize && col >= 0 && col < boardSize) {
            if (board[row][col] == playerSymbol) {
                count++;
                row += deltaRow;
                col += deltaCol;
            } else {
                break;
            }
        }
        
        return count;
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