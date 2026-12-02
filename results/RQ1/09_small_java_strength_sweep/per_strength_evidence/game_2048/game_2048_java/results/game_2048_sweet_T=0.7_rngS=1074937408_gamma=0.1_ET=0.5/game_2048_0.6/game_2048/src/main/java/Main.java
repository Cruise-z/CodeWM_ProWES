import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile via the deterministic spawn algorithm.
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int currentEmptyIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyIndex == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentEmptyIndex++;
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

        private boolean canMerge(int r, int c) {
            if (c < 3 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < 3 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] reversed = reverseArray(column);
                int[] compressed = compress(reversed);
                int[] merged = merge(compressed);
                if (!Arrays.equals(reversed, merged)) {
                    changed = true;
                }
                int[] finalColumn = reverseArray(merged);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = finalColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = Arrays.copyOf(board[r], 4);
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[r] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = Arrays.copyOf(board[r], 4);
                int[] reversed = reverseArray(row);
                int[] compressed = compress(reversed);
                int[] merged = merge(compressed);
                if (!Arrays.equals(reversed, merged)) {
                    changed = true;
                }
                int[] finalRow = reverseArray(merged);
                board[r] = finalRow;
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    result[index++] = num;
                }
            }
            return result;
        }

        private int[] merge(int[] arr) {
            int[] result = Arrays.copyOf(arr, 4);
            for (int i = 0; i < 3; i++) {
                if (result[i] == result[i + 1] && result[i] != 0) {
                    result[i] *= 2;
                    score += result[i];
                    result[i + 1] = 0;
                }
            }
            return compress(result);
        }

        private int[] reverseArray(int[] arr) {
            int[] result = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                result[i] = arr[arr.length - 1 - i];
            }
            return result;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}