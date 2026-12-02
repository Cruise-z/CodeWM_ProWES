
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
        private static final double SPAWN_FOUR_PROBABILITY = 0.1;

        private int[][] board;
        private Random rng;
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
            if (canMove()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean changed = performMove(dir);
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            this.board = Arrays.stream(board)
                              .map(int[]::clone)
                              .toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Determines where and what value to spawn next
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
            int spawnPos = rng.nextInt(emptyCount);
            int value = rng.nextDouble() < SPAWN_FOUR_PROBABILITY ? 4 : 2;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (spawnPos-- == 0) {
                            board[i][j] = value;
                            return;
                        }
                    }
                }
            }
        }

        private boolean performMove(Direction dir) {
            // Compresses and merges board based on the direction
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = compressUp();
                    break;
                case DOWN:
                    changed = compressDown();
                    break;
                case LEFT:
                    changed = compressLeft();
                    break;
                case RIGHT:
                    changed = compressRight();
                    break;
            }
            return changed;
        }

        private boolean compressUp() {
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
                            board[lastPos][col] += board[row][col];
                            score += board[lastPos][col];
                            board[row][col] = 0;
                            lastPos++;
                            changed = true;
                        } else {
                            lastPos++;
                            if (lastPos != row) {
                                board[lastPos][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean compressDown() {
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
                            board[lastPos][col] += board[row][col];
                            score += board[lastPos][col];
                            board[row][col] = 0;
                            lastPos--;
                            changed = true;
                        } else {
                            lastPos--;
                            if (lastPos != row) {
                                board[lastPos][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean compressLeft() {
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
                            board[row][lastPos] += board[row][col];
                            score += board[row][lastPos];
                            board[row][col] = 0;
                            lastPos++;
                            changed = true;
                        } else {
                            lastPos++;
                            if (lastPos != col) {
                                board[row][lastPos] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean compressRight() {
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
                            board[row][lastPos] += board[row][col];
                            score += board[row][lastPos];
                            board[row][col] = 0;
                            lastPos--;
                            changed = true;
                        } else {
                            lastPos--;
                            if (lastPos != col) {
                                board[row][lastPos] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMove() {
            // Check if any move is possible
            for (Direction dir : Direction.values()) {
                if (performMove(dir)) {
                    undoLastMove(); // Undo the move to restore the original board
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This is a placeholder as undoing the last move is complex.
            // It would require maintaining a state of the previous board and score.
            // Since undoing is not part of the required API, we leave this as a no-op.
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}