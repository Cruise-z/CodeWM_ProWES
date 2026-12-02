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
            if (containsZero() || canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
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
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                int row = emptyCells[index] / BOARD_SIZE;
                int col = emptyCells[index] % BOARD_SIZE;
                this.board[row][col] = value;
            }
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

        private boolean canMoveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 1; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j - 1] == 0 || board[i][j] == board[i][j - 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = BOARD_SIZE - 2; j >= 0; j--) {
                    if (board[i][j] != 0 && (board[i][j + 1] == 0 || board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i - 1][j] == 0 || board[i][j] == board[i - 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i + 1][j] == 0 || board[i][j] == board[i + 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] column = new int[BOARD_SIZE];
                for (int i = 0; i < BOARD_SIZE; i++) {
                    column[i] = board[i][j];
                }
                int[] compressed = compress(column);
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][j] != compressed[i]) {
                        changed = true;
                    }
                    board[i][j] = compressed[i];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] column = new int[BOARD_SIZE];
                for (int i = 0; i < BOARD_SIZE; i++) {
                    column[i] = board[i][j];
                }
                int[] compressed = reverse(compress(reverse(column)));
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][j] != compressed[i]) {
                        changed = true;
                    }
                    board[i][j] = compressed[i];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] compressed = compress(board[i]);
                if (!Arrays.equals(board[i], compressed)) {
                    changed = true;
                }
                board[i] = compressed;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] compressed = reverse(compress(reverse(board[i])));
                if (!Arrays.equals(board[i], compressed)) {
                    changed = true;
                }
                board[i] = compressed;
            }
            return changed;
        }

        private int[] compress(int[] line) {
            int[] result = new int[BOARD_SIZE];
            int nonZeroIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (line[i] != 0) {
                    result[nonZeroIndex++] = line[i];
                }
            }
            for (int i = 0; i < nonZeroIndex - 1; i++) {
                if (result[i] == result[i + 1]) {
                    result[i] *= 2;
                    score += result[i];
                    result[++i] = 0;
                }
            }
            return result;
        }

        private int[] reverse(int[] line) {
            int[] reversed = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                reversed[BOARD_SIZE - 1 - i] = line[i];
            }
            return reversed;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}