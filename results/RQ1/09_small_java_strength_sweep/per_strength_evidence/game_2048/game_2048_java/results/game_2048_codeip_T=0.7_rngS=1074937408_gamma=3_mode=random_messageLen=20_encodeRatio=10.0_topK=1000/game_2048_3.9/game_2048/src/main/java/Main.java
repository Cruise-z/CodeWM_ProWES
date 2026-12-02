
import java.util.Arrays;
import java.util.Random;

public class Main {

    private static final long SEED = 123456789L;
    private static final Random RNG = new Random(SEED);

    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int WINNING_TILE = 2048;

        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private Random rng = new Random(SEED);
        private int score = 0;
        private boolean spawnEnabled = true;

        public Game() {
            init();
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
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMergeWithAdjacent(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean boardChanged = performMove(dir);
            if (boardChanged && spawnEnabled) {
                spawn();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state
            score = 0;
            spawnEnabled = true;
            rng.setSeed(SEED);
            init();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    this.board[i][j] = board[i][j];
                }
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void init() {
            // Initialize a 4x4 board of zeros, score to 0, spawn two initial tiles
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(this.board[i], 0);
            }
            spawn();
            spawn();
        }

        private void spawn() {
            // Spawn value: 4 with probability 1/10, otherwise 2.
            // Spawn position: collect empty cells in row-major order
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = countEmptyCells();
            if (emptyCount > 0) {
                int spawnIndex = rng.nextInt(emptyCount);
                for (int i = 0; i < BOARD_SIZE * BOARD_SIZE; i++) {
                    int row = i / BOARD_SIZE;
                    int col = i % BOARD_SIZE;
                    if (this.board[row][col] == 0) {
                        if (spawnIndex == 0) {
                            this.board[row][col] = value;
                            break;
                        }
                        spawnIndex--;
                    }
                }
            }
        }

        private int countEmptyCells() {
            // Counts the number of empty cells in the board
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (this.board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            return emptyCount;
        }

        private boolean performMove(Direction dir) {
            // Compress toward direction dir and perform single merges, accumulate score, return true if the board changes
            boolean boardChanged = compress(dir);
            if (mergeTiles(dir)) {
                boardChanged = true;
            }
            compress(dir);
            return boardChanged;
        }

        private boolean compress(Direction dir) {
            // Compress the board in the direction dir
            boolean boardChanged = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastPos = dir == Direction.LEFT || dir == Direction.UP ? -1 : BOARD_SIZE;
                for (int j = dir == Direction.LEFT || dir == Direction.UP ? 0 : BOARD_SIZE - 1; j >= 0 && j <= BOARD_SIZE - 1; j += (dir == Direction.LEFT || dir == Direction.UP) ? 1 : -1) {
                    if (this.board[i][j] > 0) {
                        if (((dir == Direction.LEFT || dir == Direction.RIGHT) && j != lastPos + ((dir == Direction.LEFT) ? 1 : -1))
                                || ((dir == Direction.UP || dir == Direction.DOWN) && i != lastPos + ((dir == Direction.UP) ? 1 : -1))) {
                            boardChanged = true;
                            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                                this.board[i][lastPos + ((dir == Direction.LEFT) ? 1 : -1)] = this.board[i][j];
                                this.board[i][j] = 0;
                            } else {
                                this.board[lastPos + ((dir == Direction.UP) ? 1 : -1)][j] = this.board[i][j];
                                this.board[i][j] = 0;
                            }
                        }
                        lastPos = dir == Direction.LEFT || dir == Direction.RIGHT ? j : i;
                    }
                }
            }
            return boardChanged;
        }

        private boolean mergeTiles(Direction dir) {
            // Merge tiles in the direction dir
            boolean boardChanged = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = dir == Direction.LEFT || dir == Direction.UP ? 0 : BOARD_SIZE - 2; j >= 0 && j <= BOARD_SIZE - 2; j += (dir == Direction.LEFT || dir == Direction.RIGHT) ? 1 : -1) {
                    int neighborRow = dir == Direction.LEFT || dir == Direction.RIGHT ? i : i + ((dir == Direction.UP) ? -1 : 1);
                    int neighborCol = dir == Direction.LEFT || dir == Direction.RIGHT ? j + ((dir == Direction.LEFT) ? 1 : -1) : j;
                    if (this.board[i][j] > 0 && this.board[i][j] == this.board[neighborRow][neighborCol]) {
                        boardChanged = true;
                        this.board[i][j] += this.board[neighborRow][neighborCol];
                        this.board[neighborRow][neighborCol] = 0;
                        score += this.board[i][j];
                    }
                }
            }
            return boardChanged;
        }

        private boolean isBoardFull() {
            // Returns true if there are no empty cells
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (this.board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithAdjacent(int row, int col) {
            // Returns true if the cell at (row, col) can merge with any adjacent cell
            if (row - 1 >= 0 && this.board[row][col] == this.board[row - 1][col])
                return true;
            if (row + 1 < BOARD_SIZE && this.board[row][col] == this.board[row + 1][col])
                return true;
            if (col - 1 >= 0 && this.board[row][col] == this.board[row][col - 1])
                return true;
            if (col + 1 < BOARD_SIZE && this.board[row][col] == this.board[row][col + 1])
                return true;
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