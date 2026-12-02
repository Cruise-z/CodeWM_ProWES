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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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
            if (isMovePossible()) {
                return false;
            }
            return true;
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

        public void reset() {
            this.rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = board[i].clone();
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = new int[BOARD_SIZE * BOARD_SIZE];
            int emptyCount = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[emptyCount++] = i * BOARD_SIZE + j;
                    }
                }
            }

            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int cell = emptyCells[index];
                board[cell / BOARD_SIZE][cell % BOARD_SIZE] = value;
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (moveLine(column)) {
                    changed = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = column[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[BOARD_SIZE - 1 - row][col];
                }
                if (moveLine(column)) {
                    changed = true;
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[BOARD_SIZE - 1 - row][col] = column[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (moveLine(board[row])) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] reversedRow = new int[BOARD_SIZE];
                for (int col = 0; col < BOARD_SIZE; col++) {
                    reversedRow[col] = board[row][BOARD_SIZE - 1 - col];
                }
                if (moveLine(reversedRow)) {
                    changed = true;
                }
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][BOARD_SIZE - 1 - col] = reversedRow[col];
                }
            }
            return changed;
        }

        private boolean moveLine(int[] line) {
            boolean changed = false;
            int[] compressed = compress(line);
            int[] merged = merge(compressed);
            if (!Arrays.equals(line, merged)) {
                changed = true;
            }
            System.arraycopy(merged, 0, line, 0, BOARD_SIZE);
            return changed;
        }

        private int[] compress(int[] line) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int cell : line) {
                if (cell != 0) {
                    compressed[index++] = cell;
                }
            }
            return compressed;
        }

        private int[] merge(int[] line) {
            int[] merged = new int[BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                merged[i] = line[i];
            }
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (merged[i] == merged[i + 1] && merged[i] != 0) {
                    merged[i] *= 2;
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return compress(merged);
        }

        private boolean isMovePossible() {
            for (Direction dir : Direction.values()) {
                int[][] boardCopy = getBoard();
                if (move(dir)) {
                    setBoardFixture(boardCopy, spawnEnabled);
                    return true;
                }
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