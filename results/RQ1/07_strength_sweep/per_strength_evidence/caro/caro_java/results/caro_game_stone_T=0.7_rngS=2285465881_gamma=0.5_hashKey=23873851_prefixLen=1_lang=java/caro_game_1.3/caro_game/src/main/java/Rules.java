/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default is 3x3). */
    private static final int BOARD_SIZE = 3;
    
    /**
     * Constructor initializes the game board with empty spaces.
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
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     * 
     * @param row The row index of the position to validate.
     * @param col The column index of the position to validate.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting three of their symbols in a row, column, or diagonal.
     * 
     * @param playerSymbol The symbol ('X' or 'O') of the player to check for a win.
     * @return true if the player has won, false otherwise.
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == playerSymbol && board[i][1] == playerSymbol && board[i][2] == playerSymbol) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < BOARD_SIZE; j++) {
            if (board[0][j] == playerSymbol && board[1][j] == playerSymbol && board[2][j] == playerSymbol) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == playerSymbol && board[1][1] == playerSymbol && board[2][2] == playerSymbol) {
            return true;
        }
        
        if (board[0][2] == playerSymbol && board[1][1] == playerSymbol && board[2][0] == playerSymbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Places the player's symbol at the specified position on the board.
     * This method assumes the move has been validated.
     * 
     * @param row The row index where the symbol will be placed.
     * @param col The column index where the symbol will be placed.
     * @param playerSymbol The symbol ('X' or 'O') to place on the board.
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
    
    /**
     * Checks if the game is a draw.
     * A draw occurs when the board is full and no player has won.
     * 
     * @return true if the game is a draw, false otherwise.
     */
    public boolean isDraw() {
        // Check if there are any empty cells left
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        // If no empty cells and no winner, it's a draw
        return !checkWinCondition('X') && !checkWinCondition('O');
    }
}