/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and victory conditions
 * that govern how the game is played.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board used for the game, represented as a 2D array. */
    private char[][] board;
    
    /** The current player who is about to make a move. */
    private String currentPlayer;
    
    /** The winning player, if any. */
    private String winner;
    
    /**
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = "Player 1";
        this.winner = null;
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
     * Checks if a move at the specified position is valid.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != ' ') {
            return false;
        }
        
        return true;
    }
    
    /**
     * Makes a move on the board at the specified position for the current player.
     * 
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move was successfully made, false otherwise.
     */
    public boolean makeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        // Place the player's stone on the board
        board[row][col] = getCurrentPlayerSymbol();
        return true;
    }
    
    /**
     * Gets the symbol representing the current player.
     * 
     * @return 'X' if current player is Player 1, 'O' if current player is Player 2.
     */
    private char getCurrentPlayerSymbol() {
        return currentPlayer.equals("Player 1") ? 'X' : 'O';
    }
    
    /**
     * Checks if the current player has won the game.
     * 
     * @return true if the current player has won, false otherwise.
     */
    public boolean checkWinCondition() {
        char playerSymbol = getCurrentPlayerSymbol();
        
        // Check rows
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i][j+1] == playerSymbol && 
                    board[i][j+2] == playerSymbol && 
                    board[i][j+3] == playerSymbol && 
                    board[i][j+4] == playerSymbol) {
                    winner = currentPlayer;
                    return true;
                }
            }
        }
        
        // Check columns
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j] == playerSymbol && 
                    board[i+2][j] == playerSymbol && 
                    board[i+3][j] == playerSymbol && 
                    board[i+4][j] == playerSymbol) {
                    winner = currentPlayer;
                    return true;
                }
            }
        }
        
        // Check diagonals (top-left to bottom-right)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j+1] == playerSymbol && 
                    board[i+2][j+2] == playerSymbol && 
                    board[i+3][j+3] == playerSymbol && 
                    board[i+4][j+4] == playerSymbol) {
                    winner = currentPlayer;
                    return true;
                }
            }
        }
        
        // Check diagonals (top-right to bottom-left)
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol && 
                    board[i+1][j-1] == playerSymbol && 
                    board[i+2][j-2] == playerSymbol && 
                    board[i+3][j-3] == playerSymbol && 
                    board[i+4][j-4] == playerSymbol) {
                    winner = currentPlayer;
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
        currentPlayer = currentPlayer.equals("Player 1") ? "Player 2" : "Player 1";
    }
    
    /**
     * Gets the current player.
     * 
     * @return The name of the current player.
     */
    public String getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the winner of the game.
     * 
     * @return The name of the winner, or null if no winner yet.
     */
    public String getWinner() {
        return winner;
    }
    
    /**
     * Checks if the game is a draw (board is full but no winner).
     * 
     * @return true if the game is a draw, false otherwise.
     */
    public boolean isDraw() {
        // Check if all cells are filled
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return winner == null;
    }
}