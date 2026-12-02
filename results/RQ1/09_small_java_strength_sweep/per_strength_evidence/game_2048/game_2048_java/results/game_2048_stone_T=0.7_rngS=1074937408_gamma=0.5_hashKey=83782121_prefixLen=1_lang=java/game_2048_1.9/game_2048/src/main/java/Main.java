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
            if (hasEmptyCell()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (canMerge(r, c)) {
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
            int idx = rng.nextInt(emptyCells.length);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int row = emptyCells[idx] / BOARD_SIZE;
            int col = emptyCells[idx] % BOARD_SIZE;
            board[row][col] = value;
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

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMerge(int r, int c) {
            if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = getColumn(c);
                int[] compressed = compress(column);
                if (!Arrays.equals(compressed, column)) {
                    changed = true;
                }
                setColumn(c, compressed);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = reverse(getColumn(c));
                int[] compressed = reverse(compress(column));
                if (!Arrays.equals(compressed, column)) {
                    changed = true;
                }
                setColumn(c, compressed);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = board[r];
                int[] compressed = compress(row);
                if (!Arrays.equals(compressed, row)) {
                    changed = true;
                }
                board[r] = compressed;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = reverse(board[r]);
                int[] compressed = reverse(compress(row));
                if (!Arrays.equals(compressed, row)) {
                    changed = true;
                }
                board[r] = compressed;
            }
            return changed;
        }

        private int[] compress(int[] line) {
            int[] result = new int[line.length];
            int pos = 0;
            for (int i = 0; i < line.length; i++) {
                if (line[i] == 0) {
                    continue;
                }
                if (pos > 0 && result[pos - 1] == line[i]) {
                    result[pos - 1] *= 2;
                    score += result[pos - 1];
                } else {
                    result[pos] = line[i];
                    pos++;
                }
            }
            return result;
        }

        private int[] getColumn(int index) {
            int[] result = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                result[i] = board[i][index];
            }
            return result;
        }

        private void setColumn(int index, int[] column) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                board[i][index] = column[i];
            }
        }

        private int[] reverse(int[] array) {
            int[] result = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                result[i] = array[array.length - 1 - i];
            }
            return result;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}