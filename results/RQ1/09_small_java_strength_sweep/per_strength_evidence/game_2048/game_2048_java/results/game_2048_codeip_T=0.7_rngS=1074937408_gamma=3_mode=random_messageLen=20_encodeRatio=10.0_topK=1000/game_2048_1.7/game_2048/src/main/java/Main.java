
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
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
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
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
            int currentIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int lastEmptyRow = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i][j] != 0) {
                        if (i != lastEmptyRow) {
                            board[lastEmptyRow][j] = board[i][j];
                            board[i][j] = 0;
                            changed = true;
                        }
                        if (lastEmptyRow < BOARD_SIZE - 1 && board[lastEmptyRow + 1][j] == board[lastEmptyRow][j]) {
                            board[lastEmptyRow][j] *= 2;
                            score += board[lastEmptyRow][j];
                            board[lastEmptyRow + 1][j] = 0;
                            lastEmptyRow++;
                            changed = true;
                        }
                        lastEmptyRow++;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int lastEmptyRow = BOARD_SIZE - 1;
                for (int i = BOARD_SIZE - 1; i >= 0; i--) {
                    if (board[i][j] != 0) {
                        if (i != lastEmptyRow) {
                            board[lastEmptyRow][j] = board[i][j];
                            board[i][j] = 0;
                            changed = true;
                        }
                        if (lastEmptyRow > 0 && board[lastEmptyRow - 1][j] == board[lastEmptyRow][j]) {
                            board[lastEmptyRow][j] *= 2;
                            score += board[lastEmptyRow][j];
                            board[lastEmptyRow - 1][j] = 0;
                            lastEmptyRow--;
                            changed = true;
                        }
                        lastEmptyRow--;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastEmptyCol = 0;
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0) {
                        if (j != lastEmptyCol) {
                            board[i][lastEmptyCol] = board[i][j];
                            board[i][j] = 0;
                            changed = true;
                        }
                        if (lastEmptyCol < BOARD_SIZE - 1 && board[i][lastEmptyCol + 1] == board[i][lastEmptyCol]) {
                            board[i][lastEmptyCol] *= 2;
                            score += board[i][lastEmptyCol];
                            board[i][lastEmptyCol + 1] = 0;
                            lastEmptyCol++;
                            changed = true;
                        }
                        lastEmptyCol++;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastEmptyCol = BOARD_SIZE - 1;
                for (int j = BOARD_SIZE - 1; j >= 0; j--) {
                    if (board[i][j] != 0) {
                        if (j != lastEmptyCol) {
                            board[i][lastEmptyCol] = board[i][j];
                            board[i][j] = 0;
                            changed = true;
                        }
                        if (lastEmptyCol > 0 && board[i][lastEmptyCol - 1] == board[i][lastEmptyCol]) {
                            board[i][lastEmptyCol] *= 2;
                            score += board[i][lastEmptyCol];
                            board[i][lastEmptyCol - 1] = 0;
                            lastEmptyCol--;
                            changed = true;
                        }
                        lastEmptyCol--;
                    }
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