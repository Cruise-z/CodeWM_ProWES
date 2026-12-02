
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int DEFAULT_SEED = 123456789L;
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (isAnyCellZero() || isAnyMergePossible()) {
                return false;
            }
            return true;
        }

        private boolean isAnyCellZero() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isAnyMergePossible() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(newColumn, column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = newColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[BOARD_SIZE - r - 1] = board[r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(newColumn, column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = newColumn[BOARD_SIZE - r - 1];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= processRow(r, board[r]);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                for (int c = 0; c < BOARD_SIZE; c++) {
                    row[BOARD_SIZE - c - 1] = board[r][c];
                }
                changed |= processRow(r, row);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = row[BOARD_SIZE - c - 1];
                }
            }
            return changed;
        }

        private boolean processRow(int row, int[] rowArray) {
            int[] newRow = compressAndMerge(rowArray);
            boolean changed = !Arrays.equals(newRow, rowArray);
            for (int c = 0; c < BOARD_SIZE; c++) {
                board[row][c] = newRow[c];
            }
            return changed;
        }

        private int[] compressAndMerge(int[] row) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int value : row) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (index = 0; index < BOARD_SIZE - 1; index++) {
                if (compressed[index] == compressed[index + 1]) {
                    compressed[index] += compressed[index + 1];
                    score += compressed[index];
                    compressed[index + 1] = 0;
                    index++; // Skip the next cell as it's merged
                }
            }
            for (index = 0, int i = 0; i < BOARD_SIZE; i++) {
                if (compressed[i] != 0) {
                    compressed[index++] = compressed[i];
                }
            }
            for (; index < BOARD_SIZE; index++) {
                compressed[index] = 0;
            }
            return compressed;
        }

        public void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int emptyIndex = rng.nextInt(emptyCount);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int count = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        if (board[r][c] == 0) {
                            if (count == emptyIndex) {
                                board[r][c] = value;
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}