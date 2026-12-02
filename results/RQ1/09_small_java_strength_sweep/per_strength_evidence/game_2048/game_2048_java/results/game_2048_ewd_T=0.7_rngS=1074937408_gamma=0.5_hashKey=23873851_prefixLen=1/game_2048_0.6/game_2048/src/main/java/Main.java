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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            this.score = 0;
            this.spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a new tile using the deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int currentEmptyIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyIndex == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmptyIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] compressedColumn = compress(column);
                int[] mergedColumn = merge(compressedColumn);
                if (!Arrays.equals(column, mergedColumn)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[r][c] = mergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[3][c], board[2][c], board[1][c], board[0][c]};
                int[] compressedColumn = compress(column);
                int[] mergedColumn = merge(compressedColumn);
                if (!Arrays.equals(column, mergedColumn)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = mergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = board[r];
                int[] compressedRow = compress(row);
                int[] mergedRow = merge(compressedRow);
                if (!Arrays.equals(row, mergedRow)) {
                    changed = true;
                }
                board[r] = mergedRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[]{board[r][3], board[r][2], board[r][1], board[r][0]};
                int[] compressedRow = compress(row);
                int[] mergedRow = merge(compressedRow);
                if (!Arrays.equals(row, mergedRow)) {
                    changed = true;
                }
                board[r][3] = mergedRow[0];
                board[r][2] = mergedRow[1];
                board[r][1] = mergedRow[2];
                board[r][0] = mergedRow[3];
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int value : arr) {
                if (value != 0) {
                    result[index++] = value;
                }
            }
            return result;
        }

        private int[] merge(int[] arr) {
            int[] result = new int[4];
            boolean[] merged = new boolean[4];
            int index = 0;
            for (int i = 0; i < 3; i++) {
                if (arr[i] != 0 && arr[i] == arr[i + 1] && !merged[i]) {
                    result[index++] = arr[i] * 2;
                    score += arr[i] * 2;
                    merged[i] = true;
                    merged[i + 1] = true;
                    i++; // Skip the next element as it was merged
                } else if (arr[i] != 0) {
                    result[index++] = arr[i];
                }
            }
            if (arr[3] != 0 && !merged[3]) {
                result[index] = arr[3];
            }
            return result;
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
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}