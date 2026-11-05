/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (X or O). */
    private char currentPlayerSymbol;

    /**
     * Constructor initializes the game rules with a default board size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates if a move is valid according to the game rules.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Places a move on the board for the current player.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayerSymbol;
        // Switch to the other player
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
        return true;
    }

    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal, vertical and diagonal lines for winning combinations
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }

    /**
     * Checks for a win condition in horizontal lines.
     *
     * @return true if a horizontal win is found, false otherwise
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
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
     * Checks for a win condition in vertical lines.
     *
     * @return true if a vertical win is found, false otherwise
     */
    private boolean checkVertical() {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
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
     * Checks for a win condition in diagonal lines.
     *
     * @return true if a diagonal win is found, false otherwise
     */
    private boolean checkDiagonal() {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j+1] && 
                    board[i][j] == board[i+2][j+2] && 
                    board[i][j] == board[i+3][j+3] && 
                    board[i][j] == board[i+4][j+4]) {
                    return true;
                }
            }
        }
        
        // Check diagonals from top-right to bottom-left
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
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
     * Gets the current player symbol.
     *
     * @return the current player symbol
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }

    /**
     * Checks if the board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}