
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(RANDOM_SEED);
            score = 0;
            spawnEnabled = true;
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
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int[][] originalBoard = deepCopy(board);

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

            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        private boolean canMove(Direction dir) {
            int[][] testBoard = deepCopy(board);
            Game testGame = new Game();
            testGame.board = testBoard;
            testGame.spawnEnabled = false;

            switch (dir) {
                case UP:
                    return testGame.moveUp();
                case DOWN:
                    return testGame.moveDown();
                case LEFT:
                    return testGame.moveLeft();
                case RIGHT:
                    return testGame.moveRight();
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                int[] finalColumn = compress(merged);
                changed |= !Arrays.equals(column, finalColumn);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = finalColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            rotateClockwise();
            rotateClockwise();
            boolean changed = moveUp();
            rotateClockwise();
            rotateClockwise();
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressed = compress(board[row]);
                int[] merged = merge(compressed);
                int[] finalRow = compress(merged);
                changed |= !Arrays.equals(board[row], finalRow);
                board[row] = finalRow;
            }
            return changed;
        }

        private boolean moveRight() {
            rotateClockwise();
            rotateClockwise();
            rotateClockwise();
            boolean changed = moveLeft();
            rotateClockwise();
            return changed;
        }

        private void rotateClockwise() {
            int[][] rotated = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    rotated[c][BOARD_SIZE - 1 - r] = board[r][c];
                }
            }
            System.arraycopy(rotated, 0, board, 0, BOARD_SIZE);
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCells = countEmptyCells();
            if (emptyCells == 0) return;

            int targetIndex = rng.nextInt(emptyCells);
            int index = 0;

            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (index == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
        }

        private void reset() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private int[] extractColumn(int col) {
            int[] column = new int[BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                column[r] = board[r][col];
            }
            return column;
        }

        private int[] compress(int[] tiles) {
            int[] compressed = new int[BOARD_SIZE];
            int j = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                if (tiles[i] != 0) {
                    compressed[j++] = tiles[i];
                }
            }
            return compressed;
        }

        private int[] merge(int[] tiles) {
            int[] merged = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                merged[i] = tiles[i];
            }
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (merged[i] == merged[i + 1]) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return merged;
        }

        private int countEmptyCells() {
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }
            return emptyCells;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copied = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(original[i], 0, copied[i], 0, BOARD_SIZE);
            }
            return copied;
        }
    }
}