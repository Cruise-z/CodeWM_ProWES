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
     * Checks if a move is valid according to the game rules.
     * A move is valid if it is within the board boundaries and the cell is empty.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= boardSize || col < 0 || col >= boardSize) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row the row coordinate of the move
     * @param col the column coordinate of the move
     * @param playerMark the mark to place ('X' or 'O')
     */
    public void placeMark(int row, int col, char playerMark) {
        board[row][col] = playerMark;
    }

    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally, vertically, or diagonally.
     *
     * @param playerMark the mark of the player to check for victory
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerMark) {
        // Check horizontal lines
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (board[i][j] == playerMark &&
                    board[i][j+1] == playerMark &&
                    board[i][j+2] == playerMark &&
                    board[i][j+3] == playerMark &&
                    board[i][j+4] == playerMark) {
                    return true;
                }
            }
        }

        // Check vertical lines
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j] == playerMark &&
                    board[i+2][j] == playerMark &&
                    board[i+3][j] == playerMark &&
                    board[i+4][j] == playerMark) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 0; j <= boardSize - 5; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j+1] == playerMark &&
                    board[i+2][j+2] == playerMark &&
                    board[i+3][j+3] == playerMark &&
                    board[i+4][j+4] == playerMark) {
                    return true;
                }
            }
        }

        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= boardSize - 5; i++) {
            for (int j = 4; j < boardSize; j++) {
                if (board[i][j] == playerMark &&
                    board[i+1][j-1] == playerMark &&
                    board[i+2][j-2] == playerMark &&
                    board[i+3][j-3] == playerMark &&
                    board[i+4][j-4] == playerMark) {
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Checks if the game board is full (no empty cells remaining).
     * This indicates a draw if no player has won.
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