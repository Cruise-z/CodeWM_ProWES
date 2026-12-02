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
                int[] column = extractColumn(col);
                int[] mergedColumn = mergeTiles(column);
                insertColumn(mergedColumn, col);
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] mergedColumn = mergeTiles(column);
                reverseArray(mergedColumn);
                insertColumn(mergedColumn, col);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] mergedRow = mergeTiles(board[row]);
                board[row] = mergedRow;
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] mergedRow = mergeTiles(board[row]);
                reverseArray(mergedRow);
                board[row] = mergedRow;
            }
        }

        private boolean canMove(Main.Direction dir) {
            int[][] originalBoard = getBoard();
            move(dir);
            boolean canMove = boardChanged(originalBoard);
            setBoardFixture(originalBoard, this.spawnEnabled);
            return canMove;
        }

        private int[] extractColumn(int colIndex) {
            int[] column = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                column[i] = board[i][colIndex];
            }
            return column;
        }

        private void insertColumn(int[] column, int colIndex) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                board[i][colIndex] = column[i];
            }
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

        private int[] mergeTiles(int[] tiles) {
            int[] compressedTiles = compressTiles(tiles);
            int[] mergedTiles = new int[BOARD_SIZE];
            int mergedIndex = 0;
            int i = 0;
            while (i < compressedTiles.length) {
                int current = compressedTiles[i];
                int next = (i + 1 < compressedTiles.length) ? compressedTiles[i + 1] : 0;
                if (current == next) {
                    mergedTiles[mergedIndex++] = current + next;
                    score += current + next;
                    i += 2;
                } else {
                    mergedTiles[mergedIndex++] = current;
                    i++;
                }
            }
            return mergedTiles;
        }

        private int[] compressTiles(int[] tiles) {
            int[] compressedTiles = new int[BOARD_SIZE];
            int index = 0;
            for (int tile : tiles) {
                if (tile != 0) {
                    compressedTiles[index++] = tile;
                }
            }
            return compressedTiles;
        }

        public enum Direction {
            UP, DOWN, LEFT, RIGHT
        }
    }
}