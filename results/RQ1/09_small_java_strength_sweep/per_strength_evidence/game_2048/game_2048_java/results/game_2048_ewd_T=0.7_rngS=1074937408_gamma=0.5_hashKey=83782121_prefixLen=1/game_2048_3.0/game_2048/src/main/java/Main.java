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
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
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
            int[] emptyCells = getEmptyCells();
            int index = rng.nextInt(emptyCells.length);
            board[emptyCells[index] / BOARD_SIZE][emptyCells[index] % BOARD_SIZE] = value;
        }

        private int[] getEmptyCells() {
            int[] indices = new int[BOARD_SIZE * BOARD_SIZE];
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        indices[count++] = i * BOARD_SIZE + j;
                    }
                }
            }
            return Arrays.copyOf(indices, count);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = getCompressedColumn(col);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (column[i] == column[i + 1] && column[i] > 0) {
                        column[i] *= 2;
                        column[i + 1] = 0;
                        score += column[i];
                        i++;
                    }
                }
                if (!Arrays.equals(column, getBoardColumn(col))) {
                    changed = true;
                }
                setBoardColumn(col, column);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = reverse(getCompressedColumn(col));
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (column[i] == column[i + 1] && column[i] > 0) {
                        column[i] *= 2;
                        column[i + 1] = 0;
                        score += column[i];
                        i++;
                    }
                }
                if (!Arrays.equals(reverse(column), getBoardColumn(col))) {
                    changed = true;
                }
                setBoardColumn(col, reverse(column));
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = getCompressedRow(board[row]);
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressedRow[i] == compressedRow[i + 1] && compressedRow[i] > 0) {
                        compressedRow[i] *= 2;
                        compressedRow[i + 1] = 0;
                        score += compressedRow[i];
                        i++;
                    }
                }
                if (!Arrays.equals(compressedRow, board[row])) {
                    changed = true;
                }
                board[row] = compressedRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = reverse(getCompressedRow(board[row]));
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (compressedRow[i] == compressedRow[i + 1] && compressedRow[i] > 0) {
                        compressedRow[i] *= 2;
                        compressedRow[i + 1] = 0;
                        score += compressedRow[i];
                        i++;
                    }
                }
                if (!Arrays.equals(reverse(compressedRow), board[row])) {
                    changed = true;
                }
                board[row] = reverse(compressedRow);
            }
            return changed;
        }

        private int[] getBoardColumn(int col) {
            return Arrays.stream(board).mapToInt(row -> row[col]).toArray();
        }

        private void setBoardColumn(int col, int[] column) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                board[i][col] = column[i];
            }
        }

        private int[] getCompressedRow(int[] row) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int num : row) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }
            return compressed;
        }

        private int[] getCompressedColumn(int col) {
            return getCompressedRow(getBoardColumn(col));
        }

        private int[] reverse(int[] array) {
            return Arrays.stream(array).boxed()
                    .collect(Collectors.collectingAndThen(
                            Collectors.toList(),
                            list -> {
                                java.util.Collections.reverse(list);
                                return list.stream().mapToInt(i -> i).toArray();
                            }));
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}