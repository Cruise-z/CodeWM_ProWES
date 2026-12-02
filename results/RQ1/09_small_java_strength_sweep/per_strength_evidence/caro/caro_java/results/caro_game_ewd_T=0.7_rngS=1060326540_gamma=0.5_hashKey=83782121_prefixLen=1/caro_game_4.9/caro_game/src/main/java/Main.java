import java.util.Arrays;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@SelectClasses(MainTest.class)
@Suite
class AllTests {
    // JUnit Suite to run all tests
}

public class Main {

    public static class CaroGame {
        private final int size;
        private final char[][] board;
        private char currentPlayer;
        private Character winner;
        private boolean draw;
        private int historySize;

        public CaroGame(int size) {
            if (size < 1) {
                throw new IllegalArgumentException("Size must be greater than 0.");
            }
            this.size = size;
            this.board = new char[size][size];
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            this.currentPlayer = 'X';
            this.winner = null;
            this.draw = false;
            this.historySize = 0;
        }

        public int getSize() {
            return size;
        }

        public char getCurrentPlayer() {
            return currentPlayer;
        }

        public boolean play(int row, int col) {
            if (row < 0 || row >= size || col < 0 || col >= size || board[row][col] != ' ' || winner != null) {
                return false;
            }
            board[row][col] = currentPlayer;
            historySize++;
            if (checkWin(row, col) && winner == null) {
                winner = currentPlayer;
                return true;
            } else if (isBoardFull()) {
                draw = true;
                return false;
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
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
            if (row < 0 || row >= size || col < 0 || col >= size) {
                throw new IndexOutOfBoundsException();
            }
            return board[row][col];
        }

        public int getHistorySize() {
            return historySize;
        }

        public void reset() {
            for (char[] row : board) {
                Arrays.fill(row, ' ');
            }
            currentPlayer = 'X';
            winner = null;
            draw = false;
            historySize = 0;
        }

        private boolean checkWin(int row, int col) {
            return checkDirection(row, col, 1, 0) // horizontal
                    || checkDirection(row, col, 0, 1) // vertical
                    || checkDirection(row, col, 1, 1) // diagonal \
                    || checkDirection(row, col, 1, -1);// diagonal /
        }

        private boolean checkDirection(int row, int col, int dr, int dc) {
            char player = currentPlayer;
            return checkSequenceLength(row, col, dr, dc) >= 5;
        }

        private boolean checkSequenceLength(int row, int col, int dr, int dc) {
            char player = currentPlayer;
            return countInDirection(player, row, col, dr, dc) 
                    + countInDirection(player, row, col, -dr, -dc) >= 5 - 1; // - 1 to exclude double count
        }

        private int countInDirection(char player, int startR, int startC, int dr, int dc) {
            int length = 0;
            for (int i = 1; ; i++) {
                int newRow = startR + i * dr;
                int newCol = startC + i * dc;
                if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size || board[newRow][newCol] != player) {
                    break;
                }
                length++;
            }
            return length;
        }

        private boolean isBoardFull() {
            for (char[] row : board) {
                for (char cell : row) {
                    if (cell == ' ') {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static void main(String[] args) {
        // No-op demonstration
    }
}