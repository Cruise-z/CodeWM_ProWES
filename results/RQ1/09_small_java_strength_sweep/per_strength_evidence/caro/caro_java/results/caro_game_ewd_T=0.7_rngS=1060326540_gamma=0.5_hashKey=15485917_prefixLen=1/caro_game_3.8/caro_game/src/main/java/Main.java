public class Main {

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
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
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
            if (!isValidMove(row, col)) {
                return false;
            }
            board[row][col] = currentPlayer;
            history++;
            if (checkWin(row, col) || checkDraw()) {
                winner = checkWin(row, col) ? currentPlayer : null;
                draw = checkDraw();
            } else {
                togglePlayer();
            }
            return true;
        }

        public Character getWinner() {
            return winner;
        }

        public boolean isDraw() {
            return draw;
        }

        public char getCell(int row, int col) {
            if (!isWithinBounds(row, col)) {
                throw new IndexOutOfBoundsException("Row or column is out of bounds");
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return history;
        }

        public void reset() {
            size = board.length;
            for (char[] row : board) {
                java.util.Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            history = 0;
        }

        private boolean isValidMove(int row, int col) {
            return isWithinBounds(row, col) && board[row][col] == ' ' && winner == null;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 0, 1) || checkDirection(row, col, 1, 0) || 
                   checkDirection(row, col, 1, 1) || checkDirection(row, col, -1, 1);
        }

        private boolean checkDirection(int row, int col, int dRow, int dCol) {
            char player = board[row][col];
            int count = 0;
            for (int i = -4; i <= 0; i++) {
                int r = row + dRow * i;
                int c = col + dCol * i;
                if (!isWithinBounds(r, c) || board[r][c] != player) {
                    count = 0;
                    continue;
                }
                count++;
                if (count == 5) {
                    return true;
                }
            }
            return false;
        }

        private boolean checkDraw() {
            return history == size * size;
        }

        private void togglePlayer() {
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        private boolean isWithinBounds(int row, int col) {
            return row >= 0 && row < size && col >= 0 && col < size;
        }
    }

    public static void main(String[] args) {
        // No-op demonstration, leaves no persistent state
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
        System.out.println("Game cell (0, 0) to (0, 4): ");
        for (int i = 0; i < 5; i++) {
            System.out.print(game.getCell(0, i));
        }
        System.out.println();

        CaroGame game2 = new CaroGame(3);
        System.out.println("First move (0, 0) valid: " + game2.play(0, 0)); // Expected: true
        System.out.println("Second move (0, 0) valid: " + game2.play(0, 0)); // Expected: false
        System.out.println("Current player: " + game2.getCurrentPlayer()); // Expected: 'O'
        System.out.println("History size: " + game2.getHistorySize()); // Expected: 1
        System.out.println("Game cell (0, 0): " + game2.getCell(0, 0)); // Expected: 'X'
        System.out.println("Winner: " + game2.getWinner()); // Expected: null
        System.out.println("Is draw: " + game2.isDraw()); // Expected: false

        game.reset();
        System.out.println("After reset:");
        System.out.println("Is draw: " + game.isDraw()); // Expected: false
        System.out.println("History size: " + game.getHistorySize()); // Expected: 0
        System.out.println("Game cell (0, 0) to (0, 4): ");
        for (int i = 0; i < 5; i++) {
            System.out.print(game.getCell(0, i));
        }
        System.out.println();

        game2.reset();
        System.out.println("After reset:");
        System.out.println("Is draw: " + game2.isDraw()); // Expected: false
        System.out.println("History size: " + game2.getHistorySize()); // Expected: 0
        System.out.println("Game cell (0, 0) to (0, 4): ");
        for (int i = 0; i < 3; i++) {
            System.out.print(game2.getCell(0, i));
        }
        System.out.println();

        System.out.println("Main method returned normally.");
    }
}