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
            if (isMovePossible()) {
                return false;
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
            this.rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = board[i].clone();
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                board[emptyCells[index] / BOARD_SIZE][emptyCells[index] % BOARD_SIZE] = value;
            }
        }

        private int[] getEmptyCells() {
            int[] cells = new int[BOARD_SIZE * BOARD_SIZE];
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        cells[count++] = i * BOARD_SIZE + j;
                    }
                }
            }
            return Arrays.copyOf(cells, count);
        }

        private boolean isMovePossible() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 ||
                        (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) ||
                        (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                int[] compressed = compress(column);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    changed |= (board[row][col] != compressed[row]);
                    board[row][col] = compressed[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                reverseArray(column);
                int[] compressed = compress(column);
                reverseArray(compressed);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    changed |= (board[row][col] != compressed[row]);
                    board[row][col] = compressed[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = compress(board[row]);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    changed |= (board[row][col] != compressed[col]);
                    board[row][col] = compressed[col];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] compressed = compress(board[row]);
                reverseArray(compressed);
                for (int col = 0; col < BOARD_SIZE; col++) {
                    changed |= (board[row][col] != compressed[col]);
                    board[row][col] = compressed[col];
                }
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[arr.length];
            int index = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] > 0) {
                    if (index > 0 && result[index - 1] == arr[i]) {
                        result[index - 1] += arr[i];
                        score += result[index - 1];
                    } else {
                        result[index++] = arr[i];
                    }
                }
            }
            return result;
        }

        private void reverseArray(int[] arr) {
            int left = 0;
            int right = arr.length - 1;
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}