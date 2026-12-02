import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copyBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copyBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copyBoard;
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            for (int dr = -1; dr <= 1; dr++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (Math.abs(dr + dc) == 1) {
                        int nr = r + dr;
                        int nc = c + dc;
                        if (isValidPosition(nr, nc) && board[nr][nc] == board[r][c]) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private boolean isValidPosition(int r, int c) {
            return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
        }

        public boolean move(Direction dir) {
            int[][] oldBoard = copyBoard(board);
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
            boolean changed = !Arrays.deepEquals(oldBoard, board);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copyBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copyBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copyBoard;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compress(c);
                merge(c);
                compress(c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                reverse(c);
                compress(c);
                merge(c);
                compress(c);
                reverse(c);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRow(r);
                mergeRow(r);
                compressRow(r);
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                reverseRow(r);
                compressRow(r);
                mergeRow(r);
                compressRow(r);
                reverseRow(r);
            }
        }

        private void compress(int col) {
            int lastNonZero = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][col] != 0) {
                    if (lastNonZero != -1 && lastNonZero != r - 1) {
                        board[lastNonZero + 1][col] = board[r][col];
                        board[r][col] = 0;
                        lastNonZero++;
                    } else {
                        lastNonZero = r;
                    }
                }
            }
        }

        private void compressRow(int row) {
            int lastNonZero = -1;
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (board[row][c] != 0) {
                    if (lastNonZero != -1 && lastNonZero != c - 1) {
                        board[row][lastNonZero + 1] = board[row][c];
                        board[row][c] = 0;
                        lastNonZero++;
                    } else {
                        lastNonZero = c;
                    }
                }
            }
        }

        private void merge(int col) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][col] == board[r + 1][col]) {
                    board[r][col] *= 2;
                    board[r + 1][col] = 0;
                    score += board[r][col];
                }
            }
        }

        private void mergeRow(int row) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[row][c] == board[row][c + 1]) {
                    board[row][c] *= 2;
                    board[row][c + 1] = 0;
                    score += board[row][c];
                }
            }
        }

        private void reverse(int col) {
            for (int r = 0; r < BOARD_SIZE / 2; r++) {
                int temp = board[r][col];
                board[r][col] = board[BOARD_SIZE - 1 - r][col];
                board[BOARD_SIZE - 1 - r][col] = temp;
            }
        }

        private void reverseRow(int row) {
            for (int c = 0; c < BOARD_SIZE / 2; c++) {
                int temp = board[row][c];
                board[row][c] = board[row][BOARD_SIZE - 1 - c];
                board[row][BOARD_SIZE - 1 - c] = temp;
            }
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;

            int indexCounter = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 && indexCounter == spawnIndex) {
                        board[r][c] = value;
                        return;
                    } else if (board[r][c] == 0) {
                        indexCounter++;
                    }
                }
            }
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}