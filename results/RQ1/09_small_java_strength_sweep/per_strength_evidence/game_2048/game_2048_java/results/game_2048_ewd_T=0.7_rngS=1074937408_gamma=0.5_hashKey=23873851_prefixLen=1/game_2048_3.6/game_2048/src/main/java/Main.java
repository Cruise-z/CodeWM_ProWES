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

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow > 0 && board[currentRow - 1][col] == 0) {
                            board[currentRow - 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow--;
                        }

                        if (lastMergedRow == -1 || lastMergedRow == currentRow || board[lastMergedRow][col] != board[currentRow][col]) {
                            lastMergedRow = currentRow;
                        } else {
                            board[lastMergedRow][col] += board[currentRow][col];
                            board[currentRow][col] = 0;
                            lastMergedRow = -1;
                            score += board[lastMergedRow][col];
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow < BOARD_SIZE - 1 && board[currentRow + 1][col] == 0) {
                            board[currentRow + 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow++;
                        }

                        if (lastMergedRow == -1 || lastMergedRow == currentRow || board[lastMergedRow][col] != board[currentRow][col]) {
                            lastMergedRow = currentRow;
                        } else {
                            board[lastMergedRow][col] += board[currentRow][col];
                            board[currentRow][col] = 0;
                            lastMergedRow = -1;
                            score += board[lastMergedRow][col];
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol > 0 && board[row][currentCol - 1] == 0) {
                            board[row][currentCol - 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol--;
                        }

                        if (lastMergedCol == -1 || lastMergedCol == currentCol || board[row][lastMergedCol] != board[row][currentCol]) {
                            lastMergedCol = currentCol;
                        } else {
                            board[row][lastMergedCol] += board[row][currentCol];
                            board[row][currentCol] = 0;
                            lastMergedCol = -1;
                            score += board[row][lastMergedCol];
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol < BOARD_SIZE - 1 && board[row][currentCol + 1] == 0) {
                            board[row][currentCol + 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol++;
                        }

                        if (lastMergedCol == -1 || lastMergedCol == currentCol || board[row][lastMergedCol] != board[row][currentCol]) {
                            lastMergedCol = currentCol;
                        } else {
                            board[row][lastMergedCol] += board[row][currentCol];
                            board[row][currentCol] = 0;
                            lastMergedCol = -1;
                            score += board[row][lastMergedCol];
                        }
                    }
                }
            }
        }

        private boolean boardChanged(int[][] original) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (original[i][j] != board[i][j]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Main.Direction dir) {
            int[][] backupBoard = getBoard();
            int backupScore = score;
            boolean canMove = move(dir);

            setBoardFixture(backupBoard, false);
            this.score = backupScore;

            return canMove;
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}