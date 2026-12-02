
import java.util.Arrays;
import java.util.Random;

public class Main {

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(RANDOM_SEED);
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCellsCount = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return;
            }

            int targetIndex = rng.nextInt(emptyCellsCount);

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (--targetIndex == 0) {
                            board[i][j] = value;
                            return;
                        }
                    }
                }
            }
        }

        private void moveTilesLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZeroTileIndex = -1;
                int mergedIndex = -1;

                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] > 0) {
                        if (lastNonZeroTileIndex != -1 && board[i][lastNonZeroTileIndex] == board[i][j] && lastNonZeroTileIndex != mergedIndex) {
                            board[i][lastNonZeroTileIndex] += board[i][j];
                            score += board[i][lastNonZeroTileIndex];
                            board[i][j] = 0;
                            mergedIndex = lastNonZeroTileIndex;
                        } else {
                            if (++lastNonZeroTileIndex != j) {
                                board[i][lastNonZeroTileIndex] = board[i][j];
                                board[i][j] = 0;
                            }
                        }
                    }
                }
            }
        }

        private void transpose() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = i + 1; j < BOARD_SIZE; j++) {
                    int temp = board[i][j];
                    board[i][j] = board[j][i];
                    board[j][i] = temp;
                }
            }
        }

        private void reverseRows() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE / 2; j++) {
                    int temp = board[i][j];
                    board[i][j] = board[i][BOARD_SIZE - 1 - j];
                    board[i][BOARD_SIZE - 1 - j] = temp;
                }
            }
        }

        private void rotateClockwise() {
            transpose();
            reverseRows();
        }

        private void rotateAntiClockwise() {
            reverseRows();
            transpose();
        }

        private void rotate180Degrees() {
            rotateClockwise();
            rotateClockwise();
        }

        private void moveTilesRight() {
            rotate180Degrees();
            moveTilesLeft();
            rotate180Degrees();
        }

        private void moveTilesUp() {
            rotateAntiClockwise();
            moveTilesLeft();
            rotateClockwise();
        }

        private void moveTilesDown() {
            rotateClockwise();
            moveTilesLeft();
            rotateAntiClockwise();
        }

        private void moveTiles(Direction dir) {
            switch (dir) {
                case LEFT:
                    moveTilesLeft();
                    break;
                case RIGHT:
                    moveTilesRight();
                    break;
                case UP:
                    moveTilesUp();
                    break;
                case DOWN:
                    moveTilesDown();
                    break;
            }
        }

        private boolean boardChangedAfterMove(int[][] originalBoard) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (originalBoard[i][j] != board[i][j]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            int[][] originalBoard = deepCopy(board);
            moveTiles(dir);
            boolean changed = boardChangedAfterMove(originalBoard);
            boardCopy(board, originalBoard);
            return changed;
        }

        private void boardCopy(int[][] src, int[][] dest) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                dest[i] = Arrays.copyOf(src[i], BOARD_SIZE);
            }
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }

        private boolean anyMovesLeft() {
            for (Direction dir : Direction.values()) {
                if (canMove(dir)) {
                    return true;
                }
            }
            return false;
        }

        private boolean anyTileIs2048() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void initializeDefaultState() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = deepCopy(board);
            moveTiles(dir);
            if (spawnEnabled && boardChangedAfterMove(originalBoard)) {
                spawnTile();
            }
            return boardChangedAfterMove(originalBoard);
        }

        public boolean isWon() {
            return anyTileIs2048();
        }

        public boolean isLost() {
            return !anyMovesLeft() && !isWon();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || anySubArrayNotOfSizeFour(board)) {
                throw new IllegalArgumentException("Board must be a 4x4 array");
            }
            boardCopy(board, this.board);
            spawnEnabled = enablePostMoveSpawn;
            score = 0;
        }

        private boolean anySubArrayNotOfSizeFour(int[][] array) {
            for (int[] subarray : array) {
                if (subarray.length != BOARD_SIZE) {
                    return true;
                }
            }
            return false;
        }

        public int getScore() {
            return score;
        }

        public int[][] getBoard() {
            return deepCopy(board);
        }

        public void reset() {
            initializeDefaultState();
            spawnTile();
            spawnTile();
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}