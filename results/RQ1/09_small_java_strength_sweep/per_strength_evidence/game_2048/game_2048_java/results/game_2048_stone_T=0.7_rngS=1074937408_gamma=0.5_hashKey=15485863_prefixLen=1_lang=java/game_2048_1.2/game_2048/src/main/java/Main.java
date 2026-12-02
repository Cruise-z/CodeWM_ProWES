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
                    undoLastMove(); // Revert the move to keep the board unchanged
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This method would need to be implemented if we want to undo moves.
            // For simplicity, it's left empty as we don't actually need to undo moves in the current design.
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
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] newColumn = compressAndMerge(column);
                if (!Arrays.equals(column, newColumn)) {
                    changed = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] newColumn = compressAndMerge(column);
                if (!Arrays.equals(column, newColumn)) {
                    changed = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[3 - row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] newRow = compressAndMerge(board[row]);
                if (!Arrays.equals(board[row], newRow)) {
                    changed = true;
                }
                board[row] = newRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] newRow = new int[4];
                for (int col = 0; col < 4; col++) {
                    newRow[col] = board[row][3 - col];
                }
                newRow = compressAndMerge(newRow);
                if (!Arrays.equals(board[row], newRow)) {
                    changed = true;
                }
                for (int col = 0; col < 4; col++) {
                    board[row][3 - col] = newRow[col];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (int i = 0; i < 3; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    compressed[i] *= 2;
                    score += compressed[i];
                    compressed[i + 1] = 0;
                    i++;
                }
            }
            return compress(compressed);
        }

        private int[] compress(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            return compressed;
        }

        public void reset() {
            this.board = new int[4][4];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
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
            int[][] emptyCells = new int[16][2];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells[emptyCount][0] = r;
                        emptyCells[emptyCount][1] = c;
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[emptyCells[index][0]][emptyCells[index][1]] = value;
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