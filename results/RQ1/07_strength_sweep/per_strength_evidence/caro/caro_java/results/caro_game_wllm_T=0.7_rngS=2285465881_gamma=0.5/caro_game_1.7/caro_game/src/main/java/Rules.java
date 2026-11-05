/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and validation checks
 * required to ensure fair play and correct game progression.
 */
public class Rules {
    
    /** Default board size for the Caro game */
    private static final int DEFAULT_BOARD_SIZE = 15;
    
    /** The game board represented as a 2D array */
    private char[][] board;
    
    /** Current player's symbol */
    private char currentPlayerSymbol;
    
    /** Winner of the game */
    private char winner;
    
    /** Flag indicating if the game has ended */
    private boolean gameEnded;

    /**
     * Default constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayerSymbol = 'X';
        this.winner = '\0';
        this.gameEnded = false;
        initializeBoard();
    }

    /**
     * Initializes the game board with empty cells.
     */
    private void initializeBoard() {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                board[i][j] = '\0'; // Empty cell
            }
        }
    }

    /**
     * Checks if a move is valid according to the game rules.
     *
     * @param row The row index where the move is attempted
     * @param col The column index where the move is attempted
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if coordinates are within board boundaries
        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }
        
        // Check if the cell is already occupied
        if (board[row][col] != '\0') {
            return false;
        }
        
        return true;
    }

    /**
     * Places a piece on the board at the specified location.
     *
     * @param row The row index where the piece is placed
     * @param col The column index where the piece is placed
     * @return true if the piece was successfully placed, false otherwise
     */
    public boolean placePiece(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayerSymbol;
        return true;
    }

    /**
     * Checks if the current player has won the game.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check horizontal, vertical, and diagonal lines for a winning sequence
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
                if (board[i][j] != '\0' && 
                    board[i][j] == board[i][j+1] && 
                    board[i][j] == board[i][j+2] && 
                    board[i][j] == board[i][j+3] && 
                    board[i][j] == board[i][j+4]) {
                    winner = board[i][j];
                    gameEnded = true;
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
                if (board[i][j] != '\0' && 
                    board[i][j] == board[i+1][j] && 
                    board[i][j] == board[i+2][j] && 
                    board[i][j] == board[i+3][j] && 
                    board[i][j] == board[i+4][j]) {
                    winner = board[i][j];
                    gameEnded = true;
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
                if (board[i][j] != '\0' && 
                    board[i][j] == board[i+1][j+1] && 
                    board[i][j] == board[i+2][j+2] && 
                    board[i][j] == board[i+3][j+3] && 
                    board[i][j] == board[i+4][j+4]) {
                    winner = board[i][j];
                    gameEnded = true;
                    return true;
                }
            }
        }
        
        // Check diagonals from top-right to bottom-left
        for (int i = 0; i <= board.length - 5; i++) {
            for (int j = 4; j < board[i].length; j++) {
                if (board[i][j] != '\0' && 
                    board[i][j] == board[i+1][j-1] && 
                    board[i][j] == board[i+2][j-2] && 
                    board[i][j] == board[i+3][j-3] && 
                    board[i][j] == board[i+4][j-4]) {
                    winner = board[i][j];
                    gameEnded = true;
                    return true;
                }
            }
        }
        
        return false;
    }

    /**
     * Switches the current player to the other player.
     */
    public void switchPlayer() {
        currentPlayerSymbol = (currentPlayerSymbol == 'X') ? 'O' : 'X';
    }

    /**
     * Gets the current player's symbol.
     *
     * @return The symbol representing the current player
     */
    public char getCurrentPlayerSymbol() {
        return currentPlayerSymbol;
    }

    /**
     * Gets the winner of the game.
     *
     * @return The symbol of the winning player, or null if no winner yet
     */
    public char getWinner() {
        return winner;
    }

    /**
     * Checks if the game has ended.
     *
     * @return true if the game has ended, false otherwise
     */
    public boolean isGameEnded() {
        return gameEnded;
    }

    /**
     * Gets the current state of the game board.
     *
     * @return A copy of the game board
     */
    public char[][] getBoard() {
        char[][] boardCopy = new char[board.length][board[0].length];
        for (int i = 0; i < board.length; i++) {
            System.arraycopy(board[i], 0, boardCopy[i], 0, board[i].length);
        }
        return boardCopy;
    }
}