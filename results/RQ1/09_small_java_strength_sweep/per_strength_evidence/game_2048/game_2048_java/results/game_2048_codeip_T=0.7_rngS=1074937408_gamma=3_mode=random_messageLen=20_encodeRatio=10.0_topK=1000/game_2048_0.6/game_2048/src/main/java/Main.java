import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i > 0 && board[i][j] == board[i - 1][j]) {
                        return false;
                    }
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j > 0 && board[i][j] == board[i][j - 1]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean moved = false;
            int[][] tempBoard = copyBoard(board);

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && spawnEnabled) {
                spawn();
            }

            return !Arrays.deepEquals(tempBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                column = compress(column);
                column = merge(column);
                for (int row = 0; row < 4; row++) {
                    if (column[row] != board[row][col]) {
                        moved = true;
                    }
                    board[row][col] = column[row];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                reverse(column);
                column = compress(column);
                column = merge(column);
                reverse(column);
                for (int row = 0; row < 4; row++) {
                    if (column[row] != board[row][col]) {
                        moved = true;
                    }
                    board[row][col] = column[row];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                board[row] = compress(board[row]);
                board[row] = merge(board[row]);
                if (!Arrays.equals(board[row], copyRow(row))) {
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                reverse(board[row]);
                board[row] = compress(board[row]);
                board[row] = merge(board[row]);
                reverse(board[row]);
                if (!Arrays.equals(board[row], copyRow(row))) {
                    moved = true;
                }
            }
            return moved;
        }

        private void spawn() {
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length == 0) {
                return;
            }
            int[] cell = emptyCells[rng.nextInt(emptyCells.length)];
            board[cell[0]][cell[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[16][2];
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[count++] = new int[]{i, j};
                    }
                }
            }
            return Arrays.copyOf(emptyCells, count);
        }

        private boolean isFull() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private int[] compress(int[] row) {
            int[] newRow = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (row[i] != 0) {
                    newRow[index++] = row[i];
                }
            }
            return newRow;
        }

        private int[] merge(int[] row) {
            for (int i = 0; i < 3; i++) {
                if (row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                }
            }
            return row;
        }

        private void reverse(int[] row) {
            for (int i = 0; i < 2; i++) {
                int temp = row[i];
                row[i] = row[3 - i];
                row[3 - i] = temp;
            }
        }

        private int[] copyRow(int row) {
            return Arrays.copyOf(board[row], 4);
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}