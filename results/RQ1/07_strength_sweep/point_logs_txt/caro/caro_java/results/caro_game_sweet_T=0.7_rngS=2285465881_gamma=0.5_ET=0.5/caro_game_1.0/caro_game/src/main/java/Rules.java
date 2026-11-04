/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and victory conditions
 * that govern how the game is played.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board used for the game, represented as a 2D array. */
    private final char[][] board;
    
    /** Current player symbol (X or O). */
    private char currentPlayer;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted.
     * @param col The column index where the move is attempted.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a move on the board for the current player.
     *
     * @param row The row index where the move is placed.
     * @param col The column index where the move is placed.
     * @return true if the move was successfully placed, false otherwise.
     */
    public boolean placeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        return true;
    }
    
    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Checks for a winning condition in horizontal lines.
     *
     * @return true if there is a horizontal win, false otherwise.
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j <= board[i].length - 5; j++) {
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
     * Checks for a winning condition in vertical lines.
     *
     * @return true if there is a vertical win, false otherwise.
     */
    private boolean checkVertical() {
        for (int j = 0; j < board[0].length; j++) {
            for (int i = 0; i <= board.length - 5; i++) {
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
     * Checks for a winning condition in diagonal lines.
     *
     * @return true if there is a diagonal win, false otherwise.
     */
    private boolean checkDiagonal() {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= board.length - 5; i++) {
            for (int j = 0; j <= board[i].length - 5; j++) {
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
        for (int i = 0; i <= board.length - 5; i++) {
            for (int j = 4; j < board[i].length; j++) {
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
     * Switches the current player to the other player.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Gets the current player symbol.
     *
     * @return The current player symbol.
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the game board.
     *
     * @return The game board as a 2D character array.
     */
    public char[][] getBoard() {
        return board;
    }
}