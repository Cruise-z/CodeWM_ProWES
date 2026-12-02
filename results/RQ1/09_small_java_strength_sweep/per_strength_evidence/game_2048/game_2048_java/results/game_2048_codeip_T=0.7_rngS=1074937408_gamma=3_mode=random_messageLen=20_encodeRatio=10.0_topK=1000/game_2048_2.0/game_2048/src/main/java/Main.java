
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
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn value: 4 with probability 1/10, otherwise 2
            // Spawn position: collect empty cells in row-major order (r=0..3, c=0..3), pick index k = rng.nextInt(emptyCount), place the new value at empty[k]
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = countEmptyCells();
            if (emptyCount == 0) {
                return;
            }
            int emptyIndex = rng.nextInt(emptyCount);
            int pos = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (pos == emptyIndex) {
                            board[i][j] = value;
                            return;
                        }
                        pos++;
                    }
                }
            }
        }

        private int countEmptyCells() {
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastPos = 0;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastPos][col] == 0) {
                            board[lastPos][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastPos][col] == board[row][col]) {
                            board[lastPos][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastPos][col];
                            lastPos++;
                            changed = true;
                        } else {
                            if (++lastPos != row) {
                                board[lastPos][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else {
                                lastPos = row;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastPos = BOARD_SIZE - 1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastPos][col] == 0) {
                            board[lastPos][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastPos][col] == board[row][col]) {
                            board[lastPos][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastPos][col];
                            lastPos--;
                            changed = true;
                        } else {
                            if (--lastPos != row) {
                                board[lastPos][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else {
                                lastPos = row;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastPos = 0;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastPos] == 0) {
                            board[row][lastPos] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastPos] == board[row][col]) {
                            board[row][lastPos] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastPos];
                            lastPos++;
                            changed = true;
                        } else {
                            if (++lastPos != col) {
                                board[row][lastPos] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else {
                                lastPos = col;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastPos = BOARD_SIZE - 1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastPos] == 0) {
                            board[row][lastPos] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastPos] == board[row][col]) {
                            board[row][lastPos] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastPos];
                            lastPos--;
                            changed = true;
                        } else {
                            if (--lastPos != col) {
                                board[row][lastPos] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            } else {
                                lastPos = col;
                            }
                        }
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