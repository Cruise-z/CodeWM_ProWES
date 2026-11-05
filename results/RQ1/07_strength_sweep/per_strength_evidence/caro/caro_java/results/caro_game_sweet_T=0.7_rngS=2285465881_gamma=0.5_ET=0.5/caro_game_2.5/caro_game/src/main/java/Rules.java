/**
 * Rules class defines the core game rules and win conditions for the Caro game.
 * This class encapsulates all the logical constraints and validation checks
 * necessary for proper game operation.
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
     * Initializes the game board and sets the starting player.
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
     * Validates whether a move at the specified position is valid according to game rules.
     * 
     * @param row the row index of the move
     * @param col the column index of the move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the position is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * 
     * @param row the row index of the last move
     * @param col the column index of the last move
     * @return true if the current player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col) {
        if (winner != '\0') {
            return true;
        }
        
        char player = board[row][col];
        if (player == ' ') {
            return false;
        }
        
        // Check horizontal, vertical, and diagonal directions
        return checkDirection(row, col, 0, 1) ||   // Horizontal
               checkDirection(row, col, 1, 0) ||   // Vertical
               checkDirection(row, col, 1, 1) ||   // Diagonal /
               checkDirection(row, col, 1, -1);    // Diagonal \
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     * 
     * @param row the starting row index
     * @param col the starting column index
     * @param deltaRow the row increment for checking in that direction
     * @param deltaCol the column increment for checking in that direction
     * @return true if a winning sequence is found, false otherwise
     */
    private boolean checkDirection(int row, int col, int deltaRow, int deltaCol) {
        char player = board[row][col];
        int count = 1; // Count the current stone
        
        // Check in positive direction
        count += countInDirection(row, col, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, -deltaRow, -deltaCol);
        
        return count >= 5; // Win condition: 5 in a row
    }

    /**
     * Helper method to count consecutive stones in one direction.
     * 
     * @param row the starting row index
     * @param col the starting column index
     * @param deltaRow the row increment for checking in that direction
     * @param deltaCol the column increment for checking in that direction
     * @return the number of consecutive stones in that direction
     */
    private int countInDirection(int row, int col, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && 
               c >= 0 && c < DEFAULT_BOARD_SIZE && 
               board[r][c] == board[row][col]) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        return count;
    }

    /**
     * Places a stone on the board for the current player at the specified position.
     * 
     * @param row the row index where the stone should be placed
     * @param col the column index where the stone should be placed
     * @return true if the stone was successfully placed, false otherwise
     */
    public boolean placeStone(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        
        // Check if this move resulted in a win
        if (checkWinCondition(row, col)) {
            winner = currentPlayer;
        }
        
        // Switch to the other player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        
        return true;
    }

    /**
     * Gets the current player who is about to make a move.
     * 
     * @return the character representing the current player ('X' or 'O')
     */
    public char getCurrentPlayer() {
        return currentPlayer;
    }

    /**
     * Gets the winner of the game, if any.
     * 
     * @return the character representing the winner ('X' or 'O'), or '\0' if no winner
     */
    public char getWinner() {
        return winner;
    }

    /**
     * Gets the current state of the board.
     * 
     * @return a 2D array representing the current board state
     */
    public char[][] getBoard() {
        return board;
    }
}