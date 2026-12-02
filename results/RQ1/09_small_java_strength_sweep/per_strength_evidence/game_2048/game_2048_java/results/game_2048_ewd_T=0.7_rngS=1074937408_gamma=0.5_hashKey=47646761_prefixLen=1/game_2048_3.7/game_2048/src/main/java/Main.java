
import java.util.Arrays;
import java.util.Random;

public class Main {

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(RANDOM_SEED);
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCellsCount = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (--spawnIndex == 0) {
                            board[i][j] = value;
                        }
                    }
                }
            }
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    copiedBoard[i][j] = board[i][j];
                }
            }
            return copiedBoard;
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
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    int currentValue = board[i][j];
                    if ((i > 0 && board[i - 1][j] == currentValue) || // Up
                        (j > 0 && board[i][j - 1] == currentValue) || // Left
                        (i < BOARD_SIZE - 1 && board[i + 1][j] == currentValue) || // Down
                        (j < BOARD_SIZE - 1 && board[i][j + 1] == currentValue)) { // Right
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean isFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void moveLine(int[] line) {
            int[] nonZeroElements = Arrays.stream(line).filter(n -> n != 0).toArray();

            for (int i = 0; i < nonZeroElements.length - 1; i++) {
                if (nonZeroElements[i] == nonZeroElements[i + 1]) {
                    nonZeroElements[i] *= 2;
                    score += nonZeroElements[i];
                    nonZeroElements[i + 1] = 0;
                }
            }

            int[] compressedLine = Arrays.stream(nonZeroElements)
                                           .filter(n -> n != 0)
                                           .toArray();

            for (int i = 0; i < BOARD_SIZE; i++) {
                line[i] = i < compressedLine.length ? compressedLine[i] : 0;
            }
        }

        private void rotateClockwise() {
            int[][] rotated = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    rotated[j][BOARD_SIZE - i - 1] = board[i][j];
                }
            }
            board = rotated;
        }

        private void rotateCounterClockwise() {
            int[][] rotated = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    rotated[BOARD_SIZE - j - 1][i] = board[i][j];
                }
            }
            board = rotated;
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = deepCopy(board);
            int initialScore = score;

            switch (dir) {
                case UP:
                    rotateClockwise();
                    rotateClockwise();
                    rotateClockwise();
                    moveUpOrDown(true);
                    rotateClockwise();
                    break;
                case DOWN:
                    rotateClockwise();
                    moveUpOrDown(true);
                    rotateClockwise();
                    rotateClockwise();
                    rotateClockwise();
                    break;
                case LEFT:
                    moveUpOrDown(true);
                    break;
                case RIGHT:
                    rotateClockwise();
                    rotateClockwise();
                    moveUpOrDown(true);
                    rotateClockwise();
                    rotateClockwise();
                    break;
            }

            if (!arraysDeepEquals(originalBoard, board)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            score = initialScore;
            return false;
        }

        private void moveUpOrDown(boolean moveUp) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] currentColumn = extractColumn(col, moveUp);
                moveLine(currentColumn);
                updateColumnFromRow(col, currentColumn, moveUp);
            }
        }

        private void updateColumnFromRow(int col, int[] currentRow, boolean updateColumnFromTop) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int rowIndex = updateColumnFromTop ? i : (BOARD_SIZE - i - 1);
                board[rowIndex][col] = currentRow[i];
            }
        }

        private int[] extractColumn(int col, boolean fromTop) {
            int[] extractedColumn = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                int rowIndex = fromTop ? i : (BOARD_SIZE - i - 1);
                extractedColumn[i] = board[rowIndex][col];
            }
            return extractedColumn;
        }

        private static boolean arraysDeepEquals(int[][] array1, int[][] array2) {
            if (array1.length != array2.length || array1[0].length != array2[0].length) {
                return false;
            }
            for (int i = 0; i < array1.length; i++) {
                for (int j = 0; j < array1[i].length; j++) {
                    if (array1[i][j] != array2[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private static int[][] deepCopy(int[][] originalArray) {
            int[][] copiedArray = new int[originalArray.length][];
            for (int i = 0; i < originalArray.length; i++) {
                copiedArray[i] = Arrays.copyOf(originalArray[i], originalArray[i].length);
            }
            return copiedArray;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    this.board[i][j] = board[i][j];
                }
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}