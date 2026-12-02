
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin, headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int DEFAULT_SEED = 123456789L;
        private static final int SPAWN_VALUE_FOUR_PROBABILITY = 10;

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, boardCopy[r], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (getEmptyCells().size() > 0) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideUp(c);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideDown(c);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideLeft(r);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideRight(r);
            }
            return changed;
        }

        private boolean slideUp(int col) {
            boolean changed = false;
            for (int r = 1; r < BOARD_SIZE; r++) {
                if (board[r][col] != 0) {
                    int targetRow = findTargetRowUp(r, col);
                    if (targetRow != r) {
                        changed = true;
                        board[targetRow][col] += board[r][col];
                        board[r][col] = 0;
                        if (targetRow < r - 1) {
                            changed = true;
                        }
                        score += board[targetRow][col];
                    }
                }
            }
            return changed;
        }

        private boolean slideDown(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                if (board[r][col] != 0) {
                    int targetRow = findTargetRowDown(r, col);
                    if (targetRow != r) {
                        changed = true;
                        board[targetRow][col] += board[r][col];
                        board[r][col] = 0;
                        if (targetRow > r + 1) {
                            changed = true;
                        }
                        score += board[targetRow][col];
                    }
                }
            }
            return changed;
        }

        private boolean slideLeft(int row) {
            boolean changed = false;
            for (int c = 1; c < BOARD_SIZE; c++) {
                if (board[row][c] != 0) {
                    int targetCol = findTargetColumnLeft(row, c);
                    if (targetCol != c) {
                        changed = true;
                        board[row][targetCol] += board[row][c];
                        board[row][c] = 0;
                        if (targetCol < c - 1) {
                            changed = true;
                        }
                        score += board[row][targetCol];
                    }
                }
            }
            return changed;
        }

        private boolean slideRight(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                if (board[row][c] != 0) {
                    int targetCol = findTargetColumnRight(row, c);
                    if (targetCol != c) {
                        changed = true;
                        board[row][targetCol] += board[row][c];
                        board[row][c] = 0;
                        if (targetCol > c + 1) {
                            changed = true;
                        }
                        score += board[row][targetCol];
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int row, int col) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] == 0 || board[r][col] == board[row][col]) {
                    return r;
                }
            }
            return row;
        }

        private int findTargetRowDown(int row, int col) {
            for (int r = BOARD_SIZE - 1; r > row; r--) {
                if (board[r][col] == 0 || board[r][col] == board[row][col]) {
                    return r;
                }
            }
            return row;
        }

        private int findTargetColumnLeft(int row, int col) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] == 0 || board[row][c] == board[row][col]) {
                    return c;
                }
            }
            return col;
        }

        private int findTargetColumnRight(int row, int col) {
            for (int c = BOARD_SIZE - 1; c > col; c--) {
                if (board[row][c] == 0 || board[row][c] == board[row][col]) {
                    return c;
                }
            }
            return col;
        }

        private void spawn() {
            int emptyCount = getEmptyCells().size();
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                setTile(index / BOARD_SIZE, index % BOARD_SIZE, value);
            }
        }

        private java.util.List<Integer> getEmptyCells() {
            java.util.List<Integer> emptyCells = new java.util.ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            return emptyCells;
        }

        private void setTile(int row, int col, int value) {
            board[row][col] = value;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}