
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
            // Initialize a 4x4 board, score, spawnEnabled
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;

            // Spawn two initial tiles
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
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles
            if (containsZero()) {
                return false;
            }
            for (Direction dir : Direction.values()) {
                if (canMove(dir)) {
                    return false;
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
            // Replaces all cells of the board and resets score and spawnEnabled
            if (board.length == BOARD_SIZE) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (board[i].length != BOARD_SIZE) {
                        throw new IllegalArgumentException("Board must be a 4x4 matrix");
                    }
                    System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
                }
            } else {
                throw new IllegalArgumentException("Board must be a 4x4 matrix");
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn a tile on an empty space
            int emptyCount = countEmptyCells();
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextDouble() < SPAWN_FOUR_PROBABILITY ? 4 : 2;
            int cellNumber = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (cellNumber == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        cellNumber++;
                    }
                }
            }
        }

        private int countEmptyCells() {
            // Counts the number of empty cells in the board
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            return emptyCount;
        }

        private boolean containsZero() {
            // Checks if there is any zero in the board
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean performMove(Direction dir) {
            // Performs the move in the direction specified and merges tiles
            boolean changed = false;
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    changed |= mergeLine(i, true);
                    flipLine(i);
                    changed |= mergeLine(i, true);
                    flipLine(i);
                    changed |= shiftLine(i, true);
                }
            } else { // Dir.UP or Dir.DOWN
                for (int i = 0; i < BOARD_SIZE; i++) {
                    changed |= mergeLine(i, false);
                    flipColumn(i);
                    changed |= mergeLine(i, false);
                    flipColumn(i);
                    changed |= shiftLine(i, false);
                }
            }
            return changed;
        }

        private void shiftLine(int line, boolean rowDirection) {
            // Compresses the line or column, removing zeros
            if (rowDirection) {
                for (int i = 0, j = 0; i < BOARD_SIZE; i++) {
                    if (board[line][i] > 0) {
                        if (i != j) {
                            board[line][j] = board[line][i];
                            board[line][i] = 0;
                        }
                        j++;
                    }
                }
            } else {
                for (int i = 0, j = 0; i < BOARD_SIZE; i++) {
                    if (board[i][line] > 0) {
                        if (i != j) {
                            board[j][line] = board[i][line];
                            board[i][line] = 0;
                        }
                        j++;
                    }
                }
            }
        }

        private void mergeLine(int line, boolean rowDirection) {
            // Merges the line or column, combining pairs of identical tiles
            if (rowDirection) {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[line][i] > 0 && board[line][i] == board[line][i + 1]) {
                        board[line][i] += board[line][i + 1];
                        board[line][i + 1] = 0;
                        score += board[line][i];
                        i++;
                    }
                }
            } else {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[i][line] > 0 && board[i][line] == board[i + 1][line]) {
                        board[i][line] += board[i + 1][line];
                        board[i + 1][line] = 0;
                        score += board[i][line];
                        i++;
                    }
                }
            }
        }

        private void flipColumn(int column) {
            // Flips a column, swapping elements
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                int temp = board[i][column];
                board[i][column] = board[BOARD_SIZE - 1 - i][column];
                board[BOARD_SIZE - 1 - i][column] = temp;
            }
        }

        private void flipLine(int line) {
            // Flips a line, swapping elements
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                int temp = board[line][i];
                board[line][i] = board[line][BOARD_SIZE - 1 - i];
                board[line][BOARD_SIZE - 1 - i] = temp;
            }
        }

        private boolean canMove(Direction dir) {
            // Determines if there are any possible moves in the direction
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (canMergeLine(i, true) || canShiftLine(i, true)) {
                        return true;
                    }
                }
            } else { // Dir.UP or Dir.DOWN
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (canMergeLine(i, false) || canShiftLine(i, false)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canShiftLine(int line, boolean rowDirection) {
            // Determines if shifting in a line or column is possible
            if (rowDirection) {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[line][i] == 0) {
                        return true;
                    }
                }
            } else {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[i][line] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMergeLine(int line, boolean rowDirection) {
            // Determines if merging in a line or column is possible
            if (rowDirection) {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[line][i] > 0 && board[line][i] == board[line][i + 1]) {
                        return true;
                    }
                }
            } else {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[i][line] > 0 && board[i][line] == board[i + 1][line]) {
                        return true;
                    }
                }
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