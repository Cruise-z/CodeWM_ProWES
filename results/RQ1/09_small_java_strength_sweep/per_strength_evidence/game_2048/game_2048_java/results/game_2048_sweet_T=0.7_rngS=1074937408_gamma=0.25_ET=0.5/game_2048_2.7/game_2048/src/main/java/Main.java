
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the board
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean isAvailableCell() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            if (!isAvailableCell()) {
                return;
            }
            int newValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = newValue;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(column, newColumn);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = newColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[BOARD_SIZE - 1 - r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(column, newColumn);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[BOARD_SIZE - 1 - r][c] = newColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                System.arraycopy(board[r], 0, row, 0, BOARD_SIZE);
                int[] newRow = compressAndMerge(row);
                changed |= !Arrays.equals(row, newRow);
                System.arraycopy(newRow, 0, board[r], 0, BOARD_SIZE);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                for (int c = 0; c < BOARD_SIZE; c++) {
                    row[c] = board[r][BOARD_SIZE - 1 - c];
                }
                int[] newRow = compressAndMerge(row);
                changed |= !Arrays.equals(row, newRow);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][BOARD_SIZE - 1 - c] = newRow[c];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (arr[i] != 0) {
                    compressed[index++] = arr[i];
                }
            }
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    compressed[i] *= 2;
                    score += compressed[i];
                    compressed[i + 1] = 0;
                    i++; // Skip the next cell as it has been merged
                }
            }
            index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (compressed[i] != 0) {
                    compressed[index++] = compressed[i];
                }
            }
            for (; index < BOARD_SIZE; index++) {
                compressed[index] = 0;
            }
            return compressed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}