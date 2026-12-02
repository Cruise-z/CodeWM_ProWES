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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (containsZero()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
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
            this.rng.setSeed(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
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
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length == 0) {
                return;
            }
            int index = rng.nextInt(emptyCells.length);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[emptyCells[index] / BOARD_SIZE][emptyCells[index] % BOARD_SIZE] = value;
        }

        private int[] getEmptyCells() {
            int[] result = new int[BOARD_SIZE * BOARD_SIZE];
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        result[count++] = i * BOARD_SIZE + j;
                    }
                }
            }
            return Arrays.copyOf(result, count);
        }

        private boolean containsZero() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] compressed = compressColumn(col);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressed[i] == compressed[i + 1] && compressed[i] != 0) {
                        compressed[i] *= 2;
                        compressed[i + 1] = 0;
                        score += compressed[i];
                        changed = true;
                    }
                }
                compressed = compressColumn(col);
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][col] != compressed[i]) {
                        changed = true;
                    }
                    board[i][col] = compressed[i];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] compressed = reverse(compressColumn(col));
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressed[i] == compressed[i + 1] && compressed[i] != 0) {
                        compressed[i] *= 2;
                        compressed[i + 1] = 0;
                        score += compressed[i];
                        changed = true;
                    }
                }
                compressed = reverse(compressColumn(col));
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][col] != compressed[i]) {
                        changed = true;
                    }
                    board[i][col] = compressed[i];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = compressRow(row);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressed[i] == compressed[i + 1] && compressed[i] != 0) {
                        compressed[i] *= 2;
                        compressed[i + 1] = 0;
                        score += compressed[i];
                        changed = true;
                    }
                }
                compressed = compressRow(row);
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[row][i] != compressed[i]) {
                        changed = true;
                    }
                    board[row][i] = compressed[i];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = reverse(compressRow(row));
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressed[i] == compressed[i + 1] && compressed[i] != 0) {
                        compressed[i] *= 2;
                        compressed[i + 1] = 0;
                        score += compressed[i];
                        changed = true;
                    }
                }
                compressed = reverse(compressColumn(row));
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[row][i] != compressed[i]) {
                        changed = true;
                    }
                    board[row][i] = compressed[i];
                }
            }
            return changed;
        }

        private int[] compressColumn(int col) {
            int[] result = new int[BOARD_SIZE];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (board[i][col] != 0) {
                    result[index++] = board[i][col];
                }
            }
            return result;
        }

        private int[] compressRow(int row) {
            int[] result = new int[BOARD_SIZE];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (board[row][i] != 0) {
                    result[index++] = board[row][i];
                }
            }
            return result;
        }

        private int[] reverse(int[] arr) {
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