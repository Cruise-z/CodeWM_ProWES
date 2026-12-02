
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
                int[] row = compress(rowCopy(r));
                row = mergeLeft(row);
                setRow(r, row);
                moved |= Arrays.equals(rowCopy(r), row);
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = compress(reverse(rowCopy(r)));
                row = mergeLeft(row);
                setRow(r, reverse(row));
                moved |= Arrays.equals(reverse(rowCopy(r)), row);
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] col = compress(columnCopy(c));
                col = mergeLeft(col);
                setColumn(c, col);
                moved |= Arrays.equals(columnCopy(c), col);
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] col = compress(reverse(columnCopy(c)));
                col = mergeLeft(col);
                setColumn(c, reverse(col));
                moved |= Arrays.equals(reverse(columnCopy(c)), col);
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private int[] mergeLeft(int[] row) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] != 0 && row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    i++; // Skip next as it has already merged
                }
            }
            return row;
        }

        private int[] compress(int[] row) {
            List<Integer> nonZeroCells = new ArrayList<>(BOARD_SIZE);
            for (int cell : row) {
                if (cell != 0) nonZeroCells.add(cell);
            }
            for (int i = nonZeroCells.size(); i < BOARD_SIZE; i++) nonZeroCells.add(0);
            for (int i = 0; i < BOARD_SIZE; i++) row[i] = nonZeroCells.get(i);
            return row;
        }

        private int[] rowCopy(int rowNumber) {
            return board[rowNumber].clone();
        }

        private int[] columnCopy(int columnNumber) {
            int[] row = new int[BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) row[r] = board[r][columnNumber];
            return row;
        }

        private void setRow(int rowNumber, int[] row) {
            for (int r = 0; r < BOARD_SIZE; r++) board[rowNumber][r] = row[r];
        }

        private void setColumn(int columnNumber, int[] row) {
            for (int r = 0; r < BOARD_SIZE; r++) board[r][columnNumber] = row[r];
        }

        private static int[] reverse(int[] row) {
            for (int left = 0, right = row.length - 1; left < right; left++, right--) {
                int temp = row[left];
                row[left] = row[right];
                row[right] = temp;
            }
            return row;
        }

        private void spawnTile() {
            List<Integer> availableCells = new ArrayList<>(BOARD_SIZE * BOARD_SIZE);
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        availableCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!availableCells.isEmpty()) {
                int idx = rng.nextInt(availableCells.size());
                int cellNumber = availableCells.get(idx);
                int spawnedValue = (rng.nextInt(SPAWN_PROBABILITY_OF_FOUR) == 0) ? 4 : 2;
                board[cellNumber / BOARD_SIZE][cellNumber % BOARD_SIZE] = spawnedValue;
            }
        }

        public void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }
}