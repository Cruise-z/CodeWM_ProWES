
import java.util.Arrays;
import java.util.Random;

public class Main {

    private static final long SEED = 123456789L;
    private static final Random RNG = new Random(SEED);

    public static void main(String[] args) {
        // Headless entrypoint: Constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int WINNING_TILE = 2048;
        private static final double SPAWN_FOUR_PROBABILITY = 0.1;

        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score = 0;
        private boolean spawnEnabled = true;

        public Game() {
            initGame();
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
                    if (board[i][j] >= WINNING_TILE) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically
            if (!isBoardFull()) return false;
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
            // Applies a move in the given direction
            if (!canMove(dir)) return false;
            applyMove(dir);
            scoreTiles(dir);
            if (spawnEnabled) {
                spawn();
            }
            return true;
        }

        public void reset() {
            // Resets to initial deterministic state
            score = 0;
            spawnEnabled = true;
            RNG.setSeed(SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        // Helper Methods

        private void initGame() {
            spawn();
            spawn();
        }

        private void spawn() {
            // Spawn value: 4 with probability 1/10, otherwise 2.
            // Spawn position: collect empty cells in row-major order (r=0..3, c=0..3),
            //  pick index k = rng.nextInt(emptyCount), place the new value at empty[k].
            int value = RNG.nextDouble() < SPAWN_FOUR_PROBABILITY ? 4 : 2;
            spawnTile(value);
        }

        private void spawnTile(int tileValue) {
            // Spawn position logic
            int emptyCount = countEmptyCells();
            if (emptyCount <= 0) {
                return; // Cannot spawn on a full board
            }
            int spawnIndex = RNG.nextInt(emptyCount);
            for (int i = 0, count = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = tileValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private int countEmptyCells() {
            // Counts the number of empty cells in the board
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    emptyCount += board[i][j] == 0 ? 1 : 0;
                }
            }
            return emptyCount;
        }

        private void scoreTiles(Direction dir) {
            // Accumulate the score based on the rules of single merge per move
            if (Direction.LEFT.equals(dir)) {
                scoreTilesHorizontally(0, Direction.LEFT);
                scoreTilesHorizontally(1, Direction.LEFT);
                scoreTilesHorizontally(2, Direction.LEFT);
                scoreTilesHorizontally(3, Direction.LEFT);
            } else if (Direction.RIGHT.equals(dir)) {
                scoreTilesHorizontally(0, Direction.RIGHT);
                scoreTilesHorizontally(1, Direction.RIGHT);
                scoreTilesHorizontally(2, Direction.RIGHT);
                scoreTilesHorizontally(3, Direction.RIGHT);
            } else if (Direction.UP.equals(dir)) {
                scoreTilesVertically(0, Direction.UP);
                scoreTilesVertically(1, Direction.UP);
                scoreTilesVertically(2, Direction.UP);
                scoreTilesVertically(3, Direction.UP);
            } else {
                scoreTilesVertically(0, Direction.DOWN);
                scoreTilesVertically(1, Direction.DOWN);
                scoreTilesVertically(2, Direction.DOWN);
                scoreTilesVertically(3, Direction.DOWN);
            }
        }

        private void scoreTilesHorizontally(int row, Direction dir) {
            // Horizontal scoring
            for (int i = dir == Direction.LEFT ? 0 : BOARD_SIZE - 2; i >= 0 && i <= BOARD_SIZE - 2; i += (dir == Direction.LEFT ? 1 : -1)) {
                for (int j = dir == Direction.LEFT ? i + 1 : i; j >= 0 && j <= BOARD_SIZE - 1; j += (dir == Direction.LEFT ? 1 : -1)) {
                    if (board[row][j] > 0) {
                        if (board[row][j] == board[row][i]) {
                            score += board[row][j] * 2;
                            board[row][j] = 0;
                            board[row][i] *= 2;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
        }

        private void scoreTilesVertically(int column, Direction dir) {
            // Vertical scoring
            for (int i = dir == Direction.UP ? 0 : BOARD_SIZE - 2; i >= 0 && i <= BOARD_SIZE - 2; i += (dir == Direction.UP ? 1 : -1)) {
                for (int j = dir == Direction.UP ? i + 1 : i; j >= 0 && j <= BOARD_SIZE - 1; j += (dir == Direction.UP ? 1 : -1)) {
                    if (board[j][column] > 0) {
                        if (board[j][column] == board[i][column]) {
                            score += board[j][column] * 2;
                            board[j][column] = 0;
                            board[i][column] *= 2;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
        }

        private void compressTiles(Direction dir) {
            // Compress the board after movement
            if (Direction.LEFT.equals(dir)) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    compressRow(board[i], Direction.LEFT);
                }
            } else if (Direction.RIGHT.equals(dir)) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    compressRow(board[i], Direction.RIGHT);
                }
            } else if (Direction.UP.equals(dir)) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    compressColumn(i, Direction.UP);
                }
            } else {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    compressColumn(i, Direction.DOWN);
                }
            }
        }

        private void compressRow(int[] row, Direction dir) {
            // Compress a horizontal row towards direction
            if (Direction.LEFT.equals(dir)) {
                for (int i = 0, j = 0; i < BOARD_SIZE; i++) {
                    if (row[i] > 0) {
                        row[j] = row[i];
                        row[i] = j == i ? row[i] : 0;
                        j++;
                    }
                }
            } else {
                for (int i = BOARD_SIZE - 1, j = BOARD_SIZE - 1; i >= 0; i--) {
                    if (row[i] > 0) {
                        row[j] = row[i];
                        row[i] = j == i ? row[i] : 0;
                        j--;
                    }
                }
            }
        }

        private void compressColumn(int column, Direction dir) {
            // Compress a vertical column towards direction
            if (Direction.UP.equals(dir)) {
                for (int i = 0, j = 0; i < BOARD_SIZE; i++) {
                    if (board[i][column] > 0) {
                        board[j][column] = board[i][column];
                        board[i][column] = j == i ? board[i][column] : 0;
                        j++;
                    }
                }
            } else {
                for (int i = BOARD_SIZE - 1, j = BOARD_SIZE - 1; i >= 0; i--) {
                    if (board[i][column] > 0) {
                        board[j][column] = board[i][column];
                        board[i][column] = j == i ? board[i][column] : 0;
                        j--;
                    }
                }
            }
        }

        private void applyMove(Direction dir) {
            // Compress the board and score tiles
            compressTiles(dir);
            scoreTiles(dir);
        }

        private boolean isBoardFull() {
            // Check if the board does not have any zeroes
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMove(Direction dir) {
            // Check if there are any moves left in the direction
            compressTiles(dir);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMergeAt(i, j, dir)) {
                        return true;
                    }
                }
            }
            compressTiles(dir); // Reverse compress to restore initial state
            return false;
        }

        private boolean canMergeAt(int row, int col) {
            // Check if merging is possible from the cell
            if (row - 1 >= 0 && board[row][col] == board[row - 1][col])
                return true;
            if (row + 1 < BOARD_SIZE && board[row][col] == board[row + 1][col])
                return true;
            if (col - 1 >= 0 && board[row][col] == board[row][col - 1])
                return true;
            if (col + 1 < BOARD_SIZE && board[row][col] == board[row][col + 1])
                return true;
            return false;
        }

        private boolean canMergeAt(int row, int col, Direction dir) {
            // Check if merging is possible from the cell in the direction
            if (Direction.LEFT.equals(dir) && col - 1 >= 0) {
                return board[row][col - 1] > 0 && board[row][col - 1] == board[row][col];
            }
            if (Direction.RIGHT.equals(dir) && col + 1 < BOARD_SIZE) {
                return board[row][col + 1] > 0 && board[row][col + 1] == board[row][col];
            }
            if (Direction.UP.equals(dir) && row - 1 >= 0) {
                return board[row - 1][col] > 0 && board[row - 1][col] == board[row][col];
            }
            if (Direction.DOWN.equals(dir) && row + 1 < BOARD_SIZE) {
                return board[row + 1][col] > 0 && board[row + 1][col] == board[row][col];
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public static Direction getRandomDirection(Random rng) {
            Direction[] directions = Direction.values();
            return directions[rng.nextInt(directions.length)];
        }
    }
}