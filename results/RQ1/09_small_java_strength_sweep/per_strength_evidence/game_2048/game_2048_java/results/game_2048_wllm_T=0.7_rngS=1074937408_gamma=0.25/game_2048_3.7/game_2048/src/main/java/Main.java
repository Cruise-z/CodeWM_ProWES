
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int WIN_THRESHOLD = 2048;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int SPAWN_FOUR_PROBABILITY = 10; // 1/10 chance for a 4

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            return deepCopy(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= WIN_THRESHOLD) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r + 1 < BOARD_SIZE && board[r][c] == board[r + 1][c])
                            || (c + 1 < BOARD_SIZE && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int originalScore = score;
            switch (dir) {
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
            }
            boolean changed = score > originalScore;
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<Integer> emptyIndices = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyIndices.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyIndices.isEmpty()) {
                int idx = emptyIndices.get(rng.nextInt(emptyIndices.size()));
                int value = (rng.nextInt(SPAWN_FOUR_PROBABILITY) == 0) ? 4 : 2;
                board[idx / BOARD_SIZE][idx % BOARD_SIZE] = value;
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowLeft(board[r]);
                mergeRowLeft(board[r]);
                compressRowLeft(board[r]);
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowRight(board[r]);
                mergeRowRight(board[r]);
                compressRowRight(board[r]);
            }
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnUp(board, c);
                mergeColumnUp(board, c);
                compressColumnUp(board, c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnDown(board, c);
                mergeColumnDown(board, c);
                compressColumnDown(board, c);
            }
        }

        private void compressRowLeft(int[] row) {
            int idx = 0;
            for (int r : row) {
                if (r != 0) {
                    row[idx++] = r;
                }
            }
            for (; idx < BOARD_SIZE; idx++) {
                row[idx] = 0;
            }
        }

        private void mergeRowLeft(int[] row) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    i++; // Skip next as it has already merged
                }
            }
        }

        private void compressRowRight(int[] row) {
            int idx = BOARD_SIZE - 1;
            for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                if (row[r] != 0) {
                    row[idx--] = row[r];
                }
            }
            for (; idx >= 0; idx--) {
                row[idx] = 0;
            }
        }

        private void mergeRowRight(int[] row) {
            for (int i = BOARD_SIZE - 1; i > 0; i--) {
                if (row[i] == row[i - 1] && row[i] != 0) {
                    row[i] += row[i - 1];
                    score += row[i];
                    row[i - 1] = 0;
                    i--; // Skip next as it has already merged
                }
            }
        }

        private void compressColumnUp(int[][] board, int c) {
            int idx = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][c] != 0) {
                    board[idx++][c] = board[r][c];
                }
            }
            for (; idx < BOARD_SIZE; idx++) {
                board[idx][c] = 0;
            }
        }

        private void mergeColumnUp(int[][] board, int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == board[r + 1][c] && board[r][c] != 0) {
                    board[r][c] += board[r + 1][c];
                    score += board[r][c];
                    board[r + 1][c] = 0;
                    r++; // Skip next as it has already merged
                }
            }
        }

        private void compressColumnDown(int[][] board, int c) {
            int idx = BOARD_SIZE - 1;
            for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                if (board[r][c] != 0) {
                    board[idx--][c] = board[r][c];
                }
            }
            for (; idx >= 0; idx--) {
                board[idx][c] = 0;
            }
        }

        private void mergeColumnDown(int[][] board, int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == board[r - 1][c] && board[r][c] != 0) {
                    board[r][c] += board[r - 1][c];
                    score += board[r][c];
                    board[r - 1][c] = 0;
                    r--; // Skip next as it has already merged
                }
            }
        }

        private int[][] deepCopy(int[][] matrix) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(matrix[r], 0, copy[r], 0, BOARD_SIZE);
            }
            return copy;
        }
    }

    public static enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }
}