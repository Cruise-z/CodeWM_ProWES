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

            if (boardEquals(originalBoard)) {
                return false;
            }

            if (spawnEnabled) {
                spawnTile();
            }

            return true;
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

            this.spawnEnabled = enablePostMoveSpawn;
            this.score = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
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

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compressAndMerge(column);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = reverse(compressAndMerge(reverse(column)));
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = compressAndMerge(board[row]);
                board[row] = compressedRow;
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = reverse(compressAndMerge(reverse(board[row])));
                board[row] = compressedRow;
            }
        }

        private boolean canMove(Main.Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);

            switch (dir) {
                case UP:
                    return tempGame.move(Main.Direction.UP);
                case DOWN:
                    return tempGame.move(Main.Direction.DOWN);
                case LEFT:
                    return tempGame.move(Main.Direction.LEFT);
                case RIGHT:
                    return tempGame.move(Main.Direction.RIGHT);
            }

            return false;
        }

        private boolean boardEquals(int[][] otherBoard) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != otherBoard[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = compressArray(arr);
            int[] merged = mergeArray(compressed);
            return compressArray(merged);
        }

        private int[] compressArray(int[] arr) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }
            return compressed;
        }

        private int[] mergeArray(int[] arr) {
            int[] merged = new int[BOARD_SIZE];
            int index = 0;
            int i = 0;
            while (i < BOARD_SIZE) {
                int current = arr[i];
                int count = 0;
                while (i < BOARD_SIZE && arr[i] == current) {
                    i++;
                    count++;
                }
                merged[index++] = count >= 2 ? current * 2 : current;
                if (count >= 2) {
                    score += current * 2;
                }
            }
            return merged;
        }

        private int[] reverse(int[] arr) {
            int[] reversed = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                reversed[BOARD_SIZE - 1 - i] = arr[i];
            }
            return reversed;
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
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}