import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(RANDOM_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (isAvailableCell()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if ((i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j])
                            || (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCells = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int targetCell = rng.nextInt(emptyCells);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (targetCell == 0) {
                            board[i][j] = value;
                            return;
                        }
                        targetCell--;
                    }
                }
            }
        }

        private boolean isAvailableCell() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean compress(int[] row) {
            boolean changed = false;
            int pos = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (row[i] != 0) {
                    if (pos != i) {
                        changed = true;
                        row[pos] = row[i];
                        row[i] = 0;
                        pos++;
                    } else {
                        pos++;
                    }
                }
            }
            return changed;
        }

        private boolean merge(int[] row) {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    row[i] *= 2;
                    score += row[i];
                    row[i + 1] = 0;
                    changed = true;
                }
            }
            return changed;
        }

        private boolean processRow(int[] row) {
            boolean changed1 = compress(row);
            boolean changed2 = merge(row);
            boolean changed3 = compress(row);
            return changed1 || changed2 || changed3;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (processRow(column)) {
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
                if (processRow(column)) {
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
            for (int[] row : board) {
                if (processRow(row)) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int[] row : board) {
                int[] reversedRow = new int[BOARD_SIZE];
                for (int i = 0; i < BOARD_SIZE; i++) {
                    reversedRow[i] = row[BOARD_SIZE - 1 - i];
                }
                if (processRow(reversedRow)) {
                    changed = true;
                }
                for (int i = 0; i < BOARD_SIZE; i++) {
                    row[BOARD_SIZE - 1 - i] = reversedRow[i];
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}