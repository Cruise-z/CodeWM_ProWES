/**
 * Rules class encapsulates the core game rules for Caro.
 * It validates moves and checks win conditions.
 */
public class Rules {
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /** The size of the game board (default 19x19). */
    private static final int BOARD_SIZE = 19;
    
    /** 
     * Constructor initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        // Initialize board with empty cells
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                this.board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Validates if a move is allowed at the specified position.
     * A move is valid if the position is within bounds and the cell is empty.
     *
     * @param row the row index of the position
     * @param col the column index of the position
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if position is within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        // Check if cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their symbols in a row horizontally, vertically, or diagonally.
     *
     * @param playerSymbol the symbol representing the player ('X' or 'O')
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(char playerSymbol) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i][j+1] == playerSymbol &&
                    board[i][j+2] == playerSymbol &&
                    board[i][j+3] == playerSymbol &&
                    board[i][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j] == playerSymbol &&
                    board[i+2][j] == playerSymbol &&
                    board[i+3][j] == playerSymbol &&
                    board[i+4][j] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j+1] == playerSymbol &&
                    board[i+2][j+2] == playerSymbol &&
                    board[i+3][j+3] == playerSymbol &&
                    board[i+4][j+4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == playerSymbol &&
                    board[i+1][j-1] == playerSymbol &&
                    board[i+2][j-2] == playerSymbol &&
                    board[i+3][j-3] == playerSymbol &&
                    board[i+4][j-4] == playerSymbol) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified position.
     * Assumes the move is valid.
     *
     * @param row the row index of the position
     * @param col the column index of the position
     * @param playerSymbol the symbol to place on the board
     */
    public void makeMove(int row, int col, char playerSymbol) {
        board[row][col] = playerSymbol;
    }
}