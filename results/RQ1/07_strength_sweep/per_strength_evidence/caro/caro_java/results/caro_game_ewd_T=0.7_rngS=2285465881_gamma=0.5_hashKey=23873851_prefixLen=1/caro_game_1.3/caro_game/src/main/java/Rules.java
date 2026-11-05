/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array. */
    private final int[][] board;
    
    /** Current board size. */
    private final int boardSize;

    /**
     * Constructor initializes the rules engine with a default board size.
     */
    public Rules() {
        this(DEFAULT_BOARD_SIZE);
    }

    /**
     * Constructor initializes the rules engine with a specified board size.
     *
     * @param boardSize the size of the game board (boardSize x boardSize)
     */
    public Rules(int boardSize) {
        this.boardSize = boardSize;
        this.board = new int[boardSize][boardSize];
        // Initialize board with 0 (empty cells)
        for (int i = 0; i < boardSize; i++) {
            for (int j = 0; j < boardSize; j++) {
                this.board[i][j] = 0;
            }
        }
    }

    /**
     * Validates if a move is allowed at the specified position.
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
        
        // Check if the cell is already occupied
        return board[row][col] == 0;
    }

    /**
     * Checks if the specified player has won the game.
     *
     * @param playerId the ID of the player to check for win condition
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int playerId) {
        // Check all possible winning patterns (horizontal, vertical, diagonal)
        return checkHorizontal(playerId) || 
               checkVertical(playerId) || 
               checkDiagonal(playerId);
    }

    /**
     * Updates the game board with a player's move.
     *
     * @param row the row coordinate where the move is made
     * @param col the column coordinate where the move is made
     * @param playerId the ID of the player making the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean makeMove(int row, int col, int playerId) {
        if (isValidMove(row, col)) {
            board[row][col] = playerId;
            return true;
        }
        return false;
    }

    /**
     * Checks for a horizontal winning pattern.
     *
     * @param playerId the ID of the player to check
     * @return true if a horizontal winning pattern exists, false otherwise
     */
    private boolean checkHorizontal(int playerId) {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (board[row][col] == playerId &&
                    board[row][col + 1] == playerId &&
                    board[row][col + 2] == playerId &&
                    board[row][col + 3] == playerId &&
                    board[row][col + 4] == playerId) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks for a vertical winning pattern.
     *
     * @param playerId the ID of the player to check
     * @return true if a vertical winning pattern exists, false otherwise
     */
    private boolean checkVertical(int playerId) {
        for (int col = 0; col < boardSize; col++) {
            for (int row = 0; row <= boardSize - 5; row++) {
                if (board[row][col] == playerId &&
                    board[row + 1][col] == playerId &&
                    board[row + 2][col] == playerId &&
                    board[row + 3][col] == playerId &&
                    board[row + 4][col] == playerId) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Checks for a diagonal winning pattern.
     *
     * @param playerId the ID of the player to check
     * @return true if a diagonal winning pattern exists, false otherwise
     */
    private boolean checkDiagonal(int playerId) {
        // Check diagonal from top-left to bottom-right
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 0; col <= boardSize - 5; col++) {
                if (board[row][col] == playerId &&
                    board[row + 1][col + 1] == playerId &&
                    board[row + 2][col + 2] == playerId &&
                    board[row + 3][col + 3] == playerId &&
                    board[row + 4][col + 4] == playerId) {
                    return true;
                }
            }
        }
        
        // Check diagonal from top-right to bottom-left
        for (int row = 0; row <= boardSize - 5; row++) {
            for (int col = 4; col < boardSize; col++) {
                if (board[row][col] == playerId &&
                    board[row + 1][col - 1] == playerId &&
                    board[row + 2][col - 2] == playerId &&
                    board[row + 3][col - 3] == playerId &&
                    board[row + 4][col - 4] == playerId) {
                    return true;
                }
            }
        }
        return false;
    }
}