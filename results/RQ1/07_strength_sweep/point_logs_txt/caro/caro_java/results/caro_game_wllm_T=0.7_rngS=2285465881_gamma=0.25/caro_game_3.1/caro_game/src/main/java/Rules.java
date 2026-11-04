/**
 * Rules class implements the core game rules for the Caro game.
 * This includes validating moves and checking win conditions.
 */
public class Rules {
    
    /** Default board size for the Caro game. */
    private static final int BOARD_SIZE = 3;
    
    /** The game board represented as a 2D array of characters. */
    private char[][] board;
    
    /**
     * Constructs a new Rules instance and initializes the game board.
     */
    public Rules() {
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        initializeBoard();
    }
    
    /**
     * Initializes the game board with empty cells.
     * Empty cells are represented by a space character.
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
     * @param row The row index of the move.
     * @param col The column index of the move.
     * @return true if the move is valid, false otherwise.
     */
    public boolean isValidMove(int row, int col) {
        // Check if row and column are within valid bounds
        if (row < 0 || row >= BOARD_SIZE || col < 0 || col >= BOARD_SIZE) {
            return false;
        }
        
        // Check if the cell is already occupied
        return board[row][col] == ' ';
    }
    
    /**
     * Updates the game board with a player's move.
     * This method assumes the move is already validated.
     *
     * @param row The row index where the move is made.
     * @param col The column index where the move is made.
     * @param symbol The symbol ('X' or 'O') of the player making the move.
     */
    public void makeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
    
    /**
     * Checks if the specified player has won the game.
     * A player wins by getting three of their symbols in a row,
     * column, or diagonal.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     * @return true if either player has won, false otherwise.
     */
    public boolean checkWinCondition(Player player1, Player player2) {
        char player1Symbol = player1.getSymbol();
        char player2Symbol = player2.getSymbol();
        
        // Check rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[i][0] == player1Symbol && board[i][1] == player1Symbol && board[i][2] == player1Symbol) {
                return true;
            }
            if (board[i][0] == player2Symbol && board[i][1] == player2Symbol && board[i][2] == player2Symbol) {
                return true;
            }
        }
        
        // Check columns
        for (int i = 0; i < BOARD_SIZE; i++) {
            if (board[0][i] == player1Symbol && board[1][i] == player1Symbol && board[2][i] == player1Symbol) {
                return true;
            }
            if (board[0][i] == player2Symbol && board[1][i] == player2Symbol && board[2][i] == player2Symbol) {
                return true;
            }
        }
        
        // Check diagonals
        if (board[0][0] == player1Symbol && board[1][1] == player1Symbol && board[2][2] == player1Symbol) {
            return true;
        }
        if (board[0][0] == player2Symbol && board[1][1] == player2Symbol && board[2][2] == player2Symbol) {
            return true;
        }
        if (board[0][2] == player1Symbol && board[1][1] == player1Symbol && board[2][0] == player1Symbol) {
            return true;
        }
        if (board[0][2] == player2Symbol && board[1][1] == player2Symbol && board[2][0] == player2Symbol) {
            return true;
        }
        
        return false;
    }
    
    /**
     * Checks if the game is a draw.
     * A draw occurs when the board is full and no player has won.
     *
     * @return true if the game is a draw, false otherwise.
     */
    public boolean isDraw() {
        // Check if all cells are filled
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                if (board[i][j] == ' ') {
                    return false;
                }
            }
        }
        return true;
    }
    
    /**
     * Gets the current state of the game board.
     *
     * @return A 2D array representing the current board state.
     */
    public char[][] getBoard() {
        return board;
    }
}