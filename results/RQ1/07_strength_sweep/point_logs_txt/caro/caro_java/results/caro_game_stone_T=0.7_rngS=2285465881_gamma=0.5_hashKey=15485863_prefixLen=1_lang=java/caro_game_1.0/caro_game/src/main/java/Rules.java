/**
 * Rules class implements the core game rules for the Caro game.
 * It validates moves and checks win conditions.
 */
public class Rules {
    /** Default board size */
    private static final int BOARD_SIZE = 15;
    
    /** Game board represented as a 2D array */
    private final char[][] board;
    
    /** Current player to make a move */
    private int currentPlayer;

    /**
     * Default constructor initializes the game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        this.currentPlayer = 1;
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Validates if a move is valid at the specified position.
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
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal lines
        for (int row = 0; row < BOARD_SIZE; row++) {
            if (checkLine(row, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check vertical lines
        for (int col = 0; col < BOARD_SIZE; col++) {
            if (checkLine(0, col, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-left to bottom-right)
        for (int i = 0; i < BOARD_SIZE - 4; i++) {
            if (checkLine(i, 0, 1, 1)) {
                return true;
            }
            if (checkLine(0, i, 1, 1)) {
                return true;
            }
        }
        
        // Check diagonal lines (top-right to bottom-left)
        for (int i = 0; i < BOARD_SIZE - 4; i++) {
            if (checkLine(i, BOARD_SIZE - 1, 1, -1)) {
                return true;
            }
            if (checkLine(0, BOARD_SIZE - 1 - i, 1, -1)) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Helper method to check if there's a winning line starting from a given position
     * in a specified direction.
     *
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment per step
     * @param deltaCol Column increment per step
     * @return true if a winning line is found, false otherwise
     */
    private boolean checkLine(int startRow, int startCol, int deltaRow, int deltaCol) {
        char playerMark = (currentPlayer == 1) ? 'X' : 'O';
        int count = 0;
        
        int row = startRow;
        int col = startCol;
        
        while (row >= 0 && row < BOARD_SIZE && col >= 0 && col < BOARD_SIZE) {
            if (board[row][col] == playerMark) {
                count++;
                if (count == 5) {
                    return true;
                }
            } else {
                count = 0;
            }
            
            row += deltaRow;
            col += deltaCol;
        }
        
        return false;
    }

    /**
     * Places a player's mark on the board at the specified position.
     *
     * @param row The row coordinate
     * @param col The column coordinate
     * @param playerNumber The player number (1 or 2)
     * @return true if the move was successfully placed, false otherwise
     */
    public boolean placeMark(int row, int col, int playerNumber) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        char mark = (playerNumber == 1) ? 'X' : 'O';
        board[row][col] = mark;
        return true;
    }

    /**
     * Switches the current player.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }

    /**
     * Gets the current player.
     *
     * @return The current player number (1 or 2)
     */
    public int getCurrentPlayer() {
        return currentPlayer;
    }
}