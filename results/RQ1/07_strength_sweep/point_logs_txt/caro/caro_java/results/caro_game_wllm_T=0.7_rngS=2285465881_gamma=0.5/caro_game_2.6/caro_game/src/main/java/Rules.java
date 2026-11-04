/**
 * Rules class implements the core game rules for the Caro game.
 * This class defines valid moves and win conditions.
 */
public class Rules {
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /** 
     * Constructor for Rules class.
     * Initializes the game board with empty spaces.
     */
    public Rules() {
        board = new char[BOARD_SIZE][BOARD_SIZE];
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
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     *
     * @param row The row index of the move
     * @param col The column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Checks if a player has won the game.
     * A player wins by getting five of their symbols in a row horizontally,
     * vertically, or diagonally.
     *
     * @return true if a player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check all possible winning patterns on the board
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /** 
     * Helper method to check for horizontal winning patterns.
     * 
     * @return true if a horizontal win is detected, false otherwise
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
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
     * Helper method to check for vertical winning patterns.
     * 
     * @return true if a vertical win is detected, false otherwise
     */
    private boolean checkVertical() {
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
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
     * Helper method to check for diagonal winning patterns.
     * 
     * @return true if a diagonal win is detected, false otherwise
     */
    private boolean checkDiagonal() {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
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
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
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
     * Places a player's symbol on the board at the specified position.
     * This method assumes the move is valid (checked by isValidMove).
     * 
     * @param row The row index where the symbol will be placed
     * @param col The column index where the symbol will be placed
     * @param symbol The symbol to place on the board
     */
    public void placeSymbol(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /** 
     * Gets the current state of the board.
     * 
     * @return The 2D character array representing the board state
     */
    public char[][] getBoard() {
        return board;
    }
}