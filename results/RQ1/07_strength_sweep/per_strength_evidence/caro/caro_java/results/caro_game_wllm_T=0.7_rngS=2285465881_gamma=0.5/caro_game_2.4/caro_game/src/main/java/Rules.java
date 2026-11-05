/**
 * Rules class implements the core game rules for the Caro game.
 * This class defines valid moves and win conditions.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (either 'X' or 'O'). */
    private char currentPlayer;

    /**
     * Constructs a new Rules instance with an empty board.
     * Initializes the game board with empty spaces.
     */
    public Rules() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
        currentPlayer = 'X';
        initializeBoard();
    }

    /**
     * Initializes the game board with empty spaces.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move at the given position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }

    /**
     * Places a move on the board for the current player.
     * This method assumes the move is already validated.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     */
    public void placeMove(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch player after placing a move
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five consecutive marks in a row,
     * column, or diagonal.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        return checkRows() || checkColumns() || checkDiagonals();
    }

    /**
     * Helper method to check for winning condition in rows.
     *
     * @return true if a winning sequence is found in any row, false otherwise
     */
    private boolean checkRows() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i][j+1] && 
                    board[i][j] == board[i][j+2] && 
                    board[i][j] == board[i][j+3] && 
                    board[i][j] == board[i][j+4]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check for winning condition in columns.
     *
     * @return true if a winning sequence is found in any column, false otherwise
     */
    private boolean checkColumns() {
        for (int j = 0; j < BOARD_SIZE; j++) {
            for (int i = 0; i <= BOARD_SIZE - 5; i++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j] && 
                    board[i][j] == board[i+2][j] && 
                    board[i][j] == board[i+3][j] && 
                    board[i][j] == board[i+4][j]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check for winning condition in diagonals.
     *
     * @return true if a winning sequence is found in any diagonal, false otherwise
     */
    private boolean checkDiagonals() {
        // Check main diagonals (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j+1] && 
                    board[i][j] == board[i+2][j+2] && 
                    board[i][j] == board[i+3][j+3] && 
                    board[i][j] == board[i+4][j+4]) {
                    return true;
                }
            }
        }
        
        // Check anti-diagonals (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j-1] && 
                    board[i][j] == board[i+2][j-2] && 
                    board[i][j] == board[i+3][j-3] && 
                    board[i][j] == board[i+4][j-4]) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks if the game board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Gets the current player symbol.
     *
     * @return the current player symbol ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets the character at a specific position on the board.
     *
     * @param row the row index
     * @param col the column index
     * @return the character at the specified position (' ', 'X', or 'O')
     */
    public char getCell(int row, int col) {
        return board[row][col];
    }
}