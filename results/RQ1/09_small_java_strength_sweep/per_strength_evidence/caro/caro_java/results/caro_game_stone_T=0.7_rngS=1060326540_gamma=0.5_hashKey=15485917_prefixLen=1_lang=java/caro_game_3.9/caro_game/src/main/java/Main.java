public class Main {

    public static void main(String[] args) {
        // No-op demonstration; may run a simple example to test functionality
        CaroGame game = new CaroGame(10);
        game.play(0, 0);
        game.play(1, 0);
        game.play(0, 1);
        game.play(1, 1);
        game.play(0, 2);
        game.play(1, 2);
        game.play(0, 3);
        game.play(1, 3);
        game.play(0, 4);
        
        System.out.println("Winner: " + game.getWinner()); // Expected: 'X'
        System.out.println("Is draw: " + game.isDraw()); // Expected: false
        System.out.println("History size: " + game.getHistorySize()); // Expected: 9
        System.out.println("Cell (0, 0): " + game.getCell(0, 0)); // Expected: 'X'
        System.out.println("Cell (0, 4): " + game.getCell(0, 4)); // Expected: 'X'
        System.out.println("Current player: " + game.getCurrentPlayer()); // Expected: 'X'
        System.out.println();

        CaroGame game2 = new CaroGame(3);
        System.out.println(game2.play(0, 0)); // Expected: true
        System.out.println(game2.play(0, 0)); // Expected: false
        System.out.println("Current player: " + game2.getCurrentPlayer()); // Expected: 'O'
        System.out.println("History size: " + game2.getHistorySize()); // Expected: 1
        System.out.println("Cell (0, 0): " + game2.getCell(0, 0)); // Expected: 'X'
        System.out.println("Winner: " + game2.getWinner()); // Expected: null
        System.out.println();

        System.out.println("Resetting game...");
        game.reset();
        System.out.println("After reset, Cell (0, 0): " + game.getCell(0, 0)); // Expected: ' '
        System.out.println("After reset, History size: " + game.getHistorySize()); // Expected: 0
        System.out.println("After reset, Current player: " + game.getCurrentPlayer()); // Expected: 'X'
        System.out.println("After reset, Is draw: " + game.isDraw()); // Expected: false
        System.out.println("After reset, Winner: " + game.getWinner()); // Expected: null
    }

    public static class CaroGame {
        private int size;
        private char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int history;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Board size must be greater than 0");
            }
            this.size = size;
            this.board = new char[size][size];
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.history = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || isGameOver()) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col) || checkDraw()) {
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
                throw new IndexOutOfBoundsException();
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            for (int i = 0; i < size; i++) {
                for (int j = 0; j < size; j++) {
                    board[i][j] = ' ';
                }
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }

        private void togglePlayer() {
            if (currentPlayer == 'X') {
                currentPlayer = 'O';
            } else {
                currentPlayer = 'X';
            }
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) ||
                   checkDirection(row, col, 1, 1) || checkDirection(row, col, 1, -1);
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (r >= 0 && r < size && c >= 0 && c < size && board[r][c] == currentPlayer) {
                    count++;
                    if (count == 5) {
                        winner = currentPlayer;
                        return true;
                    }
                } else {
                    count = 0;
                }
            }
            return false;
        }

        private boolean checkDraw() {
            if (history == size * size) {
                draw = true;
                return true;
            }
            return false;
        }

        private boolean isGameOver() {
            return winner != null || draw;
        }
    }
}