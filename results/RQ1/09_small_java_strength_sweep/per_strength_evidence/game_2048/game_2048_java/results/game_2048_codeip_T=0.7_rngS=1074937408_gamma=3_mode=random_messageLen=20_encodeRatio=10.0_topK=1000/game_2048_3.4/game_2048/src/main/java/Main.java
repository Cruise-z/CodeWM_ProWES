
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
            boolean changed = moveTiles(dir);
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
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic tile spawning logic based on the description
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
            int posTracker = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (posTracker == spawnPos) {
                            board[i][j] = value;
                            return;
                        }
                        posTracker++;
                    }
                }
            }
        }

        private boolean moveTiles(Direction dir) {
            // Helper function to move and merge tiles in the given direction
            boolean changed = false;
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    changed |= processRow(board[i], dir == Direction.LEFT ? true : false);
                }
            } else {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    int[] column = new int[BOARD_SIZE];
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        column[i] = board[i][j];
                    }
                    changed |= processRow(column, dir == Direction.UP ? true : false);
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        board[i][j] = column[i];
                    }
                }
            }
            return changed;
        }

        private boolean processRow(int[] row, boolean forward) {
            // Helper function to compress and merge one-dimensional array in place
            if (forward) {
                row = Arrays.copyOf(row, row.length);
                Arrays.fill(row, 0, row.length - 1, row[row.length - 1]);
            }
            for (int i = forward ? row.length - 2 : 1; forward ? i >= 0 : i <= row.length - 2; i += forward ? -1 : 1) {
                if (row[i] == 0) continue;
                for (int j = i; forward ? j < row.length - 1 : j > 0; ) {
                    if (row[j + (forward ? 1 : -1)] == 0) {
                        row[j + (forward ? 1 : -1)] = row[j];
                        row[j] = 0;
                        j += forward ? 1 : -1;
                        continue;
                    } else if (row[j] == row[j + (forward ? 1 : -1)]) {
                        row[j + (forward ? 1 : -1)] *= 2;
                        row[j] = 0;
                        score += row[j + (forward ? 1 : -1)];
                        break;
                    } else {
                        break;
                    }
                }
            }
            if (forward) {
                row = Arrays.copyOf(row, row.length);
                Arrays.fill(row, 1, row.length, row[0]);
            }
            return !Arrays.equals(Arrays.copyOf(board[row.length % BOARD_SIZE], row.length), row);
        }

        private boolean canMove() {
            // Check if there are any available moves
            for (Direction dir : Direction.values()) {
                if (moveTiles(dir)) {
                    undoMove(dir);
                    return true;
                }
            }
            return false;
        }

        private void undoMove(Direction dir) {
            // Undo last move for checking possible moves only, not for actual gameplay
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    undoProcessRow(board[i], dir == Direction.LEFT ? true : false);
                }
            } else {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    int[] column = new int[BOARD_SIZE];
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        column[i] = board[i][j];
                    }
                    undoProcessRow(column, dir == Direction.UP ? true : false);
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        board[i][j] = column[i];
                    }
                }
            }
        }

        private void undoProcessRow(int[] row, boolean forward) {
            // Reverse of processRow for undo operation
            if (forward) {
                row = Arrays.copyOf(row, row.length);
                Arrays.fill(row, 1, row.length, row[row.length - 1]);
            }
            for (int i = forward ? row.length - 2 : 1; forward ? i >= 0 : i <= row.length - 2; i += forward ? -1 : 1) {
                if (row[i] == 0) continue;
                for (int j = i; forward ? j < row.length - 1 : j > 0; ) {
                    if (row[j + (forward ? 1 : -1)] == 0) {
                        row[j] = row[j + (forward ? 1 : -1)];
                        row[j + (forward ? 1 : -1)] = 0;
                        j += forward ? 1 : -1;
                        continue;
                    } else if (row[j] + row[j + (forward ? 1 : -1)] == row[j + (forward ? 1 : -1)] * 2) {
                        row[j] += row[j + (forward ? 1 : -1)];
                        row[j + (forward ? 1 : -1)] = 0;
                        score -= row[j];
                        break;
                    } else {
                        break;
                    }
                }
            }
            if (forward) {
                row = Arrays.copyOf(row, row.length);
                Arrays.fill(row, 0, row.length - 1, row[row.length - 1]);
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}