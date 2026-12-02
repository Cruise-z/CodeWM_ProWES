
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
                if (!Arrays.equals(compress(rowCopy(r)), mergeLeft(rowCopy(r)))) {
                    moved = true;
                    score += sumMergedValues(row);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = compress(rowCopy(r));
                row = mergeRight(row);
                setRow(r, row);
                if (!Arrays.equals(compress(rowCopy(r)), mergeRight(rowCopy(r)))) {
                    moved = true;
                    score += sumMergedValues(row);
                }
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
                if (!Arrays.equals(compress(columnCopy(c)), mergeLeft(columnCopy(c)))) {
                    moved = true;
                    score += sumMergedValues(col);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] col = compress(columnCopy(c));
                col = mergeRight(col);
                setColumn(c, col);
                if (!Arrays.equals(compress(columnCopy(c)), mergeRight(columnCopy(c)))) {
                    moved = true;
                    score += sumMergedValues(col);
                }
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
                    row[i + 1] = 0;
                    i++; // Skip next as the result of merging
                }
            }
            return row;
        }

        private int[] mergeRight(int[] row) {
            for (int i = BOARD_SIZE - 1; i > 0; i--) {
                if (row[i] != 0 && row[i] == row[i - 1]) {
                    row[i] += row[i - 1];
                    row[i - 1] = 0;
                    i--; // Skip next as the result of merging
                }
            }
            return row;
        }

        private int[] rowCopy(int row) {
            return board[row].clone();
        }

        private void setRow(int row, int[] rowData) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                board[row][col] = rowData[col];
            }
        }

        private int[] columnCopy(int col) {
            int[] rowData = new int[BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                rowData[r] = board[r][col];
            }
            return rowData;
        }

        private void setColumn(int col, int[] rowData) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                board[r][col] = rowData[r];
            }
        }

        private static int[] compress(int[] row) {
            List<Integer> nonZeroNumbers = new ArrayList<>();
            for (int number : row) {
                if (number != 0) nonZeroNumbers.add(number);
            }
            for (int i = 0; i < BOARD_SIZE - nonZeroNumbers.size(); i++) {
                nonZeroNumbers.add(0);
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                row[r] = nonZeroNumbers.get(r);
            }
            return row;
        }

        private static int sumMergedValues(int[] row) {
            int sum = 0;
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (row[r] != 0 && row[r] == row[r + 1]) {
                    sum += row[r] + row[r + 1];
                }
            }
            return sum;
        }

        private boolean spawnTile() {
            List<Integer> availableCells = new ArrayList<>(BOARD_SIZE * BOARD_SIZE);
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        availableCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (availableCells.isEmpty()) {
                return false;
            }
            int emptyCellIndex = availableCells.get(rng.nextInt(availableCells.size()));
            board[emptyCellIndex / BOARD_SIZE][emptyCellIndex % BOARD_SIZE] = (rng.nextInt(SPAWN_PROBABILITY_OF_FOUR) == 0) ? 4 : 2;
            return true;
        }

        public void reset() {
            score = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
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
        UP, DOWN, LEFT, RIGHT
    }
}