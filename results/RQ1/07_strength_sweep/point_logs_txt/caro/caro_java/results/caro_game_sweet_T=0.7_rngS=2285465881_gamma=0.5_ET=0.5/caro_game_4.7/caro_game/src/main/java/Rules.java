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
     * Validates whether a move at the specified position is valid.
     * A move is valid if the position is within the board boundaries
     * and the cell is currently empty.
     *
     * @param row the row index of the proposed move
     * @param col the column index of the proposed move
     * @return true if the move is valid, false otherwise
     */
    public boolean isValidMove(int row, int col) {
        // Check if the coordinates are within the board boundaries
        if (row < 0 || row >= DEFAULT_BOARD_SIZE || col < 0 || col >= DEFAULT_BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }

    /**
     * Checks if the current player has won the game.
     * A player wins by placing five consecutive stones in a row,
     * column, or diagonal.
     *
     * @param row the row index where the last stone was placed
     * @param col the column index where the last stone was placed
     * @param player the player who made the last move
     * @return true if the player has won, false otherwise
     */
    public boolean checkWinCondition(int row, int col, char player) {
        // Check horizontal, vertical, and both diagonals
        return checkDirection(row, col, player, 0, 1) ||   // Horizontal
               checkDirection(row, col, player, 1, 0) ||   // Vertical
               checkDirection(row, col, player, 1, 1) ||   // Diagonal /
               checkDirection(row, col, player, 1, -1);    // Diagonal \
    }

    /**
     * Helper method to check for a winning sequence in a specific direction.
     *
     * @param row the row index of the last stone placed
     * @param col the column index of the last stone placed
     * @param player the player who made the last move
     * @param deltaRow the row increment for checking in this direction
     * @param deltaCol the column increment for checking in this direction
     * @return true if a winning sequence is found in this direction, false otherwise
     */
    private boolean checkDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 1; // Count the last stone placed
        
        // Check in positive direction
        count += countInDirection(row, col, player, deltaRow, deltaCol);
        
        // Check in negative direction
        count += countInDirection(row, col, player, -deltaRow, -deltaCol);
        
        return count >= 5;
    }

    /**
     * Helper method to count consecutive stones in one direction.
     *
     * @param row the row index of the last stone placed
     * @param col the column index of the last stone placed
     * @param player the player who made the last move
     * @param deltaRow the row increment for checking in this direction
     * @param deltaCol the column increment for checking in this direction
     * @return the number of consecutive stones in this direction
     */
    private int countInDirection(int row, int col, char player, int deltaRow, int deltaCol) {
        int count = 0;
        int r = row + deltaRow;
        int c = col + deltaCol;
        
        while (r >= 0 && r < DEFAULT_BOARD_SIZE && 
               c >= 0 && c < DEFAULT_BOARD_SIZE && 
               board[r][c] == player) {
            count++;
            r += deltaRow;
            c += deltaCol;
        }
        
        return count;
    }

    /**
     * Places a stone on the board for the current player at the specified position.
     * This method assumes the move is valid and updates the board state.
     *
     * @param row the row index where the stone is to be placed
     * @param col the column index where the stone is to be placed
     * @return true if the stone was successfully placed, false otherwise
     */
    public boolean placeStone(int row, int col) {
        if (!isValidMove(row, col)) {
            return false;
        }
        
        board[row][col] = currentPlayer;
        return true;
    }

    /**
     * Switches the current player to the other player.
     * This method is called after each successful move.
     */
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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
     * @return the winner ('X' or 'O'), or '\0' if no winner
     */
    public char getWinner() {
        return winner;
    }

    /**
     * Sets the winner of the game.
     *
     * @param winner the winner ('X' or 'O')
     */
    public void setWinner(char winner) {
        this.winner = winner;
    }

    /**
     * Checks if the game board is full.
     * This indicates a draw if no player has won.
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