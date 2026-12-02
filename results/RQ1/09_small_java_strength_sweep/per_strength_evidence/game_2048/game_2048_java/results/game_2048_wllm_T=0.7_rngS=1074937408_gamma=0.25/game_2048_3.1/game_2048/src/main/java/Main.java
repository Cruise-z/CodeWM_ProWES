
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
        private static final int SPAWN_VALUE_FOUR_PROBABILITY = 10; // 1/10 chance for 4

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
                spawnTile();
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
            if (isMovePossible(Direction.UP) || isMovePossible(Direction.DOWN) ||
                isMovePossible(Direction.LEFT) || isMovePossible(Direction.RIGHT)) {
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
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
                changed |= slideAndMergeColumnUp(c);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideAndMergeColumnDown(c);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideAndMergeRowLeft(r);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideAndMergeRowRight(r);
            }
            return changed;
        }

        private boolean isMovePossible(Direction dir) {
            switch (dir) {
                case UP:
                    return anyMergeOrSlidePossibleUp();
                case DOWN:
                    return anyMergeOrSlidePossibleDown();
                case LEFT:
                    return anyMergeOrSlidePossibleLeft();
                case RIGHT:
                    return anyMergeOrSlidePossibleRight();
            }
            return false;
        }

        private boolean anyMergeOrSlidePossibleUp() {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r + 1 < BOARD_SIZE && board[r][c] == board[r + 1][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean anyMergeOrSlidePossibleDown() {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r - 1 > 0 && board[r][c] == board[r - 1][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean anyMergeOrSlidePossibleLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == 0 || (c + 1 < BOARD_SIZE && board[r][c] == board[r][c + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean anyMergeOrSlidePossibleRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    if (board[r][c] == 0 || (c - 1 > 0 && board[r][c] == board[r][c - 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean slideAndMergeColumnUp(int col) {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                for (int r1 = r + 1; r1 < BOARD_SIZE; r1++) {
                    if (board[r1][col] != 0) {
                        if (board[r][col] == 0 || board[r][col] == board[r1][col]) {
                            changed = true;
                            if (board[r][col] == board[r1][col]) {
                                board[r][col] += board[r1][col];
                                score += board[r][col];
                            } else {
                                board[r][col] = board[r1][col];
                            }
                            board[r1][col] = 0;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideAndMergeColumnDown(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                for (int r1 = r - 1; r1 >= 0; r1--) {
                    if (board[r1][col] != 0) {
                        if (board[r][col] == 0 || board[r][col] == board[r1][col]) {
                            changed = true;
                            if (board[r][col] == board[r1][col]) {
                                board[r][col] += board[r1][col];
                                score += board[r][col];
                            } else {
                                board[r][col] = board[r1][col];
                            }
                            board[r1][col] = 0;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideAndMergeRowLeft(int row) {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                for (int c1 = c + 1; c1 < BOARD_SIZE; c1++) {
                    if (board[row][c1] != 0) {
                        if (board[row][c] == 0 || board[row][c] == board[row][c1]) {
                            changed = true;
                            if (board[row][c] == board[row][c1]) {
                                board[row][c] += board[row][c1];
                                score += board[row][c];
                            } else {
                                board[row][c] = board[row][c1];
                            }
                            board[row][c1] = 0;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean slideAndMergeRowRight(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                for (int c1 = c - 1; c1 >= 0; c1--) {
                    if (board[row][c1] != 0) {
                        if (board[row][c] == 0 || board[row][c] == board[row][c1]) {
                            changed = true;
                            if (board[row][c] == board[row][c1]) {
                                board[row][c] += board[row][c1];
                                score += board[row][c];
                            } else {
                                board[row][c] = board[row][c1];
                            }
                            board[row][c1] = 0;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private void spawnTile() {
            int emptyCount = countEmptyCells();
            if (emptyCount > 0) {
                int spawnIndex = rng.nextInt(emptyCount);
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                setRandomEmptyCell(spawnIndex, value);
            }
        }

        private int countEmptyCells() {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            return emptyCount;
        }

        private void setRandomEmptyCell(int index, int value) {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (emptyCount == index) {
                            board[r][c] = value;
                            return;
                        }
                        emptyCount++;
                    }
                }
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