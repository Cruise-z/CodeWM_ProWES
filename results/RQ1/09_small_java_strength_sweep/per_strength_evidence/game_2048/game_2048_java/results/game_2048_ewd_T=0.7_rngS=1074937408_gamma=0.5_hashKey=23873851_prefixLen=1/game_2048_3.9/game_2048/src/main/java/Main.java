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
            return !canCombineHorizontally() && !canCombineVertically();
        }

        public boolean move(Direction dir) {
            int originalScore = this.score;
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

            if (originalBoard.equals(this.getBoard())) {
                return false;
            }

            if (spawnEnabled) {
                spawnTile();
            }

            return originalScore != this.score;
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
                throw new IllegalArgumentException("Board must be 4x4");
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }

            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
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
                    if (board[i][j] == 0 && count++ == spawnIndex) {
                        board[i][j] = spawnValue;
                        return;
                    }
                }
            }
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void compressRowLeft(int[] row) {
            int[] newRow = new int[BOARD_SIZE];
            int index = 0;
            for (int num : row) {
                if (num != 0) {
                    newRow[index++] = num;
                }
            }
            System.arraycopy(newRow, 0, row, 0, BOARD_SIZE);
        }

        private void mergeRowLeft(int[] row) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] != 0 && row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    i++;
                }
            }
        }

        private void moveRowLeft(int[] row) {
            compressRowLeft(row);
            mergeRowLeft(row);
            compressRowLeft(row);
        }

        private void rotateBoard() {
            int[][] temp = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    temp[j][i] = board[BOARD_SIZE - 1 - i][j];
                }
            }
            System.arraycopy(temp, 0, board, 0, BOARD_SIZE);
        }

        private void rotateBoardRight() {
            int[][] temp = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    temp[j][i] = board[i][BOARD_SIZE - 1 - j];
                }
            }
            System.arraycopy(temp, 0, board, 0, BOARD_SIZE);
        }

        private void moveUp() {
            rotateBoardRight();
            moveRight();
            rotateBoardLeft();
        }

        private void moveDown() {
            rotateBoardLeft();
            moveRight();
            rotateBoardRight();
        }

        private void moveLeft() {
            int[] rowBuffer = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, rowBuffer, 0, BOARD_SIZE);
                moveRowLeft(rowBuffer);
                System.arraycopy(rowBuffer, 0, board[i], 0, BOARD_SIZE);
            }
        }

        private void moveRight() {
            int[] rowBuffer = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, rowBuffer, 0, BOARD_SIZE);
                reverseArray(rowBuffer);
                moveRowLeft(rowBuffer);
                reverseArray(rowBuffer);
                System.arraycopy(rowBuffer, 0, board[i], 0, BOARD_SIZE);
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

        private boolean canCombineHorizontally() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] != 0 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canCombineVertically() {
            rotateBoardRight();
            boolean canCombine = canCombineHorizontally();
            rotateBoardLeft();
            return canCombine;
        }

        public enum Direction {
            UP, DOWN, LEFT, RIGHT
        }
    }
}