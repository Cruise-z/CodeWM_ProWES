/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** The size of the game board (n x n). */
    private static final int BOARD_SIZE = 3;
    
    /** The game board represented as a 2D array of characters. */
    private final char[][] board;
    
    /**
     * Constructor initializes an empty game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's symbol at the specified position on the board.
     * This method assumes the move is valid (should be validated beforehand).
     *
     * @param row the row index where the symbol will be placed
     * @param col the column index where the symbol will be placed
     * @param symbol the symbol to place on the board
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting n of their symbols in a row, column, or diagonal.
     *
     * @param symbol the symbol of the player to check for a win
     * @return true if the player with the specified symbol has won, false otherwise
     */
    public boolean checkWinCondition(char symbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }
        
        // Check main diagonal
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        
        // Check anti-diagonal
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the game is a draw (board is full and no winner).
     *
     * @return true if the game is a draw, false otherwise
     */
    public boolean isDraw() {
        // Check if all cells are filled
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
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}