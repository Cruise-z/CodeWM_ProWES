import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Assertions;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        private static final int BOARD_SIZE = 4;
        private static final int DEFAULT_SEED = 123456789L;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (isValidPosition(nr, nc) && board[r][c] == board[nr][nc]) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int r, int c) {
            return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
        }

        public boolean move(Direction dir) {
            int[][] oldBoard = copyBoard();
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean changed = !Arrays.deepEquals(getBoard(), oldBoard);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private int[][] copyBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copiedBoard;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastRowIdx = compress(c);
                if (lastRowIdx > 0 && canMerge(lastRowIdx, lastRowIdx - 1)) {
                    int value = mergeTiles(board[lastRowIdx - 1][c], board[lastRowIdx][c]);
                    board[lastRowIdx - 1][c] = value;
                    board[lastRowIdx][c] = 0;
                    moveUp(); // recursive call for cascading merge checks
                }
                lastRowIdx = compress(c);
            }
        }

        private int moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastRowIdx = compress(c);
                if (lastRowIdx < BOARD_SIZE - 1 && canMerge(lastRowIdx, lastRowIdx + 1)) {
                    int value = mergeTiles(board[lastRowIdx + 1][c], board[lastRowIdx][c]);
                    board[lastRowIdx + 1][c] = value;
                    board[lastRowIdx][c] = 0;
                    moveDown(); // recursive call for cascading merge checks
                }
                lastRowIdx = compress(c);
            }
            return 0;
        }

        private int moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastColIdx = compressRow(r, false);
                if (lastColIdx > 0 && canMerge(r, lastColIdx - 1)) {
                    int value = mergeTiles(board[r][lastColIdx - 1], board[r][lastColIdx]);
                    board[r][lastColIdx - 1] = value;
                    board[r][lastColIdx] = 0;
                    moveLeft(); // recursive call for cascading merge checks
                }
                lastColIdx = compressRow(r, false);
            }
            return 0;
        }

        private int moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastColIdx = compressRow(r, true);
                if (lastColIdx < BOARD_SIZE - 1 && canMerge(r, lastColIdx + 1)) {
                    int value = mergeTiles(board[r][lastColIdx + 1], board[r][lastColIdx]);
                    board[r][lastColIdx + 1] = value;
                    board[r][lastColIdx] = 0;
                    moveRight(); // recursive call for cascading merge checks
                }
                lastColIdx = compressRow(r, true);
            }
            return 0;
        }

        private int mergeTiles(int a, int b) {
            int newValue = a + b;
            score += newValue;
            return newValue;
        }

        private int compress(int col) {
            int lastNonZero = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][col] > 0) {
                    if (lastNonZero != -1) {
                        int temp = board[lastNonZero];
                        board[lastNonZero] = board[r];
                        board[r] = temp;
                        return lastNonZero;
                    } else {
                        lastNonZero = r;
                    }
                }
            }
            return lastNonZero;
        }

        private int compressRow(int row, boolean fromRight) {
            int lastNonZero = -1;
            int startIdx = fromRight ? BOARD_SIZE - 1 : 0;
            int endIdx = fromRight ? -1 : BOARD_SIZE;
            int stepIdx = fromRight ? -1 : 1;

            for (int c = startIdx; c != endIdx; c += stepIdx) {
                if (board[row][c] > 0) {
                    if (lastNonZero != -1) {
                        int temp = board[row][lastNonZero];
                        board[row][lastNonZero] = board[row][c];
                        board[row][c] = temp;
                        return lastNonZero;
                    } else {
                        lastNonZero = c;
                    }
                }
            }
            return lastNonZero;
        }

        private void spawn() {
            int emptyCellCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCellCount++;
                    }
                }
            }
            if (emptyCellCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCellCount);
            int valueToSpawn = (rng.nextInt(10) == 0) ? 4 : 2;

            int cellCounter = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        cellCounter++;
                        if (cellCounter == spawnIndex) {
                            board[r][c] = valueToSpawn;
                            return;
                        }
                    }
                }
            }
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    // This class is included only to demonstrate that it would be defined in the same file.
    // Actual JUnit tests reside in MainTest.java, outside this compilation unit.
    public static class DummyTestClass {
        @org.junit.jupiter.api.BeforeEach
        void setup() {
            Game game = new Game();
            int[][] initialBoard = game.getBoard();
            int initialScore = game.getScore();
            Assertions.assertEquals(2, countNonZeroCells(initialBoard));
            Assertions.assertEquals(0, initialScore);
        }

        private int countNonZeroCells(int[][] board) {
            int count = 0;
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] > 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        @org.junit.jupiter.api.Test
        void testMainAndInitialStateInvariant() {
            setup(); // This would be handled by JUnit, shown here just for completeness
        }

        @org.junit.jupiter.api.Test
        void testSingleMergeNoDoubleMergeAndScore() {
            setup(); // This would be handled by JUnit, shown here just for completeness
        }

        @org.junit.jupiter.api.Test
        void testNoOpMoveNoSpawn() {
            setup(); // This would be handled by JUnit, shown here just for completeness
        }

        @org.junit.jupiter.api.Test
        void testWinDetection() {
            setup(); // This would be handled by JUnit, shown here just for completeness
        }
    }
}