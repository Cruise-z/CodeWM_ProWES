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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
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

        private void spawn() {
            if (!containsZero()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(countZeroCells());
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 && --index == -1) {
                        board[i][j] = value;
                        return;
                    }
                }
            }
        }

        private int countZeroCells() {
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                changed |= slideColumnUp(col);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                changed |= slideColumnDown(col);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                changed |= slideRowLeft(row);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                changed |= slideRowRight(row);
            }
            return changed;
        }

        private boolean slideColumnUp(int col) {
            boolean changed = false;
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = i; j > 0; j--) {
                    if (board[j - 1][col] == 0) {
                        board[j - 1][col] = board[j][col];
                        board[j][col] = 0;
                        changed = true;
                    } else if (board[j - 1][col] == board[j][col]) {
                        board[j - 1][col] *= 2;
                        board[j][col] = 0;
                        score += board[j - 1][col];
                        changed = true;
                        break;
                    } else {
                        break;
                    }
                }
            }
            return changed;
        }

        private boolean slideColumnDown(int col) {
            boolean changed = false;
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = i; j < BOARD_SIZE - 1; j++) {
                    if (board[j + 1][col] == 0) {
                        board[j + 1][col] = board[j][col];
                        board[j][col] = 0;
                        changed = true;
                    } else if (board[j + 1][col] == board[j][col]) {
                        board[j + 1][col] *= 2;
                        board[j][col] = 0;
                        score += board[j + 1][col];
                        changed = true;
                        break;
                    } else {
                        break;
                    }
                }
            }
            return changed;
        }

        private boolean slideRowLeft(int row) {
            boolean changed = false;
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = i; j > 0; j--) {
                    if (board[row][j - 1] == 0) {
                        board[row][j - 1] = board[row][j];
                        board[row][j] = 0;
                        changed = true;
                    } else if (board[row][j - 1] == board[row][j]) {
                        board[row][j - 1] *= 2;
                        board[row][j] = 0;
                        score += board[row][j - 1];
                        changed = true;
                        break;
                    } else {
                        break;
                    }
                }
            }
            return changed;
        }

        private boolean slideRowRight(int row) {
            boolean changed = false;
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = i; j < BOARD_SIZE - 1; j++) {
                    if (board[row][j + 1] == 0) {
                        board[row][j + 1] = board[row][j];
                        board[row][j] = 0;
                        changed = true;
                    } else if (board[row][j + 1] == board[row][j]) {
                        board[row][j + 1] *= 2;
                        board[row][j] = 0;
                        score += board[row][j + 1];
                        changed = true;
                        break;
                    } else {
                        break;
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}