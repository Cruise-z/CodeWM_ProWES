
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int WIN_THRESHOLD = 2048;
        private static final int SPAWN_PROBABILITY_OF_FOUR = 10; // 1/10 chance for 4 instead of 2
        private static final long DEFAULT_SEED = 123456789L;
        
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng = new Random(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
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
                    if (board[r][c] >= WIN_THRESHOLD) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 ||
                        (r > 0 && board[r][c] == board[r - 1][c]) ||
                        (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) ||
                        (c > 0 && board[r][c] == board[r][c - 1]) ||
                        (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case LEFT:
                    return swipeLeft();
                case RIGHT:
                    return swipeRight();
                case UP:
                    return swipeUp();
                case DOWN:
                    return swipeDown();
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean swipeLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                System.arraycopy(board[r], 0, row, 0, BOARD_SIZE);
                compress(row);
                mergeAndAccumulateScore(row);
                compress(row);
                moved |= updateRowIfChanged(r, row);
            }
            return moved;
        }

        private boolean swipeRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                System.arraycopy(board[r], 0, row, 0, BOARD_SIZE);
                invert(row);
                compress(row);
                mergeAndAccumulateScore(row);
                compress(row);
                invert(row);
                moved |= updateRowIfChanged(r, row);
            }
            return moved;
        }

        private boolean swipeUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                extractColumnToRow(c, column);
                compress(column);
                mergeAndAccumulateScore(column);
                compress(column);
                moved |= updateColumnIfChanged(c, column);
            }
            return moved;
        }

        private boolean swipeDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                extractColumnToRow(c, column);
                invert(column);
                compress(column);
                mergeAndAccumulateScore(column);
                compress(column);
                invert(column);
                moved |= updateColumnIfChanged(c, column);
            }
            return moved;
        }

        private boolean updateRowIfChanged(int row, int[] updatedRow) {
            boolean isChanged = !Arrays.equals(updatedRow, board[row]);
            if (isChanged) {
                System.arraycopy(updatedRow, 0, board[row], 0, BOARD_SIZE);
            }
            return isChanged;
        }

        private boolean updateColumnIfChanged(int col, int[] updatedColumn) {
            boolean isChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (updatedColumn[r] != board[r][col]) {
                    isChanged = true;
                    break;
                }
            }
            if (isChanged) {
                insertRowToColumn(updatedColumn, col);
            }
            return isChanged;
        }

        private void insertRowToColumn(int[] row, int col) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                board[r][col] = row[r];
            }
        }

        private void mergeAndAccumulateScore(int[] row) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    i++; // Skip next as merged
                }
            }
        }

        private void compress(int[] row) {
            for (int i = 0, j = 0; i < BOARD_SIZE; i++) {
                if (row[i] != 0) {
                    int temp = row[j];
                    row[j++] = row[i];
                    row[i] = temp;
                }
            }
        }

        private void invert(int[] array) {
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                int temp = array[i];
                array[i] = array[BOARD_SIZE - 1 - i];
                array[BOARD_SIZE - 1 - i] = temp;
            }
        }

        private void extractColumnToRow(int col, int[] row) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                row[r] = board[r][col];
            }
        }

        public void reset() {
            score = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
            spawnEnabled = true;
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>(BOARD_SIZE * BOARD_SIZE);
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int spawnPosition = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(SPAWN_PROBABILITY_OF_FOUR) == 0) ? 4 : 2;
                board[spawnPosition / BOARD_SIZE][spawnPosition % BOARD_SIZE] = value;
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}