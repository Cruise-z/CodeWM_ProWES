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

        private boolean isFull() {
            // Checks if the board is full
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int i, int j) {
            // Checks if a tile can merge with another tile
            if (i > 0 && board[i][j] == board[i - 1][j]) {
                return true;
            }
            if (i < 3 && board[i][j] == board[i + 1][j]) {
                return true;
            }
            if (j > 0 && board[i][j] == board[i][j - 1]) {
                return true;
            }
            if (j < 3 && board[i][j] == board[i][j + 1]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = {board[0][j], board[1][j], board[2][j], board[3][j]};
                int[] merged = mergeColumn(column);
                changed |= !Arrays.equals(column, merged);
                for (int i = 0; i < 4; i++) {
                    board[i][j] = merged[i];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = {board[0][j], board[1][j], board[2][j], board[3][j]};
                int[] merged = reverse(mergeColumn(reverse(column)));
                changed |= !Arrays.equals(column, merged);
                for (int i = 0; i < 4; i++) {
                    board[i][j] = merged[i];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] merged = mergeRow(row);
                changed |= !Arrays.equals(row, merged);
                board[i] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] merged = reverse(mergeRow(reverse(row)));
                changed |= !Arrays.equals(row, merged);
                board[i] = merged;
            }
            return changed;
        }

        private int[] mergeColumn(int[] column) {
            int[] merged = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (column[i] != 0) {
                    if (index == 0 || merged[index - 1] != column[i]) {
                        merged[index++] = column[i];
                    } else {
                        merged[index - 1] += column[i];
                        score += merged[index - 1];
                        index++;
                    }
                }
            }
            return merged;
        }

        private int[] mergeRow(int[] row) {
            int[] merged = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (row[i] != 0) {
                    if (index == 0 || merged[index - 1] != row[i]) {
                        merged[index++] = row[i];
                    } else {
                        merged[index - 1] += row[i];
                        score += merged[index - 1];
                        index++;
                    }
                }
            }
            return merged;
        }

        private int[] reverse(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[i] = array[array.length - 1 - i];
            }
            return reversed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}