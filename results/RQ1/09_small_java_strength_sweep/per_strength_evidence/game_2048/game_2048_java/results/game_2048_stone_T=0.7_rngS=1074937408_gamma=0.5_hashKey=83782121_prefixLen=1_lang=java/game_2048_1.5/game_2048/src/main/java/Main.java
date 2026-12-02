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
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int[] emptyCells = new int[BOARD_SIZE * BOARD_SIZE];
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells[emptyCount++] = r * BOARD_SIZE + c;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            board[emptyCells[index] / BOARD_SIZE][emptyCells[index] % BOARD_SIZE] = value;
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
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] compressedColumn = compress(column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != compressedColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = compressedColumn[r];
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
                int[] reversedColumn = reverse(compress(reverse(column)));
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != reversedColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = reversedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] compressedRow = compress(board[r]);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != compressedRow[c]) {
                        changed = true;
                    }
                    board[r][c] = compressedRow[c];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] reversedRow = reverse(compress(reverse(board[r])));
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != reversedRow[c]) {
                        changed = true;
                    }
                    board[r][c] = reversedRow[c];
                }
            }
            return changed;
        }

        private int[] compress(int[] row) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (row[i] != 0) {
                    if (index > 0 && compressed[index - 1] == row[i]) {
                        compressed[index - 1] *= 2;
                        score += compressed[index - 1];
                    } else {
                        compressed[index++] = row[i];
                    }
                }
            }
            return compressed;
        }

        private int[] reverse(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[i] = array[array.length - 1 - i];
            }
            return reversed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}