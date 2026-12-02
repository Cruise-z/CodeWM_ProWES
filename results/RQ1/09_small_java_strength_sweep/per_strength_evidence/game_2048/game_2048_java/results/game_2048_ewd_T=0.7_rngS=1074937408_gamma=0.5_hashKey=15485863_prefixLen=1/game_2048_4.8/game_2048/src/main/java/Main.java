import java.util.Arrays;
import java.util.Random;
import org.junit.jupiter.api.Assertions;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;
        private static final int BOARD_SIZE = 4;
        private static final int DEFAULT_SEED = 123456789L;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copiedBoard;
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
                    if (board[r][c] == 0 || canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            int[][] directions = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (isValidPosition(nr, nc) && board[r][c] == board[nr][nc]) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int r, int c) {
            return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
        }

        public boolean move(Direction dir) {
            int[][] oldBoard = copyBoard();
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean changed = !Arrays.deepEquals(getBoard(), oldBoard);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private int[][] copyBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copiedBoard;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                shiftColumnUp(c);
                mergeColumnUp(c);
                shiftColumnUp(c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                shiftColumnDown(c);
                mergeColumnDown(c);
                shiftColumnDown(c);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                shiftRowLeft(r);
                mergeRowLeft(r);
                shiftRowLeft(r);
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                shiftRowRight(r);
                mergeRowRight(r);
                shiftRowRight(r);
            }
        }

        private void shiftColumnUp(int c) {
            int firstEmpty = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (board[r][c] == 0 && firstEmpty == -1) {
                    firstEmpty = r;
                }
                if (board[r][c] != 0 && firstEmpty != -1) {
                    board[firstEmpty][c] = board[r][c];
                    board[r][c] = 0;
                    firstEmpty++;
                }
            }
        }

        private void shiftColumnDown(int c) {
            int lastEmpty = -1;
            for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                if (board[r][c] == 0 && lastEmpty == -1) {
                    lastEmpty = r;
                }
                if (board[r][c] != 0 && lastEmpty != -1) {
                    board[lastEmpty][c] = board[r][c];
                    board[r][c] = 0;
                    lastEmpty--;
                }
            }
        }

        private void shiftRowLeft(int r) {
            int firstEmpty = -1;
            for (int c = 0; c < BOARD_SIZE; c++) {
                if (board[r][c] == 0 && firstEmpty == -1) {
                    firstEmpty = c;
                }
                if (board[r][c] != 0 && firstEmpty != -1) {
                    board[r][firstEmpty] = board[r][c];
                    board[r][c] = 0;
                    firstEmpty++;
                }
            }
        }

        private void shiftRowRight(int r) {
            int lastEmpty = -1;
            for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                if (board[r][c] == 0 && lastEmpty == -1) {
                    lastEmpty = c;
                }
                if (board[r][c] != 0 && lastEmpty != -1) {
                    board[r][lastEmpty] = board[r][c];
                    board[r][c] = 0;
                    lastEmpty--;
                }
            }
        }

        private void mergeColumnUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == board[r + 1][c] && board[r][c] != 0) {
                    board[r][c] *= 2;
                    score += board[r][c];
                    board[r + 1][c] = 0;
                }
            }
        }

        private void mergeColumnDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == board[r - 1][c] && board[r][c] != 0) {
                    board[r][c] *= 2;
                    score += board[r][c];
                    board[r - 1][c] = 0;
                }
            }
        }

        private void mergeRowLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[r][c] == board[r][c + 1] && board[r][c] != 0) {
                    board[r][c] *= 2;
                    score += board[r][c];
                    board[r][c + 1] = 0;
                }
            }
        }

        private void mergeRowRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[r][c] == board[r][c - 1] && board[r][c] != 0) {
                    board[r][c] *= 2;
                    score += board[r][c];
                    board[r][c - 1] = 0;
                }
            }
        }

        private void spawn() {
            int emptyTiles = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyTiles++;
                    }
                }
            }
            int targetIndex = rng.nextInt(emptyTiles);
            int indexCounter = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        indexCounter++;
                        if (indexCounter == targetIndex) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                        }
                    }
                }
            }
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    // MainTest will be in the same package for testing purposes as per the instructions
}