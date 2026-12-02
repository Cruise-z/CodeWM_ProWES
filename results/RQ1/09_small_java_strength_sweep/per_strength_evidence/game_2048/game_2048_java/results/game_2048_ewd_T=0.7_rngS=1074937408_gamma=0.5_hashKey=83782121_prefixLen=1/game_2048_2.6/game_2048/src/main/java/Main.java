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
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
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
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            if (!isAvailableCell()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(countEmptyCells());
            for (int i = 0; i < BOARD_SIZE * BOARD_SIZE; i++) {
                if (board[i / BOARD_SIZE][i % BOARD_SIZE] == 0 && index-- == 0) {
                    board[i / BOARD_SIZE][i % BOARD_SIZE] = value;
                    break;
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= moveColumn(c, 0, 1);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= moveColumn(c, BOARD_SIZE - 1, -1);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= moveRow(r, 0, 1);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= moveRow(r, BOARD_SIZE - 1, -1);
            }
            return changed;
        }

        private boolean moveColumn(int col, int start, int delta) {
            boolean changed = false;
            for (int i = start; 0 <= i && i < BOARD_SIZE; i += delta) {
                for (int j = i + delta; 0 <= j && j < BOARD_SIZE; j += delta) {
                    if (board[j][col] > 0) {
                        if (board[i][col] == board[j][col]) {
                            board[i][col] += board[j][col];
                            board[j][col] = 0;
                            score += board[i][col];
                            changed = true;
                            break;
                        } else if (board[i][col] == 0) {
                            board[i][col] = board[j][col];
                            board[j][col] = 0;
                            changed = true;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRow(int row, int start, int delta) {
            boolean changed = false;
            for (int i = start; 0 <= i && i < BOARD_SIZE; i += delta) {
                for (int j = i + delta; 0 <= j && j < BOARD_SIZE; j += delta) {
                    if (board[row][j] > 0) {
                        if (board[row][i] == board[row][j]) {
                            board[row][i] += board[row][j];
                            board[row][j] = 0;
                            score += board[row][i];
                            changed = true;
                            break;
                        } else if (board[row][i] == 0) {
                            board[row][i] = board[row][j];
                            board[row][j] = 0;
                            changed = true;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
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

        private int countEmptyCells() {
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            return count;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}