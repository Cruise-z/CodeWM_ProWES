
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int SPAWN_VAL_PROB = 10; // 1/10 chance for value 4
        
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
            return deepCopy(board);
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || 
                        (r + 1 < BOARD_SIZE && board[r][c] == board[r + 1][c]) ||
                        (c + 1 < BOARD_SIZE && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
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
                changed |= slideUpColumn(c);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideDownColumn(c);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideLeftRow(r);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideRightRow(r);
            }
            return changed;
        }

        private boolean slideUpColumn(int col) {
            int writePos = 0;
            Integer lastVal = null;
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][col] != 0) {
                    if (lastVal == null) {
                        lastVal = board[r][col];
                    } else if (lastVal.equals(board[r][col])) {
                        board[writePos][col] = lastVal * 2;
                        score += lastVal * 2;
                        changed = true;
                        lastVal = null;
                        writePos++;
                    } else {
                        board[writePos][col] = lastVal;
                        changed |= writePos != r;
                        lastVal = board[r][col];
                        writePos++;
                    }
                }
            }
            if (lastVal != null) {
                board[writePos][col] = lastVal;
                changed |= writePos != BOARD_SIZE - 1;
            }
            for (int r = writePos + 1; r < BOARD_SIZE; r++) {
                changed |= board[r][col] != 0;
                board[r][col] = 0;
            }
            return changed;
        }

        private boolean slideDownColumn(int col) {
            int writePos = BOARD_SIZE - 1;
            Integer lastVal = null;
            boolean changed = false;
            for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                if (board[r][col] != 0) {
                    if (lastVal == null) {
                        lastVal = board[r][col];
                    } else if (lastVal.equals(board[r][col])) {
                        board[writePos][col] = lastVal * 2;
                        score += lastVal * 2;
                        changed = true;
                        lastVal = null;
                        writePos--;
                    } else {
                        board[writePos][col] = lastVal;
                        changed |= writePos != r;
                        lastVal = board[r][col];
                        writePos--;
                    }
                }
            }
            if (lastVal != null) {
                board[writePos][col] = lastVal;
                changed |= writePos != 0;
            }
            for (int r = writePos - 1; r >= 0; r--) {
                changed |= board[r][col] != 0;
                board[r][col] = 0;
            }
            return changed;
        }

        private boolean slideLeftRow(int row) {
            int writePos = 0;
            Integer lastVal = null;
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (board[row][c] != 0) {
                    if (lastVal == null) {
                        lastVal = board[row][c];
                    } else if (lastVal.equals(board[row][c])) {
                        board[row][writePos] = lastVal * 2;
                        score += lastVal * 2;
                        changed = true;
                        lastVal = null;
                        writePos++;
                    } else {
                        board[row][writePos] = lastVal;
                        changed |= writePos != c;
                        lastVal = board[row][c];
                        writePos++;
                    }
                }
            }
            if (lastVal != null) {
                board[row][writePos] = lastVal;
                changed |= writePos != BOARD_SIZE - 1;
            }
            for (int c = writePos + 1; c < BOARD_SIZE; c++) {
                changed |= board[row][c] != 0;
                board[row][c] = 0;
            }
            return changed;
        }

        private boolean slideRightRow(int row) {
            int writePos = BOARD_SIZE - 1;
            Integer lastVal = null;
            boolean changed = false;
            for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                if (board[row][c] != 0) {
                    if (lastVal == null) {
                        lastVal = board[row][c];
                    } else if (lastVal.equals(board[row][c])) {
                        board[row][writePos] = lastVal * 2;
                        score += lastVal * 2;
                        changed = true;
                        lastVal = null;
                        writePos--;
                    } else {
                        board[row][writePos] = lastVal;
                        changed |= writePos != c;
                        lastVal = board[row][c];
                        writePos--;
                    }
                }
            }
            if (lastVal != null) {
                board[row][writePos] = lastVal;
                changed |= writePos != 0;
            }
            for (int c = writePos - 1; c >= 0; c--) {
                changed |= board[row][c] != 0;
                board[row][c] = 0;
            }
            return changed;
        }

        private void spawn() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int idx = rng.nextInt(emptyCells.size());
                int cellPos = emptyCells.get(idx);
                int row = cellPos / BOARD_SIZE;
                int col = cellPos % BOARD_SIZE;
                board[row][col] = (rng.nextInt(SPAWN_VAL_PROB) == 0) ? 4 : 2;
            }
        }

        private int[][] deepCopy(int[][] matrix) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(matrix[r], 0, copy[r], 0, BOARD_SIZE);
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