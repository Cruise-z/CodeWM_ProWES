import java.util.Random;

public class Main {
    private Main() {}

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;

        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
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
            if (countEmptyTiles() > 0) {
                return false;
            }
            return !canMove(Main.Direction.UP) && !canMove(Main.Direction.DOWN)
                    && !canMove(Main.Direction.LEFT) && !canMove(Main.Direction.RIGHT);
        }

        public boolean move(Main.Direction dir) {
            int[][] originalBoard = getBoard();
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

            if (boardChanged(originalBoard)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be a 4x4 matrix.");
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }

            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int emptyCells = countEmptyTiles();
            if (emptyCells == 0) {
                return;
            }

            int index = rng.nextInt(emptyCells);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;

            int count = -1;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        count++;
                        if (count == index) {
                            board[i][j] = spawnValue;
                            return;
                        }
                    }
                }
            }
        }

        private int countEmptyTiles() {
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean boardChanged(int[][] originalBoard) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != originalBoard[i][j]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(board, col);
                int[] compressedColumn = compressAndMerge(column);
                updateColumn(board, col, compressedColumn);
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(board, col);
                reverseArray(column);
                int[] compressedColumn = compressAndMerge(column);
                reverseArray(compressedColumn);
                updateColumn(board, col, compressedColumn);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowArr = board[row];
                int[] compressedRow = compressAndMerge(rowArr);
                System.arraycopy(compressedRow, 0, board[row], 0, BOARD_SIZE);
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] rowArr = board[row];
                reverseArray(rowArr);
                int[] compressedRow = compressAndMerge(rowArr);
                reverseArray(compressedRow);
                System.arraycopy(compressedRow, 0, board[row], 0, BOARD_SIZE);
            }
        }

        private boolean canMove(Main.Direction dir) {
            int[][] tempBoard = getBoard();
            return move(dir);
            /* restore the original board after the move check */
            setBoardFixture(tempBoard, false);
        }

        private void reverseArray(int[] arr) {
            int left = 0;
            int right = arr.length - 1;
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        private void compressAndShift(int[] arr) {
            int lastNonZeroIndex = -1;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (arr[i] != 0) {
                    lastNonZeroIndex++;
                    int temp = arr[lastNonZeroIndex];
                    arr[lastNonZeroIndex] = arr[i];
                    arr[i] = temp;
                }
            }
        }

        private void mergeTiles(int[] arr) {
            int index = 0;
            while (index < BOARD_SIZE - 1) {
                if (arr[index] != 0 && arr[index] == arr[index + 1]) {
                    arr[index] += arr[index + 1];
                    score += arr[index];
                    arr[index + 1] = 0;
                    index += 2;
                } else {
                    index++;
                }
            }
        }

        private int[] compressAndMerge(int[] arr) {
            int[] result = new int[BOARD_SIZE];
            System.arraycopy(arr, 0, result, 0, BOARD_SIZE);
            compressAndShift(result);
            mergeTiles(result);
            return result;
        }

        private void updateColumn(int[][] board, int col, int[] newColumnValues) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                board[row][col] = newColumnValues[row];
            }
        }

        private int[] extractColumn(int[][] board, int col) {
            int[] result = new int[BOARD_SIZE];
            for (int row = 0; row < BOARD_SIZE; row++) {
                result[row] = board[row][col];
            }
            return result;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}