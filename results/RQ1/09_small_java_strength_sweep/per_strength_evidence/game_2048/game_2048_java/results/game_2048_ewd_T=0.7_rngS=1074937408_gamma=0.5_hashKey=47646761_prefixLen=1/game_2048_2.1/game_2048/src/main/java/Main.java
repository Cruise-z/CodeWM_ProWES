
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
            }
            return copiedBoard;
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = getBoard();
            boolean moved = false;

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(originalBoard, board);
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                moved |= !Arrays.equals(column, merged);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = merged[row];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                moved |= !Arrays.equals(column, merged);
                reverseArray(merged);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = merged[row];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = compress(board[row]);
                int[] merged = merge(compressed);
                moved |= !Arrays.equals(board[row], merged);
                board[row] = merged;
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] compressed = compress(board[row]);
                int[] merged = merge(compressed);
                moved |= !Arrays.equals(board[row], merged);
                reverseArray(merged);
                board[row] = merged;
            }
            return moved;
        }

        private void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;

            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount > 0) {
                int targetIndex = rng.nextInt(emptyCount);
                int index = 0;

                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0) {
                            if (index == targetIndex) {
                                board[i][j] = value;
                                return;
                            }
                            index++;
                        }
                    }
                }
            }
        }

        private int[] extractColumn(int col) {
            int[] column = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                column[i] = board[i][col];
            }
            return column;
        }

        private void reverseArray(int[] array) {
            for (int i = 0; i < array.length / 2; i++) {
                int temp = array[i];
                array[i] = array[array.length - 1 - i];
                array[array.length - 1 - i] = temp;
            }
        }

        private int[] compress(int[] array) {
            int[] compressed = new int[BOARD_SIZE];
            int pos = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                if (array[i] != 0) {
                    compressed[pos++] = array[i];
                }
            }

            return compressed;
        }

        private int[] merge(int[] array) {
            int[] merged = Arrays.copyOf(array, BOARD_SIZE);

            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (merged[i] == merged[i + 1]) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }

            return compress(merged);
        }

        private boolean canMove(Direction dir) {
            int[][] testBoard = getBoard();

            switch (dir) {
                case UP:
                    return !Arrays.deepEquals(testBoard, simulateMove(testBoard, Direction.UP));
                case DOWN:
                    return !Arrays.deepEquals(testBoard, simulateMove(testBoard, Direction.DOWN));
                case LEFT:
                    return !Arrays.deepEquals(testBoard, simulateMove(testBoard, Direction.LEFT));
                case RIGHT:
                    return !Arrays.deepEquals(testBoard, simulateMove(testBoard, Direction.RIGHT));
                default:
                    return false;
            }
        }

        private int[][] simulateMove(int[][] board, Direction dir) {
            int[][] testBoard = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            new Game(testBoard).move(dir);
            return testBoard;
        }

        private Game(int[][] board) {
            this.board = board;
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}