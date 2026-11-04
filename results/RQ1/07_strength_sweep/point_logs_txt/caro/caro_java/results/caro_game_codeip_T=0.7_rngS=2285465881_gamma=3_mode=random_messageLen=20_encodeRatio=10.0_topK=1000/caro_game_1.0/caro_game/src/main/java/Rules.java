/**
 * Rules class encapsulates the game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    /** The game board represented as a 2D array. */
    private static final int BOARD_SIZE = 3;
    private final char[][] board = new char[BOARD_SIZE][BOARD_SIZE];

    /**
     * Constructor initializes the game board with empty spaces.
     */
    public Rules() {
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
     * Checks if a move at the specified position is valid.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Places a player's symbol at the specified position on the board.
     *
     * @param row The row index where the symbol should be placed
     * @param col The column index where the symbol should be placed
     * @param symbol The symbol ('X' or 'O') to place on the board
     * @return true if the move was successful, false otherwise
     */
    public boolean makeMove(int row, int col, char symbol) {
        if (isValidMove(row, col)) {
            board[row][col] = symbol;
            return true;
        }
        return false;
    }

    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] != ' ' && 
                board[i][0] == board[i][1] && 
                board[i][1] == board[i][2]) {
                return true;
            }
        }

        // Check columns
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[0][i] != ' ' && 
                board[0][i] == board[1][i] && 
                board[1][i] == board[2][i]) {
                return true;
            }
        }

        // Check diagonals
        if (board[0][0] != ' ' && 
            board[0][0] == board[1][1] && 
            board[1][1] == board[2][2]) {
            return true;
        }

        if (board[0][2] != ' ' && 
            board[0][2] == board[1][1] && 
            board[1][1] == board[2][0]) {
            return true;
        }

        return false;
    }

    /**
     * Checks if the game board is full.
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
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current game board state
     */
    public char[][] getBoard() {
        return board;
    }
}