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
     * Constructor initializes the game board with default size.
     */
    public Rules() {
        this.board = new char[DEFAULT_BOARD_SIZE][DEFAULT_BOARD_SIZE];
        this.currentPlayer = 'X';
        this.winner = '\0'; // Null character indicates no winner yet
        
        // Initialize the board with empty spaces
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
     * @param row The row index of the position to check
     * @param col The column index of the position to check
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the position is within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Makes a move on the board at the specified position for the current player.
     * This method updates the board state and switches the current player.
     *
     * @param row The row index where the move is made
     * @param col The column index where the move is made
     * @return true if the move was successfully made, false otherwise
     */
    public boolean makeMove(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        
        // Switch player after successful move
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        
        return true;
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by getting five consecutive stones in a row, column, or diagonal.
     *
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition() {
        // Check rows
        for (int i = 0; i < DEFAULT_BOARD_SIZE; i++) {
            if (checkDirection(i, 0, 0, 1)) {
                return true;
            }
        }
        
        // Check columns
        for (int j = 0; j < DEFAULT_BOARD_SIZE; j++) {
            if (checkDirection(0, j, 1, 0)) {
                return true;
            }
        }
        
        // Check diagonals
        if (checkDirection(0, 0, 1, 1)) {
            return true;
        }
        
        if (checkDirection(0, DEFAULT_BOARD_SIZE - 1, 1, -1)) {
            return true;
        }
        
        return false;
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param startRow Starting row index
     * @param startCol Starting column index
     * @param deltaRow Row increment for each step
     * @param deltaCol Column increment for each step
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int startRow, int startCol, int deltaRow, int deltaCol) {
        char player = board[startRow][startCol];
        if (player == ' ') {
            return false;
        }
        
        int count = 1; // Count the starting position
        
        // Check in positive direction
        for (int i = 1; i < 5; i++) {
            int newRow = startRow + i * deltaRow;
            int newCol = startCol + i * deltaCol;
            
            if (newRow < 0 || newRow >= DEFAULT_BOARD_SIZE || 
                newCol < 0 || newCol >= DEFAULT_BOARD_SIZE ||
                board[newRow][newCol] != player) {
                break;
            }
            count++;
        }
        
        // Check in negative direction
        for (int i = 1; i < 5; i++) {
            int newRow = startRow - i * deltaRow;
            int newCol = startCol - i * deltaCol;
            
            if (newRow < 0 || newRow >= DEFAULT_BOARD_SIZE || 
                newCol < 0 || newCol >= DEFAULT_BOARD_SIZE ||
                board[newRow][newCol] != player) {
                break;
            }
            count++;
        }
        
        return count >= 5;
    }

    /**
     * Gets the current player who is about to make a move.
     *
     * @return The character representing the current player ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets the winner of the game, if any.
     *
     * @return The character representing the winner ('X' or 'O'), or null character if no winner
     */
    public char getWinner() {
        return winner;
    }

    /**
     * Sets the winner of the game.
     *
     * @param winner The character representing the winner ('X' or 'O')
     */
    public void setWinner(char winner) {
        this.winner = winner;
    }

    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}