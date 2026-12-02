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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 && index-- == 0) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = getCompressedColumn(c, true);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (column[i] > 0 && column[i] == column[i + 1]) {
                        column[i] *= 2;
                        column[i + 1] = 0;
                        score += column[i];
                        i++;
                    }
                }
                changed |= setColumn(c, column);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = getCompressedColumn(c, false);
                for (int i = BOARD_SIZE - 1; i > 0; i--) {
                    if (column[i] > 0 && column[i] == column[i - 1]) {
                        column[i] *= 2;
                        column[i - 1] = 0;
                        score += column[i];
                        i--;
                    }
                }
                changed |= setColumn(c, column);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = getCompressedRow(r, true);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (row[i] > 0 && row[i] == row[i + 1]) {
                        row[i] *= 2;
                        row[i + 1] = 0;
                        score += row[i];
                        i++;
                    }
                }
                changed |= setRow(r, row);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = getCompressedRow(r, false);
                for (int i = BOARD_SIZE - 1; i > 0; i--) {
                    if (row[i] > 0 && row[i] == row[i - 1]) {
                        row[i] *= 2;
                        row[i - 1] = 0;
                        score += row[i];
                        i--;
                    }
                }
                changed |= setRow(r, row);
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

        private int[] getCompressedRow(int rowIndex, boolean toLeft) {
            int[] compressed = new int[BOARD_SIZE];
            int index = toLeft ? 0 : BOARD_SIZE - 1;
            for (int cell : board[rowIndex]) {
                if (cell != 0) {
                    compressed[index] = cell;
                    index += toLeft ? 1 : -1;
                }
            }
            return compressed;
        }

        private boolean setRow(int rowIndex, int[] row) {
            boolean changed = !Arrays.equals(board[rowIndex], row);
            System.arraycopy(row, 0, board[rowIndex], 0, BOARD_SIZE);
            return changed;
        }

        private int[] getCompressedColumn(int columnIndex, boolean toTop) {
            int[] compressed = new int[BOARD_SIZE];
            int index = toTop ? 0 : BOARD_SIZE - 1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][columnIndex] != 0) {
                    compressed[index] = board[r][columnIndex];
                    index += toTop ? 1 : -1;
                }
            }
            return compressed;
        }

        private boolean setColumn(int columnIndex, int[] column) {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][columnIndex] != column[r]) {
                    changed = true;
                }
                board[r][columnIndex] = column[r];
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