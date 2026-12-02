
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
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
            if (isAnyCellZero()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                compressAndMerge(column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (column[r] != board[r][c]) {
                        changed = true;
                    }
                    board[r][c] = column[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                reverseArray(column);
                compressAndMerge(column);
                reverseArray(column);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (column[r] != board[r][c]) {
                        changed = true;
                    }
                    board[r][c] = column[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressAndMerge(board[r]);
                if (!Arrays.equals(board[r], new int[]{0, 0, 0, 0})) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                reverseArray(board[r]);
                compressAndMerge(board[r]);
                reverseArray(board[r]);
                if (!Arrays.equals(board[r], new int[]{0, 0, 0, 0})) {
                    changed = true;
                }
            }
            return changed;
        }

        private void compressAndMerge(int[] arr) {
            int pos = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (arr[i] != 0) {
                    if (pos < i && arr[pos] == arr[i]) {
                        arr[pos++] *= 2;
                        score += arr[pos - 1];
                        arr[i] = 0;
                    } else if (pos < i) {
                        arr[pos++] = arr[i];
                        arr[i] = 0;
                    } else {
                        pos++;
                    }
                }
            }
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = countEmptyCells();
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int emptyCell = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        if (board[r][c] == 0) {
                            if (emptyCell == index) {
                                board[r][c] = value;
                                return;
                            }
                            emptyCell++;
                        }
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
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

        private void reverseArray(int[] arr) {
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[BOARD_SIZE - 1 - i];
                arr[BOARD_SIZE - 1 - i] = temp;
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}