
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int DEFAULT_SEED = 123456789L;
        private static final int SPAWN_FOUR_CHANCE = 10; // 1/10 chance to spawn a 4 instead of 2
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(this.board[r], 0, boardCopy[r], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return this.score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] == 0 ||
                            (r > 0 && this.board[r][c] == this.board[r - 1][c]) ||
                            (r < BOARD_SIZE - 1 && this.board[r][c] == this.board[r + 1][c]) ||
                            (c > 0 && this.board[r][c] == this.board[r][c - 1]) ||
                            (c < BOARD_SIZE - 1 && this.board[r][c] == this.board[r][c + 1])) {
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                List<Integer> nonZeroCells = new ArrayList<>();
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (this.board[r][c] != 0) {
                        nonZeroCells.add(this.board[r][c]);
                    }
                }
                compress(nonZeroCells);
                changed |= updateBoardColumn(c, nonZeroCells);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                List<Integer> nonZeroCells = new ArrayList<>();
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (this.board[r][c] != 0) {
                        nonZeroCells.add(this.board[r][c]);
                    }
                }
                compress(nonZeroCells);
                changed |= updateBoardColumnReversed(c, nonZeroCells);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                List<Integer> nonZeroCells = new ArrayList<>(Arrays.asList(board[r]));
                compress(nonZeroCells);
                changed |= updateBoardRow(r, nonZeroCells);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                List<Integer> nonZeroCells = new ArrayList<>(Arrays.asList(board[r]));
                compress(nonZeroCells);
                changed |= updateBoardRowReversed(r, nonZeroCells);
            }
            return changed;
        }

        private void compress(List<Integer> nonZeroCells) {
            for (int i = 0; i < nonZeroCells.size() - 1; i++) {
                if (nonZeroCells.get(i).equals(nonZeroCells.get(i + 1))) {
                    nonZeroCells.set(i, nonZeroCells.get(i) * 2);
                    this.score += nonZeroCells.get(i);
                    nonZeroCells.remove(i + 1);
                }
            }
        }

        private boolean updateBoardColumn(int c, List<Integer> nonZeroCells) {
            boolean changed = !equalColumns(c, nonZeroCells);
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r][c] = (r < nonZeroCells.size()) ? nonZeroCells.get(r) : 0;
            }
            return changed;
        }

        private boolean updateBoardRow(int r, List<Integer> nonZeroCells) {
            boolean changed = !equalRows(r, nonZeroCells);
            for (int c = 0; c < BOARD_SIZE; c++) {
                this.board[r][c] = (c < nonZeroCells.size()) ? nonZeroCells.get(c) : 0;
            }
            return changed;
        }

        private boolean updateBoardColumnReversed(int c, List<Integer> nonZeroCells) {
            Collections.reverse(nonZeroCells);
            boolean changed = !equalColumns(c, nonZeroCells);
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r][c] = (r < nonZeroCells.size()) ? nonZeroCells.get(r) : 0;
            }
            return changed;
        }

        private boolean updateBoardRowReversed(int r, List<Integer> nonZeroCells) {
            Collections.reverse(nonZeroCells);
            boolean changed = !equalRows(r, nonZeroCells);
            for (int c = 0; c < BOARD_SIZE; c++) {
                this.board[r][c] = (c < nonZeroCells.size()) ? nonZeroCells.get(c) : 0;
            }
            return changed;
        }

        private boolean equalColumns(int c, List<Integer> nonZeroCells) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (this.board[r][c] != (r < nonZeroCells.size() ? nonZeroCells.get(r) : 0)) {
                    return false;
                }
            }
            return true;
        }

        private boolean equalRows(int r, List<Integer> nonZeroCells) {
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (this.board[r][c] != (c < nonZeroCells.size() ? nonZeroCells.get(c) : 0)) {
                    return false;
                }
            }
            return true;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int idx = this.rng.nextInt(emptyCells.size());
                int value = (this.rng.nextInt(SPAWN_FOUR_CHANCE) == 0) ? 4 : 2;
                int emptyCell = emptyCells.get(idx);
                this.board[emptyCell / BOARD_SIZE][emptyCell % BOARD_SIZE] = value;
            }
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}