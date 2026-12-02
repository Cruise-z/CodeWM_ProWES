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

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canTileMove(i, j)) {
                        return false;
                    }
                }
            }

            return true;
        }

        public boolean move(Direction dir) {
            int prevScore = this.score;
            int prevNonZeroTiles = countNonZeroTiles();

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

            if (prevNonZeroTiles < countNonZeroTiles()) {
                this.score = this.score - prevScore;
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
                throw new IllegalArgumentException("Board must be " + BOARD_SIZE + "x" + BOARD_SIZE);
            }

            this.spawnEnabled = enablePostMoveSpawn;
            this.score = 0;
            System.arraycopy(board, 0, this.board, 0, BOARD_SIZE);
        }

        public enum Direction {
            UP, DOWN, LEFT, RIGHT
        }

        // Helper methods
        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int emptyCells = countEmptyTiles();
            if (emptyCells == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private void moveUp() {
            transposeBoard();
            moveLeft();
            transposeBoard();
        }

        private void moveDown() {
            transposeBoard();
            moveRight();
            transposeBoard();
        }

        private void moveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] newRow = compressRow(new int[]{board[i][0], board[i][1], board[i][2], board[i][3]});
                board[i] = new int[]{newRow[0], newRow[1], newRow[2], newRow[3]};
                this.score = this.score + newRow[4]; // newRow[4] holds the score increment
            }
        }

        private void moveRight() {
            reverseBoardHorizontally();
            moveLeft();
            reverseBoardHorizontally();
        }

        // Compression and merging logic
        // Returns a new row and the score increment
        private int[] compressRow(int[] oldRow) {
            int[] newRow = new int[5]; // newRow[4] holds the score increment
            int index = 0;
            int i = 0;
            int j;

            while (i < BOARD_SIZE) {
                j = i;
                while (j + 1 < BOARD_SIZE && oldRow[j + 1] != 0 && oldRow[j] != 0 && oldRow[j] != oldRow[j + 1]) {
                    j++;
                }

                int count = (oldRow[j] != 0) ? Math.min(j + 1, BOARD_SIZE) - index : 0;
                for (int x = 0; x < count; x++) {
                    if (oldRow[i + x] != 0) {
                        if (index > 0 && newRow[index - 1] == oldRow[i + x]) {
                            newRow[index - 1] += newRow[index - 1];
                            newRow[4] += newRow[index - 1];
                        } else {
                            newRow[index] = oldRow[i + x];
                            index++;
                        }
                    }
                }
                i = j + 1;
            }

            return newRow;
        }

        // Helper methods for board transformation
        private void reverseBoardHorizontally() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int left = 0;
                int right = BOARD_SIZE - 1;
                while (left < right) {
                    int temp = board[i][left];
                    board[i][left++] = board[i][right];
                    board[i][right--] = temp;
                }
            }
        }

        private void transposeBoard() {
            int temp;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = i; j < BOARD_SIZE; j++) {
                    if (i != j) {
                        temp = board[j][i];
                        board[j][i] = board[i][j];
                        board[i][j] = temp;
                    }
                }
            }
        }

        // Helper method to count non-empty cells
        private int countNonZeroTiles() {
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell != 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        // Helper method to count empty tiles
        private int countEmptyTiles() {
            return BOARD_SIZE * BOARD_SIZE - countNonZeroTiles();
        }

        // Helper method to check if a tile can move
        private boolean canTileMove(int y, int x) {
            int currentValue = board[y][x];
            if (y - 1 >= 0 && board[y - 1][x] == currentValue) {
                return true;
            }
            if (y + 1 < BOARD_SIZE && board[y + 1][x] == currentValue) {
                return true;
            }
            if (x - 1 >= 0 && board[y][x - 1] == currentValue) {
                return true;
            }
            if (x + 1 < BOARD_SIZE && board[y][x + 1] == currentValue) {
                return true;
            }

            return false;
        }

    }

}