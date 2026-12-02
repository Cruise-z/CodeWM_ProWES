import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private int[][] board;
        private Random rng;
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
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible.
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMerge(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile in an empty cell with a value of 4 with probability 1/10, otherwise 2.
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] position = emptyCells.get(rng.nextInt(emptyCells.size()));
                board[position[0]][position[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean isFull() {
            // Checks if the board is full.
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int row, int col) {
            // Checks if the tile at (row, col) can merge with an adjacent tile.
            if (row > 0 && board[row][col] == board[row - 1][col]) return true;
            if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) return true;
            if (col > 0 && board[row][col] == board[row][col - 1]) return true;
            if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) return true;
            return false;
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = 0;
                }
                for (int row = 0; row < nonZeroTiles.size(); row++) {
                    int currentValue = nonZeroTiles.get(row);
                    if (row + 1 < nonZeroTiles.size() && currentValue == nonZeroTiles.get(row + 1)) {
                        currentValue += currentValue;
                        score += currentValue;
                        nonZeroTiles.remove(row + 1);
                    }
                    board[row][col] = currentValue;
                    if (board[row][col] != 0) {
                        boardChanged = true;
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = 0;
                }
                for (int row = 0; row < nonZeroTiles.size(); row++) {
                    int currentValue = nonZeroTiles.get(row);
                    if (row + 1 < nonZeroTiles.size() && currentValue == nonZeroTiles.get(row + 1)) {
                        currentValue += currentValue;
                        score += currentValue;
                        nonZeroTiles.remove(row + 1);
                    }
                    board[BOARD_SIZE - 1 - row][col] = currentValue;
                    if (board[BOARD_SIZE - 1 - row][col] != 0) {
                        boardChanged = true;
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][col] = 0;
                }
                for (int col = 0; col < nonZeroTiles.size(); col++) {
                    int currentValue = nonZeroTiles.get(col);
                    if (col + 1 < nonZeroTiles.size() && currentValue == nonZeroTiles.get(col + 1)) {
                        currentValue += currentValue;
                        score += currentValue;
                        nonZeroTiles.remove(col + 1);
                    }
                    board[row][col] = currentValue;
                    if (board[row][col] != 0) {
                        boardChanged = true;
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroTiles = new ArrayList<>();
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroTiles.add(board[row][col]);
                    }
                }
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][col] = 0;
                }
                for (int col = 0; col < nonZeroTiles.size(); col++) {
                    int currentValue = nonZeroTiles.get(col);
                    if (col + 1 < nonZeroTiles.size() && currentValue == nonZeroTiles.get(col + 1)) {
                        currentValue += currentValue;
                        score += currentValue;
                        nonZeroTiles.remove(col + 1);
                    }
                    board[row][BOARD_SIZE - 1 - col] = currentValue;
                    if (board[row][BOARD_SIZE - 1 - col] != 0) {
                        boardChanged = true;
                    }
                }
            }
            return boardChanged;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}