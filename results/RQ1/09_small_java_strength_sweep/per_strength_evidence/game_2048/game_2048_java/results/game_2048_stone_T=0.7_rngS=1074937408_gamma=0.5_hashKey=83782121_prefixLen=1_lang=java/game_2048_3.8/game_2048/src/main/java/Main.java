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
            if (isAnyCellZero() || canMergeHorizontallyOrVertically()) {
                return false;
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
                spawnOneTile();
            }
            return changed;
        }

        public void reset() {
            this.rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(this.board[i], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size.");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int randomIndex = rng.nextInt(emptyCells.length);
                int rowIndex = emptyCells[randomIndex] / BOARD_SIZE;
                int colIndex = emptyCells[randomIndex] % BOARD_SIZE;
                this.board[rowIndex][colIndex] = value;
            }
        }

        private int[] getEmptyCells() {
            int[] emptyCells = new int[BOARD_SIZE * BOARD_SIZE];
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (this.board[i][j] == 0) {
                        emptyCells[count++] = i * BOARD_SIZE + j;
                    }
                }
            }
            return Arrays.copyOf(emptyCells, count);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compress(column);
                if (!Arrays.equals(compressedColumn, column)) {
                    changed = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                reverseArray(column);
                int[] compressedColumn = compress(column);
                reverseArray(compressedColumn);
                if (!Arrays.equals(compressedColumn, column)) {
                    changed = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = compress(board[row]);
                if (!Arrays.equals(compressedRow, board[row])) {
                    changed = true;
                }
                board[row] = compressedRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] compressedRow = compress(board[row]);
                reverseArray(compressedRow);
                if (!Arrays.equals(compressedRow, board[row])) {
                    changed = true;
                }
                board[row] = compressedRow;
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] compressed = new int[arr.length];
            int fillPos = 0;
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != 0) {
                    if (fillPos > 0 && arr[fillPos - 1] == arr[i]) {
                        compressed[fillPos - 1] *= 2;
                        this.score += compressed[fillPos - 1];
                    } else {
                        compressed[fillPos++] = arr[i];
                    }
                }
            }
            return compressed;
        }

        private void reverseArray(int[] arr) {
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
        }

        private boolean isAnyCellZero() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMergeHorizontallyOrVertically() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}