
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
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = board[i].clone();
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm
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
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (emptyCount == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        emptyCount++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        for (int i = 0; i < row; i++) {
                            if (board[i][col] == 0) {
                                board[i][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                                break;
                            } else if (board[i][col] == board[row][col] && i != lastMergedRow) {
                                board[i][col] += board[row][col];
                                board[row][col] = 0;
                                score += board[i][col];
                                lastMergedRow = i;
                                changed = true;
                                break;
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
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        for (int i = BOARD_SIZE - 1; i > row; i--) {
                            if (board[i][col] == 0) {
                                board[i][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                                break;
                            } else if (board[i][col] == board[row][col] && i != lastMergedRow) {
                                board[i][col] += board[row][col];
                                board[row][col] = 0;
                                score += board[i][col];
                                lastMergedRow = i;
                                changed = true;
                                break;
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
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        for (int i = 0; i < col; i++) {
                            if (board[row][i] == 0) {
                                board[row][i] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                                break;
                            } else if (board[row][i] == board[row][col] && i != lastMergedCol) {
                                board[row][i] += board[row][col];
                                board[row][col] = 0;
                                score += board[row][i];
                                lastMergedCol = i;
                                changed = true;
                                break;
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
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        for (int i = BOARD_SIZE - 1; i > col; i--) {
                            if (board[row][i] == 0) {
                                board[row][i] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                                break;
                            } else if (board[row][i] == board[row][col] && i != lastMergedCol) {
                                board[row][i] += board[row][col];
                                board[row][col] = 0;
                                score += board[row][i];
                                lastMergedCol = i;
                                changed = true;
                                break;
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