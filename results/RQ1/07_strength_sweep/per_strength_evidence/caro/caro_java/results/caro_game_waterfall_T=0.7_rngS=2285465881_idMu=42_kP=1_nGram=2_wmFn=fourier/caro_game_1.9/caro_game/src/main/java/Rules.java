/**
 * Rules class implements the core game rules for the Caro game.
 * It handles validation of moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private char[][] board;
    
    /**
     * Default constructor for Rules.
     * Initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Each cell is initialized to a space character indicating an empty position.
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
     * and the cell at that position is empty.
     *
     * @param row the row index of the position
     * @param col the column index of the position
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a player's mark on the board at the specified position.
     * This method assumes the move is already validated.
     *
     * @param row the row index of the position
     * @param col the column index of the position
     * @param mark the player's mark ('X' or 'O')
     */
    public void placeMark(int row, int col, char mark) {
        board[row][col] = mark;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting five of their marks in a row horizontally,
     * vertically, or diagonally.
     *
     * @param mark the player's mark to check for a win
     * @return true if the player with the specified mark has won, false otherwise
     */
    public boolean checkWinCondition(char mark) {
        // Check horizontal lines
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == mark && 
                    board[i][j+1] == mark && 
                    board[i][j+2] == mark && 
                    board[i][j+3] == mark && 
                    board[i][j+4] == mark) {
                    return true;
                }
            }
        }
        
        // Check vertical lines
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == mark && 
                    board[i+1][j] == mark && 
                    board[i+2][j] == mark && 
                    board[i+3][j] == mark && 
                    board[i+4][j] == mark) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= BOARD_SIZE - 5; j++) {
                if (board[i][j] == mark && 
                    board[i+1][j+1] == mark && 
                    board[i+2][j+2] == mark && 
                    board[i+3][j+3] == mark && 
                    board[i+4][j+4] == mark) {
                    return true;
                }
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i <= BOARD_SIZE - 5; i++) {
            for (int j = 4; j < BOARD_SIZE; j++) {
                if (board[i][j] == mark && 
                    board[i+1][j-1] == mark && 
                    board[i+2][j-2] == mark && 
                    board[i+3][j-3] == mark && 
                    board[i+4][j-4] == mark) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    /**
     * Checks if the game board is full, indicating a draw.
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
}