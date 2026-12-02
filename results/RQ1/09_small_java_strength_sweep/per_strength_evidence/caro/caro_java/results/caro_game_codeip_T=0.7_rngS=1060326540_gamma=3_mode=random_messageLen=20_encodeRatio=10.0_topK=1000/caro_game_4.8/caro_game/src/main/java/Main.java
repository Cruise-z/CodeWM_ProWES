// src/main/java/Main.java

public class Main {

    // A01 | Main | public static void main(String[] args) | Starts and returns without IO or GUI; may run a no-op demonstration; leaves no persistent global state.
    public static void main(String[] args) {
        // No-op demonstration, could potentially initialize a game instance but does nothing meaningful here as per protocol.
        // Example: CaroGame game = new CaroGame(10);
        // game.play(0, 0); game.play(1, 1);
        // This is just a placeholder, as per protocol, we do not perform IO operations here.
    }

    // A02 | Main.CaroGame | public CaroGame(int size) | Constructs a new game with a size x size board, all cells empty (' '), current player 'X', no winner, draw=false, history size 0. Throws IllegalArgumentException if size < 1.
    // A03 | Main.CaroGame | public int getSize() | Returns the board size provided in the constructor.
    // A04 | Main.CaroGame | public char getCurrentPlayer() | Returns 'X' or 'O' indicating the next player to act while the game is not terminal. After a terminal move, remains the mover (no toggle).
    // A05 | Main.CaroGame | public boolean play(int row, int col) | Attempts to place the current player's stone at (row,col).
    // A06 | Main.CaroGame | public Character getWinner() | Returns Character.valueOf('X') or Character.valueOf('O') if a winner exists, otherwise null.
    // A07 | Main.CaroGame | public boolean isDraw() | Returns true if the board is full and there is no winner; otherwise false.
    // A08 | Main.CaroGame | public char getCell(int row, int col) | Returns the cell content at (row,col): 'X', 'O', or ' ' (space).
    // A09 | Main.CaroGame | public int getHistorySize() | Returns the count of successful moves applied since the last reset.
    // A10 | Main.CaroGame | public void reset() | Resets the game to initial state: empty board, current player 'X', winner null, draw=false, history size 0.

    // Caro game logic.
    public static class CaroGame {
        private static final char EMPTY = ' ';
        private static final char PLAYER_X = 'X';
        private static final char PLAYER_O = 'O';
        
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                for (int i = 0; i < row.length; i++) {
                    row[i] = EMPTY;
                }
            }
            this.currentPlayer = PLAYER_X;
            this.reset();
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != EMPTY) {
                return false;
            }
            if (winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            checkWinningCondition(row, col, currentPlayer);
            if (winner != null) {
                return true;
            }
            checkDrawCondition();
            if (draw) {
                return true;
            }
            togglePlayer();
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException("Cell index out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (char[] row : board) {
                for (int i = 0; i < row.length; i++) {
                    row[i] = EMPTY;
                }
            }
            currentPlayer = PLAYER_X;
            winner = null;
            draw = false;
            history = 0;
        }

        // Helper functions

        // Toggle the player after each turn
        private void togglePlayer() {
            if (currentPlayer == PLAYER_X) currentPlayer = PLAYER_O;
            else currentPlayer = PLAYER_X;
        }

        // Check winning condition after each move
        private void checkWinningCondition(int row, int col, char currentPlayer) {
            // Check horizontal line
            if (checkLine(row, col, currentPlayer, 1, 0) ||
                checkLine(row, col, currentPlayer, 0, 1) ||
                checkLine(row, col, currentPlayer, 1, 1) ||
                checkLine(row, col, currentPlayer, 1, -1)) {
                    winner = currentPlayer;
            }
        }

        // Check if there are five of currentPlayer pieces in line
        // direction vector (dr, dc)
        private boolean checkLine(int row, int col, char currentPlayer, int dr, int dc) {
            int连胜Counter = 0; 

            // Check in forward direction
            for (int i = 0; i < 5; i++) {
                int newRow = row + dr * i;
                int newCol = col + dc * i;  
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    승리Counter++;
                } else {
                    break;
                }
            }

            // Check in reverse direction
            for (int i = 1; i < 5; i++) { 
                int newRow = row - dr * i;  
                int newCol = col - dc * i;  
                if (isValidCell(newRow, newCol) && board[newRow][newCol] == currentPlayer) {
                    승리Counter++;  
                } else {
                    break;
                }
            }

            // Check if we have 5 consecutive cells
            if(승리Counter >=5) 
            {
               return true;
            }
    
            // Return if the winning line was found
            // otherwise false
            // Check if there are five of currentPlayer pieces in line
            // direction vector (dr, dc)
            
        return 승리Counter >=5;
    }

private void checkDrawCondition(){
            if(history == (size*size)){
                    draw = true;
            }
        }


        // Check if the cell is within board bounds
        private boolean isValidCell(int row, int col) {
            return (row >= 0) && (row < size) && (col >= 0) && (col < size);
        }


        // Additional helper function to check if the move is valid, though redundant due to play() logic.
        // private boolean isValidMove(int row, int col) {
        //     return (row >= 0) && (row < size) && (col >= 0) && (col < size) && (getCell(row, col) == EMPTY) && (winner == null);
        // }
        
    }
}