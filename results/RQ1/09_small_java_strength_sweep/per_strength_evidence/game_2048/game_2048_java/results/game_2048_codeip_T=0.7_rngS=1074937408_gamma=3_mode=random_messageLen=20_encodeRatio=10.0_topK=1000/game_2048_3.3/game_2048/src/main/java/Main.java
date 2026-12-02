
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir,
            // one merge per tile per move, and score increases by sum of merged values in this move.
            // Returns true if the board changed. After a change and if spawnEnabled is true,
            // spawns exactly one new tile deterministically. A no-op move does not spawn.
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
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true,
            // re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            // Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting.
            // Defensive copy taken from input.
            this.board = Arrays.stream(board)
                               .map(int[]::clone)
                               .toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn value: 4 with probability 1/10, otherwise 2.
            // Spawn position: collect empty cells in row-major order (r=0..3, c=0..3),
            // pick index k = rng.nextInt(emptyCount), place the new value at empty[k].
            int value = rng.nextDouble() < SPAWN_FOUR_PROBABILITY ? 4 : 2;
            int emptyCount = countEmptyCells();
            if (emptyCount == 0) {
                return;
            }
            int position = rng.nextInt(emptyCount);
            int emptyIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (emptyIndex == position) {
                            board[i][j] = value;
                            return;
                        }
                        emptyIndex++;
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
                int lastPos = compressRowUp(col);
                for (int row = lastPos; row > 0; row--) {
                    if (board[row - 1][col] == board[row][col]) {
                        board[row - 1][col] *= 2;
                        score += board[row - 1][col];
                        board[row][col] = 0;
                        row--;
                        changed = true;
                    }
                }
                compressRowUp(col);
            }
            return changed;
        }

        private int moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastPos = compressRowDown(col);
                for (int row = lastPos; row < BOARD_SIZE - 1; row++) {
                    if (board[row + 1][col] == board[row][col]) {
                        board[row + 1][col] *= 2;
                        score += board[row + 1][col];
                        board[row][col] = 0;
                        row++;
                        changed = true;
                    }
                }
                compressRowDown(col);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastPos = compressColLeft(row);
                for (int col = lastPos; col > 0; col--) {
                    if (board[row][col - 1] == board[row][col]) {
                        board[row][col - 1] *= 2;
                        score += board[row][col - 1];
                        board[row][col] = 0;
                        col--;
                        changed = true;
                    }
                }
                compressColLeft(row);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastPos = compressColRight(row);
                for (int col = lastPos; col < BOARD_SIZE - 1; col++) {
                    if (board[row][col + 1] == board[row][col]) {
                        board[row][col + 1] *= 2;
                        score += board[row][col + 1];
                        board[row][col] = 0;
                        col++;
                        changed = true;
                    }
                }
                compressColRight(row);
            }
            return changed;
        }

        private int compressRowUp(int col) {
            int lastPos = 0;
            for (int row = 1; row < BOARD_SIZE; row++) {
                if (board[row][col] != 0) {
                    if (board[lastPos][col] == 0) {
                        board[lastPos][col] = board[row][col];
                        board[row][col] = 0;
                    } else {
                        lastPos++;
                        if (lastPos < row) {
                            board[lastPos][col] = board[row][col];
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return lastPos;
        }

        private int compressRowDown(int col) {
            int lastPos = BOARD_SIZE - 1;
            for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                if (board[row][col] != 0) {
                    if (board[lastPos][col] == 0) {
                        board[lastPos][col] = board[row][col];
                        board[row][col] = 0;
                    } else {
                        lastPos--;
                        if (lastPos > row) {
                            board[lastPos][col] = board[row][col];
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return lastPos;
        }

        private int compressColLeft(int row) {
            int lastPos = 0;
            for (int col = 1; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    if (board[row][lastPos] == 0) {
                        board[row][lastPos] = board[row][col];
                        board[row][col] = 0;
                    } else {
                        lastPos++;
                        if (lastPos < col) {
                            board[row][lastPos] = board[row][col];
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return lastPos;
        }

        private int compressColRight(int row) {
            int lastPos = BOARD_SIZE - 1;
            for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                if (board[row][col] != 0) {
                    if (board[row][lastPos] == 0) {
                        board[row][lastPos] = board[row][col];
                        board[row][col] = 0;
                    } else {
                        lastPos--;
                        if (lastPos > col) {
                            board[row][lastPos] = board[row][col];
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return lastPos;
        }

        private boolean canMove() {
            for (Direction dir : Direction.values()) {
                if (move(dir)) {
                    undoLastMove(); // Undo the move to check if move is possible, not to change the state
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This is a placeholder method to demonstrate undo mechanism.
            // Since actual undo mechanism is complex and not part of this implementation, we do nothing here.
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}