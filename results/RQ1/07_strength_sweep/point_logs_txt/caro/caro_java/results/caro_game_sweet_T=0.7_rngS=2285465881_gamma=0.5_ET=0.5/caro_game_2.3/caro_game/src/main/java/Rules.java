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
    
    /** Current player symbol (typically 'X' or 'O'). */
    private char currentPlayer;
    
    /** Constructor initializes the game board with default size. */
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
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Checks if a move at the given position is valid according to game rules.
     * A move is valid if:
     * 1. The position is within the board boundaries
     * 2. The cell at the position is empty
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is empty
        return board[row][col] == ' ';
    }
    
    /**
     * Places a stone on the board for the current player at the specified position.
     * This method assumes the move has already been validated.
     *
     * @param row the row index where the stone is placed
     * @param col the column index where the stone is placed
     */
    public void placeStone(int row, int col) {
        board[row][col] = currentPlayer;
        // Switch to the other player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }
    
    /**
     * Checks if the current player has won the game.
     * A player wins by placing five stones in a row horizontally, vertically, or diagonally.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }
    
    /**
     * Helper method to check for a winning condition in horizontal lines.
     *
     * @return true if there is a horizontal win, false otherwise
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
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
     * Helper method to check for a winning condition in vertical lines.
     *
     * @return true if there is a vertical win, false otherwise
     */
    private boolean checkVertical() {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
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
     * Helper method to check for a winning condition in diagonal lines.
     *
     * @return true if there is a diagonal win, false otherwise
     */
    private boolean checkDiagonal() {
        // Check diagonals from top-left to bottom-right
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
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
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 4; j < DEFAULT_BOARD_SIZE; j++) {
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
     * Gets the current player symbol.
     *
     * @return the current player symbol ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }
    
    /**
     * Gets the character at a specific position on the board.
     *
     * @param row the row index
     * @param col the column index
     * @return the character at the specified position (' ', 'X', or 'O')
     */
    public char getCell(int row, int col) {
        return board[row][col];
    }
}