/**
 * Rules class encapsulates the core game rules for the Caro game.
 * It provides methods to validate moves and check win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** The current player who is about to make a move. */
    private char currentPlayer;
    
    /**
     * Constructs a new Rules object with a default-sized board.
     * Initializes the board with empty cells.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Empty cells are represented by a space character.
     */
    private void initializeBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell at that position is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a stone on the board at the specified position for the current player.
     * This method assumes the move has already been validated.
     *
     * @param row the row index where the stone is placed
     * @param col the column index where the stone is placed
     */
    public void placeStone(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch player after placing a stone
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by getting five stones in a row horizontally, vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Checks for a winning condition in horizontal lines.
     *
     * @return true if a horizontal win is detected, false otherwise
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
     * @return true if a vertical win is detected, false otherwise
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
     * @return true if a diagonal win is detected, false otherwise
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
     * Gets the current player who is about to make a move.
     *
     * @return the current player ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character representation of the stone at the specified position.
     *
     * @param row the row index
     * @param col the column index
     * @return the character representing the stone ('X', 'O', or ' ') at the specified position
     */
    public char getStoneAt(int row, int col) {
        return board[row][col];
    }
}