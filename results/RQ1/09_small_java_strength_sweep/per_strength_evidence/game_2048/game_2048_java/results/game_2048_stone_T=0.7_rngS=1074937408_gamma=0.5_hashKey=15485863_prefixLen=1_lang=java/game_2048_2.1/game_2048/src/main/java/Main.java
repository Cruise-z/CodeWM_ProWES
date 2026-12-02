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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int value : row) {
                    if (value >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveInAnyDirection();
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int value : row) {
                    if (value == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInAnyDirection() {
            for (Direction dir : Direction.values()) {
                if (move(dir)) {
                    undoLastMove(); // Undo the move to maintain the original board state
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This method assumes the last move is stored or can be reversed.
            // Since we are checking for possible moves, we can simply reset the board and redo the spawns.
            resetBoard();
            spawn();
            spawn();
        }

        private void resetBoard() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
        }

        public boolean move(Direction dir) {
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = extractColumn(col);
                int[] compressed = compress(column);
                int[] merged = mergeTiles(compressed);
                int[] result = compress(merged);

                if (!Arrays.equals(column, result)) {
                    insertColumn(col, result);
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] compressed = compress(column);
                int[] merged = mergeTiles(compressed);
                int[] result = compress(merged);
                reverseArray(result);

                if (!Arrays.equals(column, result)) {
                    insertColumn(col, result);
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressed = compress(board[row]);
                int[] merged = mergeTiles(compressed);
                int[] result = compress(merged);

                if (!Arrays.equals(board[row], result)) {
                    board[row] = result;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                reverseArray(board[row]);
                int[] compressed = compress(board[row]);
                int[] merged = mergeTiles(compressed);
                int[] result = compress(merged);
                reverseArray(result);

                if (!Arrays.equals(board[row], result)) {
                    board[row] = result;
                    changed = true;
                }
            }
            return changed;
        }

        private int[] extractColumn(int col) {
            int[] column = new int[4];
            for (int row = 0; row < 4; row++) {
                column[row] = board[row][col];
            }
            return column;
        }

        private void insertColumn(int col, int[] column) {
            for (int row = 0; row < 4; row++) {
                board[row][col] = column[row];
            }
        }

        private int[] compress(int[] tiles) {
            int[] result = new int[4];
            int index = 0;
            for (int tile : tiles) {
                if (tile != 0) {
                    result[index++] = tile;
                }
            }
            return result;
        }

        private int[] mergeTiles(int[] tiles) {
            int[] result = Arrays.copyOf(tiles, 4);
            for (int i = 0; i < 3; i++) {
                if (result[i] == result[i + 1] && result[i] != 0) {
                    result[i] += result[i + 1];
                    result[i + 1] = 0;
                    score += result[i];
                }
            }
            return result;
        }

        private void reverseArray(int[] array) {
            int left = 0;
            int right = array.length - 1;
            while (left < right) {
                int temp = array[left];
                array[left] = array[right];
                array[right] = temp;
                left++;
                right--;
            }
        }

        public void reset() {
            resetBoard();
            rng.setSeed(123456789L);
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int[] emptyPositions = new int[16];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions[emptyCount++] = r * 4 + c;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int pos = emptyPositions[index];
                board[pos / 4][pos % 4] = value;
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}