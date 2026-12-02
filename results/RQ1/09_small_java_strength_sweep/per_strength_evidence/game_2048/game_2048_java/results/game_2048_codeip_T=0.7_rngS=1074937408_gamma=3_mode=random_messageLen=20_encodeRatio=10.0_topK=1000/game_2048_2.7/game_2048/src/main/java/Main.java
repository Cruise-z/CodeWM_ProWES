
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
            // Applies a move in the given direction with 2048 rules
            int initialScore = score;
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            if (score > initialScore && spawnEnabled) {
                spawnTile();
            }
            return score > initialScore;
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                moveColumnUp(col);
            }
        }

        private void moveColumnUp(int col) {
            compressColumnUp(col);
            for (int row = 0; row < BOARD_SIZE - 1; row++) {
                if (board[row][col] == board[row + 1][col]) {
                    board[row][col] += board[row + 1][col];
                    score += board[row][col];
                    board[row + 1][col] = 0;
                    compressColumnUp(col);
                }
            }
        }

        private void compressColumnUp(int col) {
            int pos = 0;
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (board[row][col] != 0) {
                    if (pos != row) {
                        board[pos][col] = board[row][col];
                        board[row][col] = 0;
                    }
                    pos++;
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                moveColumnDown(col);
            }
        }

        private void moveColumnDown(int col) {
            compressColumnDown(col);
            for (int row = BOARD_SIZE - 1; row > 0; row--) {
                if (board[row][col] == board[row - 1][col]) {
                    board[row][col] += board[row - 1][col];
                    score += board[row][col];
                    board[row - 1][col] = 0;
                    compressColumnDown(col);
                }
            }
        }

        private void compressColumnDown(int col) {
            int pos = BOARD_SIZE - 1;
            for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                if (board[row][col] != 0) {
                    if (pos != row) {
                        board[pos][col] = board[row][col];
                        board[row][col] = 0;
                    }
                    pos--;
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                moveRowLeft(row);
            }
        }

        private void moveRowLeft(int row) {
            compressRowLeft(row);
            for (int col = 0; col < BOARD_SIZE - 1; col++) {
                if (board[row][col] == board[row][col + 1]) {
                    board[row][col] += board[row][col + 1];
                    score += board[row][col];
                    board[row][col + 1] = 0;
                    compressRowLeft(row);
                }
            }
        }

        private void compressRowLeft(int row) {
            int pos = 0;
            for (int col = 0; col < BOARD_SIZE; col++) {
                if (board[row][col] != 0) {
                    if (pos != col) {
                        board[row][pos] = board[row][col];
                        board[row][col] = 0;
                    }
                    pos++;
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                moveRowRight(row);
            }
        }

        private void moveRowRight(int row) {
            compressRowRight(row);
            for (int col = BOARD_SIZE - 1; col > 0; col--) {
                if (board[row][col] == board[row][col - 1]) {
                    board[row][col] += board[row][col - 1];
                    score += board[row][col];
                    board[row][col - 1] = 0;
                    compressRowRight(row);
                }
            }
        }

        private void compressRowRight(int row) {
            int pos = BOARD_SIZE - 1;
            for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                if (board[row][col] != 0) {
                    if (pos != col) {
                        board[row][pos] = board[row][col];
                        board[row][col] = 0;
                    }
                    pos--;
                }
            }
        }

        private void spawnTile() {
            // Collect all empty cells in row-major order
            var emptyCells = new ArrayList<int[]>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (emptyCells.isEmpty()) {
                return; // No empty cells to spawn on
            }
            // Pick a random cell from the empty cells
            int spawnIndex = rng.nextInt(emptyCells.size());
            var spawnPos = emptyCells.get(spawnIndex);
            // Place 4 or 2 with given probabilities
            int spawnValue = rng.nextDouble() < SPAWN_FOUR_PROBABILITY ? 4 : 2;
            board[spawnPos[0]][spawnPos[1]] = spawnValue;
        }

        private boolean canMove() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMoveFromPosition(i, j)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveFromPosition(int row, int col) {
            int value = board[row][col];
            if (value == 0) {
                return true; // An empty space is always movable
            }
            // Check if the current tile can merge with any adjacent tiles
            if (row > 0 && board[row - 1][col] == value) return true;
            if (row < BOARD_SIZE - 1 && board[row + 1][col] == value) return true;
            if (col > 0 && board[row][col - 1] == value) return true;
            if (col < BOARD_SIZE - 1 && board[row][col + 1] == value) return true;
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