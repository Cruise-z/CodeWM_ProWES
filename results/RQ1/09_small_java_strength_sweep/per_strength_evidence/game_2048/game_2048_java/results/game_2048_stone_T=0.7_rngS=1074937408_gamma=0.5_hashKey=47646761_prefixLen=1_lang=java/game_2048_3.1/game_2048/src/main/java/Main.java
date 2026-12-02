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
                for (int cell : row) {
                    if (cell >= 2048) {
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
            int spawnIndex = rng.nextInt(emptyCount);
            int current = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (current == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        current++;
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
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i - 1][j] == 0 || board[i][j] == board[i - 1][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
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
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[i] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] row = board[i];
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                merged = reverse(merged);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[i] = merged;
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] column = getColumn(j);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                }
                setColumn(j, merged);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < BOARD_SIZE; j++) {
                int[] column = getColumn(j);
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                merged = reverse(merged);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                }
                setColumn(j, merged);
            }
            return changed;
        }

        private int[] compress(int[] tiles) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int tile : tiles) {
                if (tile != 0) {
                    compressed[index++] = tile;
                }
            }
            return compressed;
        }

        private int[] merge(int[] tiles) {
            int[] merged = Arrays.copyOf(tiles, BOARD_SIZE);
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (merged[i] != 0 && merged[i] == merged[i + 1]) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return compress(merged);
        }

        private int[] reverse(int[] tiles) {
            int[] reversed = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                reversed[BOARD_SIZE - 1 - i] = tiles[i];
            }
            return reversed;
        }

        private int[] getColumn(int colIndex) {
            int[] column = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                column[i] = board[i][colIndex];
            }
            return column;
        }

        private void setColumn(int colIndex, int[] column) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                board[i][colIndex] = column[i];
            }
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                copy[i] = Arrays.copyOf(original[i], BOARD_SIZE);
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