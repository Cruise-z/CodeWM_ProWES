
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int SPAWN_PROBABILITY = 10; // 1/10 chance for a 4 tile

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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c])
                            || (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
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

        private void spawnTile() {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int spawnIndex = rng.nextInt(emptyCount);
                int value = (rng.nextInt(SPAWN_PROBABILITY) == 0) ? 4 : 2;
                int currentIndex = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        if (board[r][c] == 0) {
                            if (currentIndex == spawnIndex) {
                                board[r][c] = value;
                                return;
                            }
                            currentIndex++;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= compressColumnUp(c);
                changed |= mergeColumnUp(c);
                changed |= compressColumnUp(c);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= compressColumnDown(c);
                changed |= mergeColumnDown(c);
                changed |= compressColumnDown(c);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= compressRowLeft(r);
                changed |= mergeRowLeft(r);
                changed |= compressRowLeft(r);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= compressRowRight(r);
                changed |= mergeRowRight(r);
                changed |= compressRowRight(r);
            }
            return changed;
        }

        private boolean compressColumnUp(int col) {
            boolean changed = false;
            for (int r = 1; r < BOARD_SIZE; r++) {
                if (board[r][col] != 0) {
                    int destRow = findDestinationRowUp(r, col);
                    if (destRow != r) {
                        board[destRow][col] = board[r][col];
                        board[r][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean compressColumnDown(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                if (board[r][col] != 0) {
                    int destRow = findDestinationRowDown(r, col);
                    if (destRow != r) {
                        board[destRow][col] = board[r][col];
                        board[r][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean compressRowLeft(int row) {
            boolean changed = false;
            for (int c = 1; c < BOARD_SIZE; c++) {
                if (board[row][c] != 0) {
                    int destCol = findDestinationColLeft(row, c);
                    if (destCol != c) {
                        board[row][destCol] = board[row][c];
                        board[row][c] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean compressRowRight(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                if (board[row][c] != 0) {
                    int destCol = findDestinationColRight(row, c);
                    if (destCol != c) {
                        board[row][destCol] = board[row][c];
                        board[row][c] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean mergeColumnUp(int col) {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][col] != 0 && board[r][col] == board[r + 1][col]) {
                    board[r][col] += board[r + 1][col];
                    board[r + 1][col] = 0;
                    score += board[r][col];
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeColumnDown(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][col] != 0 && board[r][col] == board[r - 1][col]) {
                    board[r][col] += board[r - 1][col];
                    board[r - 1][col] = 0;
                    score += board[r][col];
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeRowLeft(int row) {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[row][c] != 0 && board[row][c] == board[row][c + 1]) {
                    board[row][c] += board[row][c + 1];
                    board[row][c + 1] = 0;
                    score += board[row][c];
                    changed = true;
                }
            }
            return changed;
        }

        private boolean mergeRowRight(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[row][c] != 0 && board[row][c] == board[row][c - 1]) {
                    board[row][c] += board[row][c - 1];
                    board[row][c - 1] = 0;
                    score += board[row][c];
                    changed = true;
                }
            }
            return changed;
        }

        private int findDestinationRowUp(int row, int col) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] == 0 || board[r][col] == board[row][col]) {
                    return r;
                }
            }
            return row;
        }

        private int findDestinationRowDown(int row, int col) {
            for (int r = BOARD_SIZE - 1; r > row; r--) {
                if (board[r][col] == 0 || board[r][col] == board[row][col]) {
                    return r;
                }
            }
            return row;
        }

        private int findDestinationColLeft(int row, int col) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] == 0 || board[row][c] == board[row][col]) {
                    return c;
                }
            }
            return col;
        }

        private int findDestinationColRight(int row, int col) {
            for (int c = BOARD_SIZE - 1; c > col; c--) {
                if (board[row][c] == 0 || board[row][c] == board[row][col]) {
                    return c;
                }
            }
            return col;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}