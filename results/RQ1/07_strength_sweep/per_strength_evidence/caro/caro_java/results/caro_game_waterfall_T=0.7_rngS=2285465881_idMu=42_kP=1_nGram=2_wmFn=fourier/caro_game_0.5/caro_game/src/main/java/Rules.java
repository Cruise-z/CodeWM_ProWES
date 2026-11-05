/**
 * Rules class implements the core game rules for the Caro game.
 * It defines valid moves and win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /**
     * Default constructor initializes the game board with empty spaces.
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
     * Checks if a move at the specified coordinates is valid.
     * A move is valid if the coordinates are within the board boundaries
     * and the position is empty.
     *
     * @param row The row coordinate of the move
     * @param col The column coordinate of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if there is a winner, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] != ' ') {
                    char playerSymbol = board[i][j];
                    
                    // Check horizontal
                    if (j <= BOARD_SIZE - 5 && 
                        board[i][j+1] == playerSymbol && 
                        board[i][j+2] == playerSymbol && 
                        board[i][j+3] == playerSymbol && 
                        board[i][j+4] == playerSymbol) {
                        return true;
                    }
                    
                    // Check vertical
                    if (i <= BOARD_SIZE - 5 && 
                        board[i+1][j] == playerSymbol && 
                        board[i+2][j] == playerSymbol && 
                        board[i+3][j] == playerSymbol && 
                        board[i+4][j] == playerSymbol) {
                        return true;
                    }
                    
                    // Check diagonal (top-left to bottom-right)
                    if (i <= BOARD_SIZE - 5 && j <= BOARD_SIZE - 5 &&
                        board[i+1][j+1] == playerSymbol && 
                        board[i+2][j+2] == playerSymbol && 
                        board[i+3][j+3] == playerSymbol && 
                        board[i+4][j+4] == playerSymbol) {
                        return true;
                    }
                    
                    // Check diagonal (top-right to bottom-left)
                    if (i <= BOARD_SIZE - 5 && j >= 4 &&
                        board[i+1][j-1] == playerSymbol && 
                        board[i+2][j-2] == playerSymbol && 
                        board[i+3][j-3] == playerSymbol && 
                        board[i+4][j-4] == playerSymbol) {
                        return true;
                    }
                }
            }
        }
        
        return false;
    }
    
    /**
     * Places a player's symbol on the board at the specified coordinates.
     * This method assumes the move is valid (checked beforehand).
     *
     * @param row The row coordinate where the symbol will be placed
     * @param col The column coordinate where the symbol will be placed
     * @param symbol The symbol to place on the board
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}