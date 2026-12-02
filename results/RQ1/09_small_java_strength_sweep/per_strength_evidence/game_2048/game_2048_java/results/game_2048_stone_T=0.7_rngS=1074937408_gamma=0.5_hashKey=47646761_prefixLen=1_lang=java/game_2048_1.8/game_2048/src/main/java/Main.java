import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            return deepCopy(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            this.board = deepCopy(board);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == targetIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 1; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j - 1] == 0 || board[i][j] == board[i][j - 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] != 0 && (board[i][j + 1] == 0 || board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int j = 0; j < BOARD_SIZE; j++) {
                for (int i = 1; i < BOARD_SIZE; i++) {
                    if (board[i][j] != 0 && (board[i - 1][j] == 0 || board[i][j] == board[i - 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int j = 0; j < BOARD_SIZE; j++) {
                for (int i = 0; i < BOARD_SIZE - 1; i++) {
                    if (board[i][j] != 0 && (board[i + 1][j] == 0 || board[i][j] == board[i + 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] row = board[i];
                int[] newRow = new int[BOARD_SIZE];
                int pos = 0;
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (row[j] != 0) {
                        if (pos > 0 && newRow[pos - 1] == row[j]) {
                            newRow[pos - 1] *= 2;
                            score += newRow[pos - 1];
                            changed = true;
                        } else {
                            newRow[pos++] = row[j];
                        }
                    }
                }
                if (!Arrays.equals(row, newRow)) {
                    changed = true;
                }
                board[i] = newRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] row = board[i];
                int[] newRow = new int[BOARD_SIZE];
                int pos = BOARD_SIZE - 1;
                for (int j = BOARD_SIZE - 1; j >= 0; j--) {
                    if (row[j] != 0) {
                        if (pos < BOARD_SIZE - 1 && newRow[pos + 1] == row[j]) {
                            newRow[pos + 1] *= 2;
                            score += newRow[pos + 1];
                            changed = true;
                        } else {
                            newRow[pos--] = row[j];
                        }
                    }
                }
                if (!Arrays.equals(row, newRow)) {
                    changed = true;
                }
                board[i] = newRow;
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] col = new int[BOARD_SIZE];
                int[] newCol = new int[BOARD_SIZE];
                int pos = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    col[i] = board[i][j];
                    if (col[i] != 0) {
                        if (pos > 0 && newCol[pos - 1] == col[i]) {
                            newCol[pos - 1] *= 2;
                            score += newCol[pos - 1];
                            changed = true;
                        } else {
                            newCol[pos++] = col[i];
                        }
                    }
                }
                if (!Arrays.equals(col, newCol)) {
                    changed = true;
                }
                for (int i = 0; i < BOARD_SIZE; i++) {
                    board[i][j] = newCol[i];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] col = new int[BOARD_SIZE];
                int[] newCol = new int[BOARD_SIZE];
                int pos = BOARD_SIZE - 1;
                for (int i = BOARD_SIZE - 1; i >= 0; i--) {
                    col[i] = board[i][j];
                    if (col[i] != 0) {
                        if (pos < BOARD_SIZE - 1 && newCol[pos + 1] == col[i]) {
                            newCol[pos + 1] *= 2;
                            score += newCol[pos + 1];
                            changed = true;
                        } else {
                            newCol[pos--] = col[i];
                        }
                    }
                }
                if (!Arrays.equals(col, newCol)) {
                    changed = true;
                }
                for (int i = 0; i < BOARD_SIZE; i++) {
                    board[i][j] = newCol[i];
                }
            }
            return changed;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}