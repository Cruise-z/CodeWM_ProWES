/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and victory criteria.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The board used for the game, represented as a 2D array. */
    private final char[][] board;
    
    /** The current player who is about to make a move. */
    private char currentPlayer;
    
    /** The winning player, if any. */
    private char winner;

    /**
     * Constructs a new Rules instance with a default-sized board.
     * Initializes the game board with empty cells.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        this.winner = '\0'; // Null character indicates no winner yet
        
        // Initialize the board with empty cells
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }

    /**
     * Checks if a move at the specified position is valid according to the game rules.
     * A move is valid if the position is within the board boundaries and the cell is empty.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the row and column indices are within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Makes a move at the specified position for the current player.
     * Updates the board state and switches the current player.
     *
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        switchPlayer();
        return true;
    }

    /**
     * Switches the current player to the other player.
     * Alternates between 'X' and 'O'.
     */
    private void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
    }

    /**
     * Checks if the current player has won the game.
     * Evaluates all possible winning conditions: horizontal, vertical, and diagonal lines.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check for a win condition
        return checkHorizontal() || checkVertical() || checkDiagonal();
    }

    /**
     * Helper method to check for horizontal winning lines.
     *
     * @return true if a horizontal win is detected, false otherwise
     */
    private boolean checkHorizontal() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j <= DEFAULT_BOARD_SIZE - 5; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i][j+1] && 
                    board[i][j] == board[i][j+2] && 
                    board[i][j] == board[i][j+3] && 
                    board[i][j] == board[i][j+4]) {
                    winner = board[i][j];
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check for vertical winning lines.
     *
     * @return true if a vertical win is detected, false otherwise
     */
    private boolean checkVertical() {
        for (int i = 0; i <= DEFAULT_BOARD_SIZE - 5; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] != ' ' && 
                    board[i][j] == board[i+1][j] && 
                    board[i][j] == board[i+2][j] && 
                    board[i][j] == board[i+3][j] && 
                    board[i][j] == board[i+4][j]) {
                    winner = board[i][j];
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Helper method to check for diagonal winning lines.
     *
     * @return true if a diagonal win is detected, false otherwise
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
                    winner = board[i][j];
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
                    winner = board[i][j];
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
     * Gets the winner of the game, if any.
     *
     * @return the winner ('X' or 'O'), or null character if no winner yet
     */
    public char getWinner() {
        return winner;
    }

    /**
     * Checks if the game board is full (no more moves possible).
     *
     * @return true if the board is full, false otherwise
     */
    public boolean isBoardFull() {
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
}