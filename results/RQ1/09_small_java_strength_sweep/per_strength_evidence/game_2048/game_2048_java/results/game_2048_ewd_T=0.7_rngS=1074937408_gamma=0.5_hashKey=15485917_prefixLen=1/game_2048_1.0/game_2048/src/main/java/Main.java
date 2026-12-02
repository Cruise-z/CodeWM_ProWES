import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board. Zero denotes empty cells.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed.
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            this.board = new int[4][4];
            this.rng.setSeed(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[]{board[0][col], board[1][col], board[2][col], board[3][col]};
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                    board[0][col] = merged[0];
                    board[1][col] = merged[1];
                    board[2][col] = merged[2];
                    board[3][col] = merged[3];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[]{board[3][col], board[2][col], board[1][col], board[0][col]};
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                    board[3][col] = merged[0];
                    board[2][col] = merged[1];
                    board[1][col] = merged[2];
                    board[0][col] = merged[3];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = board[row];
                int[] compressed = compress(rowArray);
                int[] merged = merge(compressed);
                if (!Arrays.equals(rowArray, merged)) {
                    changed = true;
                    board[row] = merged;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = new int[]{board[row][3], board[row][2], board[row][1], board[row][0]};
                int[] compressed = compress(rowArray);
                int[] merged = merge(compressed);
                if (!Arrays.equals(rowArray, merged)) {
                    changed = true;
                    board[row][3] = merged[0];
                    board[row][2] = merged[1];
                    board[row][1] = merged[2];
                    board[row][0] = merged[3];
                }
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : arr) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            return compressed;
        }

        private int[] merge(int[] arr) {
            int[] merged = arr.clone();
            for (int i = 0; i < 3; i++) {
                if (merged[i] == merged[i + 1] && merged[i] != 0) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return compress(merged);
        }

        private void spawn() {
            // Deterministic spawn algorithm.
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
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int spawnIndex = rng.nextInt(count);
            int index = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (index == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        index++;
                    }
                }
            }
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}