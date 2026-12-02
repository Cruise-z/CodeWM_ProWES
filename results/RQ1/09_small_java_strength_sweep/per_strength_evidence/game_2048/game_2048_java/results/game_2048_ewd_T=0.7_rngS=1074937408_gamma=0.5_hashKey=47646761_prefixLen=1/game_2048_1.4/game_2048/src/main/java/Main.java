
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
                for (int tile : row) {
                    if (tile >= 2048) {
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
            int[][] originalBoard = deepCopy(board);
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
                spawnTile();
            }
            return !Arrays.deepEquals(originalBoard, board);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                changed |= !Arrays.equals(column, merged);
                setColumn(col, merged);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                reverseArray(merged);
                changed |= !Arrays.equals(column, merged);
                setColumn(col, merged);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = compress(board[row]);
                int[] merged = merge(compressed);
                changed |= !Arrays.equals(board[row], merged);
                board[row] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] compressed = compress(board[row]);
                int[] merged = merge(compressed);
                reverseArray(merged);
                changed |= !Arrays.equals(board[row], merged);
                board[row] = merged;
            }
            return changed;
        }

        private int[] extractColumn(int col) {
            int[] column = new int[BOARD_SIZE];
            for (int row = 0; row < BOARD_SIZE; row++) {
                column[row] = board[row][col];
            }
            return column;
        }

        private void setColumn(int col, int[] column) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                board[row][col] = column[row];
            }
        }

        private int[] compress(int[] row) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int num : row) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }
            return compressed;
        }

        private int[] merge(int[] row) {
            int[] merged = Arrays.copyOf(row, BOARD_SIZE);
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (merged[i] == merged[i + 1]) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return compress(merged);
        }

        private void reverseArray(int[] array) {
            int left = 0;
            int right = array.length - 1;
            while (left < right) {
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
                left++;
                right--;
            }
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int[] cell = emptyCells[rng.nextInt(emptyCells.length)];
                board[cell[0]][cell[1]] = value;
            }
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[getEmptyCellCount()][2];
            int index = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells[index++] = new int[]{r, c};
                    }
                }
            }
            return emptyCells;
        }

        private int getEmptyCellCount() {
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        public void reset() {
            boardClear();
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        private void boardClear() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMove(Direction dir) {
            int[][] originalBoard = deepCopy(board);
            boolean canMove = move(dir);
            boardCopy(originalBoard, this.board);
            return canMove;
        }

        private void boardCopy(int[][] source, int[][] destination) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(source[r], 0, destination[r], 0, BOARD_SIZE);
            }
        }

        private int[][] deepCopy(int[][] array) {
            int[][] copy = new int[array.length][];
            for (int i = 0; i < array.length; i++) {
                copy[i] = array[i].clone();
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}