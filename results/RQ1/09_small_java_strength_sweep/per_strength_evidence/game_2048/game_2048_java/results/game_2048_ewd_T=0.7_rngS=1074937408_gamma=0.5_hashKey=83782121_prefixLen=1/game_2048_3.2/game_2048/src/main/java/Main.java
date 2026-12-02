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
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 1; j < BOARD_SIZE; j++) {
                    if (board[i][j] > 0 && (board[i][j - 1] == 0 || board[i][j] == board[i][j - 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = BOARD_SIZE - 2; j >= 0; j--) {
                    if (board[i][j] > 0 && (board[i][j + 1] == 0 || board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] > 0 && (board[i - 1][j] == 0 || board[i][j] == board[i - 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] > 0 && (board[i + 1][j] == 0 || board[i][j] == board[i + 1][j])) {
                        return true;
                    }
                }
            }
            return false;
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
                changed |= slideColumn(col);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                changed |= slideColumnReverse(col);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                changed |= slideRow(row);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                changed |= slideRowReverse(row);
            }
            return changed;
        }

        private boolean slideColumn(int column) {
            boolean changed = false;
            for (int i = 1; i < BOARD_SIZE; i++) {
                if (board[i][column] > 0) {
                    for (int j = 0; j < i; j++) {
                        if (board[j][column] == 0) {
                            board[j][column] = board[i][column];
                            board[i][column] = 0;
                            changed = true;
                        } else if (board[j][column] == board[i][column]) {
                            board[j][column] += board[i][column];
                            score += board[j][column];
                            board[i][column] = 0;
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideColumnReverse(int column) {
            boolean changed = false;
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                if (board[i][column] > 0) {
                    for (int j = BOARD_SIZE - 1; j > i; j--) {
                        if (board[j][column] == 0) {
                            board[j][column] = board[i][column];
                            board[i][column] = 0;
                            changed = true;
                        } else if (board[j][column] == board[i][column]) {
                            board[j][column] += board[i][column];
                            score += board[j][column];
                            board[i][column] = 0;
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideRow(int row) {
            boolean changed = false;
            for (int i = 1; i < BOARD_SIZE; i++) {
                if (board[row][i] > 0) {
                    for (int j = 0; j < i; j++) {
                        if (board[row][j] == 0) {
                            board[row][j] = board[row][i];
                            board[row][i] = 0;
                            changed = true;
                        } else if (board[row][j] == board[row][i]) {
                            board[row][j] += board[row][i];
                            score += board[row][j];
                            board[row][i] = 0;
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideRowReverse(int row) {
            boolean changed = false;
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                if (board[row][i] > 0) {
                    for (int j = BOARD_SIZE - 1; j > i; j--) {
                        if (board[row][j] == 0) {
                            board[row][j] = board[row][i];
                            board[row][i] = 0;
                            changed = true;
                        } else if (board[row][j] == board[row][i]) {
                            board[row][j] += board[row][i];
                            score += board[row][j];
                            board[row][i] = 0;
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private void spawn() {
            if (!containsZero()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(countZeroes());
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 && index-- == 0) {
                        board[i][j] = value;
                        return;
                    }
                }
            }
        }

        private int countZeroes() {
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
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}