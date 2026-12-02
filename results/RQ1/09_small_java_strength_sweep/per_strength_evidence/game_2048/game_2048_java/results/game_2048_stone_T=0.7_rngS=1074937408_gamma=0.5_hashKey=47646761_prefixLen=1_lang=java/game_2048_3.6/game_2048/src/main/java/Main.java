import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(RANDOM_SEED);
            this.score = 0;
            this.spawnEnabled = true;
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
                    if (canMergeWith(i, j, Direction.UP) ||
                        canMergeWith(i, j, Direction.DOWN) ||
                        canMergeWith(i, j, Direction.LEFT) ||
                        canMergeWith(i, j, Direction.RIGHT)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int initialHash = Arrays.deepHashCode(board);

            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }

            if (Arrays.deepHashCode(board) != initialHash && spawnEnabled) {
                spawnTile();
            }

            return boardChanged;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCount);
            int emptyCellsFound = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (emptyCellsFound == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        emptyCellsFound++;
                    }
                }
            }
        }

        private boolean canMergeWith(int x, int y, Direction dir) {
            int newX = x + dir.getXOffset();
            int newY = y + dir.getYOffset();

            if (newX < 0 || newX >= BOARD_SIZE || newY < 0 || newY >= BOARD_SIZE) {
                return false;
            }

            return board[x][y] == board[newX][newY];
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

        private boolean compressLeft(int[] row) {
            int[] compressed = new int[BOARD_SIZE];
            int compressIndex = 0;

            for (int num : row) {
                if (num != 0) {
                    compressed[compressIndex++] = num;
                }
            }

            boolean changed = !Arrays.equals(row, compressed);
            System.arraycopy(compressed, 0, row, 0, BOARD_SIZE);
            return changed;
        }

        private boolean mergeLeft(int[] row) {
            boolean changed = false;

            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] != 0 && row[i] == row[i + 1]) {
                    row[i] *= 2;
                    row[i + 1] = 0;
                    score += row[i];
                    changed = true;
                }
            }

            return changed;
        }

        private boolean compressUp() {
            boolean changed = false;

            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];

                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }

                boolean compressChanged = compressLeft(column);
                boolean mergeChanged = mergeLeft(column);

                if (compressChanged || mergeChanged) {
                    changed = true;
                }

                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = column[row];
                }
            }

            return changed;
        }

        private boolean compressDown() {
            boolean changed = false;

            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];

                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[BOARD_SIZE - 1 - row][col];
                }

                boolean compressChanged = compressLeft(column);
                boolean mergeChanged = mergeLeft(column);

                if (compressChanged || mergeChanged) {
                    changed = true;
                }

                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[BOARD_SIZE - 1 - row][col] = column[row];
                }
            }

            return changed;
        }

        private boolean compressLeft() {
            boolean changed = false;

            for (int[] row : board) {
                boolean compressChanged = compressLeft(row);
                boolean mergeChanged = mergeLeft(row);
                if (compressChanged || mergeChanged) {
                    changed = true;
                }
            }

            return changed;
        }

        private boolean compressRight() {
            boolean changed = false;

            for (int[] row : board) {
                int[] reversedRow = Arrays.copyOf(row, BOARD_SIZE);
                reverseArray(reversedRow);

                boolean compressChanged = compressLeft(reversedRow);
                boolean mergeChanged = mergeLeft(reversedRow);

                if (compressChanged || mergeChanged) {
                    changed = true;
                }

                reverseArray(reversedRow);
                System.arraycopy(reversedRow, 0, row, 0, BOARD_SIZE);
            }

            return changed;
        }

        private void reverseArray(int[] array) {
            int n = array.length;
            for (int i = 0; i < n / 2; i++) {
                int temp = array[i];
                array[i] = array[n - 1 - i];
                array[n - 1 - i] = temp;
            }
        }

        private boolean moveUp() {
            return compressUp();
        }

        private boolean moveDown() {
            return compressDown();
        }

        private boolean moveLeft() {
            return compressLeft();
        }

        private boolean moveRight() {
            return compressRight();
        }
    }

    public static enum Direction {
        UP(-1, 0),
        DOWN(1, 0),
        LEFT(0, -1),
        RIGHT(0, 1);

        private final int xOffset;
        private final int yOffset;

        Direction(int xOffset, int yOffset) {
            this.xOffset = xOffset;
            this.yOffset = yOffset;
        }

        public int getXOffset() {
            return xOffset;
        }

        public int getYOffset() {
            return yOffset;
        }
    }
}