
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final int[][] board;
        private final Random rng;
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
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = deepCopy(board);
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
            boolean boardChanged = !Arrays.deepEquals(originalBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                int[] merged = merge(column);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = merged[row];
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] merged = merge(column);
                reverseArray(merged);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = merged[row];
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] merged = merge(board[row]);
                board[row] = merged;
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowCopy = board[row];
                reverseArray(rowCopy);
                int[] merged = merge(rowCopy);
                reverseArray(merged);
                board[row] = merged;
            }
        }

        private void reverseArray(int[] arr) {
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
        }

        private int[] extractColumn(int col) {
            int[] column = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                column[i] = board[i][col];
            }
            return column;
        }

        private int[] merge(int[] line) {
            int[] merged = new int[BOARD_SIZE];
            int pos = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (line[i] != 0) {
                    if (pos > 0 && merged[pos - 1] == line[i]) {
                        merged[pos - 1] += line[i];
                        score += merged[pos - 1];
                    } else {
                        merged[pos++] = line[i];
                    }
                }
            }
            return merged;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int targetCell = rng.nextInt(emptyCells);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (--targetCell < 0) {
                            board[i][j] = value;
                            return;
                        }
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            int[][] originalBoard = deepCopy(board);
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
            boolean canMove = !Arrays.deepEquals(originalBoard, board);
            board = deepCopy(originalBoard);
            return canMove;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(original[i], 0, copy[i], 0, BOARD_SIZE);
            }
            return copy;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }
}