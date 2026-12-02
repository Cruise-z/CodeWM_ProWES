
import java.util.Arrays;
import java.util.Random;

public class Main {

    // Headless entrypoint that constructs a new Game and returns immediately
    public static void main(String[] args) {
        new Game();
    }

    // Enum for direction constants
    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    // Game state owner and core logic for the 2048 game
    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long SEED = 123456789L;
        private static final double SPAWN_FOUR_PROBABILITY = 0.1;

        private int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private Random rng = new Random(SEED);
        private int score = 0;
        private boolean spawnEnabled = true;

        // Constructor initializes the game
        public Game() {
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Returns a defensive deep copy of the 4x4 board
        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            return boardCopy;
        }

        // Returns the cumulative score
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048
        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible
        public boolean isLost() {
            if (countEmptyCells() > 0) {
                return false;
            }
            for (Direction dir : Direction.values()) {
                int[][] boardCopy = getBoard();
                if (move(dir)) {
                    setBoardFixture(boardCopy, spawnEnabled);
                    return false;
                }
            }
            return true;
        }

        // Applies a move in the given direction
        public boolean move(Direction dir) {
            boolean changed = false;
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    changed |= processRow(board[i], dir == Direction.RIGHT);
                }
            } else {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    int[] column = new int[BOARD_SIZE];
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        column[j] = board[j][i];
                    }
                    changed |= processRow(column, dir == Direction.DOWN);

                    for (int j = 0; j < BOARD_SIZE; j++) {
                        board[j][i] = column[j];
                    }
                }
            }
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        // Resets the game to the initial state
        public void reset() {
            score = 0;
            spawnEnabled = true;
            rng.setSeed(SEED);
            for (int i = 0; i < board.length; i++) {
                Arrays.fill(board[i], 0);
            }
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Sets the board fixture with given parameters
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < board.length; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        // Helper method to spawn a new tile on the board
        private void spawn() {
            if (countEmptyCells() > 0) {
                int value = rng.nextInt(10) < SPAWN_FOUR_PROBABILITY * 10 ? 4 : 2;
                int emptyCount = countEmptyCells();
                int spawnPos = rng.nextInt(emptyCount);
                for (int i = 0, pos = 0; i < board.length; i++) {
                    for (int j = 0; j < board.length; j++) {
                        if (board[i][j] == 0) {
                            if (pos == spawnPos) {
                                board[i][j] = value;
                                return;
                            }
                            pos++;
                        }
                    }
                }
            }
        }

        // Helper method to compress and merge values in a row or column
        private boolean processRow(int[] row, boolean reverse) {
            if (reverse) {
                row = reverseRow(row);
            }
            compressRow(row);
            boolean changed = mergeRow(row);
            compressRow(row);
            if (reverse) {
                row = reverseRow(row);
            }
            for (int i = 0; i < row.length; i++) {
                this.board[i][0] = row[i];
            }
            return changed;
        }

        // Helper method to compress a row towards left
        private void compressRow(int[] row) {
            for (int i = 0, j = 0; i < row.length; i++) {
                if (row[i] != 0) {
                    if (i != j) {
                        row[j] = row[i];
                        row[i] = 0;
                    }
                    j++;
                }
            }
        }

        // Helper method to merge identical tiles in a row towards left
        private boolean mergeRow(int[] row) {
            boolean changed = false;
            for (int i = 0; i < row.length - 1; i++) {
                if (row[i] != 0 && row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        // Helper method to count number of empty cells in the board
        private int countEmptyCells() {
            int emptyCount = 0;
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board.length; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            return emptyCount;
        }

        // Helper method to reverse a row (for processing in opposite direction)
        private int[] reverseRow(int[] row) {
            int[] reversed = new int[row.length];
            for (int i = 0; i < row.length; i++) {
                reversed[i] = row[row.length - 1 - i];
            }
            return reversed;
        }
    }
}