/**
 * Game class manages the overall game state and flow.
 * It coordinates between players and enforces game rules.
 */
public class Game {
    
    /** The first player in the game. */
    private final Player player1;
    
    /** The second player in the game. */
    private final Player player2;
    
    /** The rules manager that defines valid moves and win conditions. */
    private final Rules rules;
    
    /** The current player who is making a move. */
    private Player currentPlayer;
    
    /** The game board represented as a 2D array. */
    private final char[][] board;
    
    /** The size of the game board. */
    private static final int BOARD_SIZE = 19;
    
    /**
     * Constructor initializes the game with two players and rules.
     * Sets up the initial game state including the empty board.
     */
    public Game() {
        this.player1 = new Player('X');
        this.player2 = new Player('O');
        this.rules = new Rules();
        this.currentPlayer = player1;
        this.board = new char[BOARD_SIZE][BOARD_SIZE];
        
        // Initialize the board with empty spaces
        for (int i = 0; i < BOARD_SIZE; i++) {
            for (int j = 0; j < BOARD_SIZE; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    /**
     * Starts the game loop.
     * Continues until a win condition is met or the board is full.
     */
    public void startGame() {
        System.out.println("Welcome to Caro Game!");
        System.out.println("Board size: " + BOARD_SIZE + "x" + BOARD_SIZE);
        System.out.println("Player 1: X, Player 2: O");
        System.out.println("Enter row and column (0-18) to make a move.");
        
        boolean gameEnded = false;
        
        while (!gameEnded) {
            printBoard();
            
            // Make a move for the current player
            int[] move = currentPlayer.makeMove(board);
            int row = move[0];
            int col = move[1];
            
            // Validate the move
            if (rules.isValidMove(board, row, col)) {
                // Place the move on the board
                board[row][col] = currentPlayer.getSymbol();
                
                // Check for win condition
                if (rules.checkWinCondition(board, row, col, currentPlayer.getSymbol())) {
                    printBoard();
                    System.out.println("Player " + (currentPlayer == player1 ? "1" : "2") + 
                                     " wins! Congratulations!");
                    gameEnded = true;
                } else if (isBoardFull()) {
                    printBoard();
                    System.out.println("It's a draw! The board is full.");
                    gameEnded = true;
                } else {
                    // Switch to the other player
                    currentPlayer = (currentPlayer == player1) ? player2 : player1;
                }
            } else {
                System.out.println("Invalid move. Try again.");
            }
        }
        
        endGame();
    }
    
    /**
     * Ends the game.
     * Prints final board state and exits the game.
     */
    public void endGame() {
        System.out.println("Game Over!");
    }
    
    /**
     * Checks if the board is completely filled.
     *
     * @return true if the board is full, false otherwise
     */
    private boolean isBoardFull() {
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
     * Prints the current state of the game board.
     */
    private void printBoard() {
        System.out.println("\nCurrent Board:");
        
        // Print column headers
        System.out.print("   ");
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.out.printf("%2d ", i);
        }
        System.out.println();
        
        // Print board rows
        for (int i = 0; i < BOARD_SIZE; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < BOARD_SIZE; j++) {
                System.out.printf("| %c ", board[i][j]);
            }
            System.out.println("|");
        }
        System.out.println();
    }
}