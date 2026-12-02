
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint: Constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            return Arrays.stream(board)
                         .map(int[]::clone)
                         .toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves)
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition)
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMergeAt(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move
            // Returns true if the board changed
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
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically
            Arrays.fill(board, new int[BOARD_SIZE]);
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (spawnIndex == 0) {
                            board[i][j] = value;
                            return;
                        }
                        spawnIndex--;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = compressUp(col);
                if (lastRow < BOARD_SIZE) {
                    changed |= mergeUp(col, lastRow);
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = compressDown(col);
                if (lastRow >= 0) {
                    changed |= mergeDown(col, lastRow);
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = compressLeft(row);
                if (lastCol < BOARD_SIZE) {
                    changed |= mergeLeft(row, lastCol);
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = compressRight(row);
                if (lastCol >= 0) {
                    changed |= mergeRight(row, lastCol);
                }
            }
            return changed;
        }

        private int compressUp(int col) {
            int lastEmpty = 0;
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (board[row][col] != 0) {
                    if (row != lastEmpty) {
                        board[lastEmpty][col] = board[row][col];
                        board[row][col] = 0;
                    }
                    lastEmpty++;
                }
            }
            return lastEmpty - 1;
        }

        private int compressDown(int col) {
            int lastEmpty = BOARD_SIZE - 1;
            for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                if (board[row][col] != 0) {
                    if (row != lastEmpty) {
                        board[lastEmpty][col] = board[row][col];
                        board[row][col] = 0;
                    }
                    lastEmpty--;
                }
            }
            return lastEmpty + 1;
        }

        private int compressLeft(int row) {
            int lastEmpty = 0;
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    if (col != lastEmpty) {
                        board[row][lastEmpty] = board[row][col];
                        board[row][col] = 0;
                    }
                    lastEmpty++;
                }
            }
            return lastEmpty - 1;
        }

        private int compressRight(int row) {
            int lastEmpty = BOARD_SIZE - 1;
            for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                if (board[row][col] != 0) {
                    if (col != lastEmpty) {
                        board[row][lastEmpty] = board[row][col];
                        board[row][col] = 0;
                    }
                    lastEmpty--;
                }
            }
            return lastEmpty + 1;
        }

        private boolean mergeUp(int col, int lastRow) {
            boolean changed = false;
            for (int row = lastRow; row > 0; row--) {
                if (board[row][col] == board[row - 1][col]) {
                    board[row][col] += board[row - 1][col];
                    score += board[row][col];
                    board[row - 1][col] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeDown(int col, int lastRow) {
            boolean changed = false;
            for (int row = lastRow; row < BOARD_SIZE - 1; row++) {
                if (board[row][col] == board[row + 1][col]) {
                    board[row][col] += board[row + 1][col];
                    score += board[row][col];
                    board[row + 1][col] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeLeft(int row, int lastCol) {
            boolean changed = false;
            for (int col = lastCol; col > 0; col--) {
                if (board[row][col] == board[row][col - 1]) {
                    board[row][col] += board[row][col - 1];
                    score += board[row][col];
                    board[row][col - 1] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeRight(int row, int lastCol) {
            boolean changed = false;
            for (int col = lastCol; col < BOARD_SIZE - 1; col++) {
                if (board[row][col] == board[row][col + 1]) {
                    board[row][col] += board[row][col + 1];
                    score += board[row][col];
                    board[row][col + 1] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeAt(int row, int col) {
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}