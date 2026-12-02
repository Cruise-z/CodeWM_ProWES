import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint: Constructs a new Game and returns immediately without reading input or exiting the JVM
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true
            this.board = new int[4][4];
            this.rng = new Random(123456789L); // Seed PRNG with a fixed default seed
            this.score = 0;
            this.spawnEnabled = true;
            // Spawns exactly two tiles via the deterministic spawn algorithm
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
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
            // Returns true when no moves are possible
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (canMerge(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules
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
            // Resets to initial deterministic state
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Determines the spawn value and position
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            if (count == 0) {
                return;
            }
            int index = rng.nextInt(count);
            count = 0;
            outerLoop:
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = value;
                            break outerLoop;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int index = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        column[index++] = board[row][col];
                    }
                }
                int[] mergedColumn = mergeTiles(column);
                changed |= !Arrays.equals(column, mergedColumn);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = mergedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int index = 3;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        column[index--] = board[row][col];
                    }
                }
                int[] mergedColumn = mergeTiles(column);
                changed |= !Arrays.equals(column, mergedColumn);
                for (int row = 0; row < 4; row++) {
                    board[3 - row][col] = mergedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = board[row];
                int[] mergedRow = mergeTiles(rowArray);
                changed |= !Arrays.equals(rowArray, mergedRow);
                board[row] = mergedRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = new int[4];
                int index = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        rowArray[index--] = board[row][col];
                    }
                }
                int[] mergedRow = mergeTiles(rowArray);
                changed |= !Arrays.equals(rowArray, mergedRow);
                for (int col = 0; col < 4; col++) {
                    board[row][3 - col] = mergedRow[col];
                }
            }
            return changed;
        }

        private int[] mergeTiles(int[] tiles) {
            int[] merged = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (tiles[i] != 0) {
                    if (i < 3 && tiles[i] == tiles[i + 1]) {
                        merged[index++] = tiles[i] * 2;
                        score += tiles[i] * 2;
                        i++; // Skip the next tile as it was merged
                    } else {
                        merged[index++] = tiles[i];
                    }
                }
            }
            return merged;
        }

        private boolean isFull() {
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
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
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