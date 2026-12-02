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
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            return deepCopy(board);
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
            return !canMove();
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            int[][] rotatedBoard = rotate(board, dir);
            for (int i = 0; i < BOARD_SIZE; i++) {
                changed |= processRow(rotatedBoard[i]);
            }
            restoreRotation(board, rotatedBoard, dir);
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
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawn();
            spawn();
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                int cell = emptyCells[index];
                this.board[cell / BOARD_SIZE][cell % BOARD_SIZE] = value;
            }
        }

        private boolean canMove() {
            for (Direction dir : Direction.values()) {
                if (move(dir)) {
                    setBoardFixture(getBoard(), true); // Reset to previous board
                    return true;
                }
            }
            return false;
        }

        private boolean processRow(int[] row) {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE - 1; ) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    score += row[i] + row[i + 1];
                    row[i] += row[i + 1];
                    row[i + 1] = 0;
                    changed = true;
                }
                if (row[i] == 0 && row[i + 1] != 0) {
                    row[i] = row[i + 1];
                    row[i + 1] = 0;
                    changed = true;
                }
                if (row[i] != 0) {
                    i++;
                }
            }
            return changed;
        }

        private int[][] rotate(int[][] board, Direction dir) {
            int[][] rotatedBoard = deepCopy(board);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    switch (dir) {
                        case UP:
                            break;
                        case DOWN:
                            rotatedBoard[i][j] = board[BOARD_SIZE - 1 - i][j];
                            break;
                        case LEFT:
                            break;
                        case RIGHT:
                            rotatedBoard[i][j] = board[i][BOARD_SIZE - 1 - j];
                            break;
                    }
                }
            }
            return rotatedBoard;
        }

        private void restoreRotation(int[][] board, int[][] rotatedBoard, Direction dir) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    switch (dir) {
                        case UP:
                            board[i][j] = rotatedBoard[i][j];
                            break;
                        case DOWN:
                            board[BOARD_SIZE - 1 - i][j] = rotatedBoard[i][j];
                            break;
                        case LEFT:
                            board[i][j] = rotatedBoard[i][j];
                            break;
                        case RIGHT:
                            board[i][BOARD_SIZE - 1 - j] = rotatedBoard[i][j];
                            break;
                    }
                }
            }
        }

        private int[] getEmptyCells() {
            return Arrays.stream(board)
                    .flatMapToInt(Arrays::stream)
                    .boxed()
                    .reduce(new int[] {}, (acc, val) -> val == 0 ? append(acc, getLinearIndex(val), 1) : acc, this::combine);
        }

        private int[] append(int[] arr, int value, int sizeIncrement) {
            if (arr.length < sizeIncrement) {
                return Arrays.copyOf(arr, arr.length + sizeIncrement);
            }
            arr[arr.length - sizeIncrement] = value;
            return arr;
        }

        private int[] combine(int[] arr1, int[] arr2, int sizeIncrement) {
            return Arrays.copyOfRange(arr1, 0, arr1.length - sizeIncrement);
        }

        private int getLinearIndex(int val) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == val) {
                        return i * BOARD_SIZE + j;
                    }
                }
            }
            return -1; // Should never reach here if val exists in board
        }

        private static int[][] deepCopy(int[][] array) {
            return Arrays.stream(array).map(int[]::clone).toArray(int[][]::new);
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}