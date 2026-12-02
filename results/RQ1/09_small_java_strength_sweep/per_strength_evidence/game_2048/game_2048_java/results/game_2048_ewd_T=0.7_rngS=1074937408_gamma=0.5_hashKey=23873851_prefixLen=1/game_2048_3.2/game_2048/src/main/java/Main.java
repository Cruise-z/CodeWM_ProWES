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

            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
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
                    if (originalBoard[i][j] != board[i][j]) {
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
                insertColumn(board, col, compressedColumn);
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(board, col);
                reverseArray(column);
                int[] compressedColumn = compressAndMerge(column);
                reverseArray(compressedColumn);
                insertColumn(board, col, compressedColumn);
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
        }

        private static int[] extractColumn(int[][] board, int colIndex) {
            int[] column = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                column[i] = board[i][colIndex];
            }
            return column;
        }

        private static void insertColumn(int[][] board, int colIndex, int[] column) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                board[i][colIndex] = column[i];
            }
        }

        private static void reverseArray(int[] arr) {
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

        private static int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            int i = 0;
            while (i < BOARD_SIZE) {
                if (arr[i] != 0) {
                    if (i < BOARD_SIZE - 1 && arr[i] == arr[i + 1]) {
                        compressed[index++] = arr[i] * 2;
                        score += arr[i] * 2;
                        i++; // Skip the next element as it is merged
                    } else {
                        compressed[index++] = arr[i];
                    }
                }
                i++;
            }
            return compressed;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}