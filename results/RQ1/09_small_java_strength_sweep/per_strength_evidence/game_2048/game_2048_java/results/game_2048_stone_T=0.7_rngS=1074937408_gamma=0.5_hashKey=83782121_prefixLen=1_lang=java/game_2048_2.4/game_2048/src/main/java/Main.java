import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (isAvailableCell()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if ((c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) ||
                        (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                int row = emptyCells[index] / BOARD_SIZE;
                int col = emptyCells[index] % BOARD_SIZE;
                board[row][col] = value;
            }
        }

        private int[] getEmptyCells() {
            int[] result = new int[BOARD_SIZE * BOARD_SIZE];
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        result[count++] = r * BOARD_SIZE + c;
                    }
                }
            }
            return Arrays.copyOf(result, count);
        }

        private boolean isAvailableCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != merged[r]) {
                        changed = true;
                    }
                    board[r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] compressed = compress(reverseArray(column));
                int[] merged = reverseArray(merge(compressed));
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != merged[r]) {
                        changed = true;
                    }
                    board[r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = board[r];
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[r] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = board[r];
                int[] compressed = compress(reverseArray(row));
                int[] merged = reverseArray(merge(compressed));
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[r] = merged;
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[arr.length];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    result[index++] = num;
                }
            }
            return result;
        }

        private int[] merge(int[] arr) {
            int[] result = new int[arr.length];
            for (int i = 0; i < arr.length - 1; i++) {
                if (arr[i] == arr[i + 1] && arr[i] != 0) {
                    result[i] = arr[i] * 2;
                    score += arr[i] * 2;
                    i++;
                } else {
                    result[i] = arr[i];
                }
            }
            if (arr[arr.length - 1] != 0 && arr[arr.length - 1] != arr[arr.length - 2]) {
                result[arr.length - 1] = arr[arr.length - 1];
            }
            return result;
        }

        private int[] reverseArray(int[] arr) {
            int[] result = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                result[i] = arr[arr.length - 1 - i];
            }
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}