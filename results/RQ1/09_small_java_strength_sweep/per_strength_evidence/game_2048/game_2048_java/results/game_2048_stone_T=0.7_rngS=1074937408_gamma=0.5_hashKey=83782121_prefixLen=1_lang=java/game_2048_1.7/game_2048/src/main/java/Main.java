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
            if (hasEmptyCell()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                    if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            this.rng.setSeed(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            if (!hasEmptyCell()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            int pos = rng.nextInt(count);
            count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (count == pos) {
                            board[r][c] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                int index = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = 0;
                }
                int newRow = 0;
                for (int i = 0; i < index; i++) {
                    if (i < index - 1 && column[i] == column[i + 1]) {
                        board[newRow++][c] = column[i] * 2;
                        score += column[i] * 2;
                        i++;
                    } else {
                        board[newRow++][c] = column[i];
                    }
                }
                if (!Arrays.equals(column, board[c])) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                int index = 0;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = 0;
                }
                int newRow = BOARD_SIZE - 1;
                for (int i = 0; i < index; i++) {
                    if (i < index - 1 && column[i] == column[i + 1]) {
                        board[newRow--][c] = column[i] * 2;
                        score += column[i] * 2;
                        i++;
                    } else {
                        board[newRow--][c] = column[i];
                    }
                }
                if (!Arrays.equals(column, board[c])) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                int index = 0;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        row[index++] = board[r][c];
                    }
                }
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = 0;
                }
                int newCol = 0;
                for (int i = 0; i < index; i++) {
                    if (i < index - 1 && row[i] == row[i + 1]) {
                        board[r][newCol++] = row[i] * 2;
                        score += row[i] * 2;
                        i++;
                    } else {
                        board[r][newCol++] = row[i];
                    }
                }
                if (!Arrays.equals(row, board[r])) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                int index = 0;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row[index++] = board[r][c];
                    }
                }
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = 0;
                }
                int newCol = BOARD_SIZE - 1;
                for (int i = 0; i < index; i++) {
                    if (i < index - 1 && row[i] == row[i + 1]) {
                        board[r][newCol--] = row[i] * 2;
                        score += row[i] * 2;
                        i++;
                    } else {
                        board[r][newCol--] = row[i];
                    }
                }
                if (!Arrays.equals(row, board[r])) {
                    changed = true;
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}