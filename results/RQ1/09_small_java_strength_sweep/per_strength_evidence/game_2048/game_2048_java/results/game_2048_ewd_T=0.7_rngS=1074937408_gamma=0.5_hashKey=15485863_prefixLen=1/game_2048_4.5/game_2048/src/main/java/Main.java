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

        private int getRandomTileValue() {
            return rng.nextInt(10) == 0 ? 4 : 2;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = -1;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        currentIndex++;
                        if (currentIndex == targetIndex) {
                            board[r][c] = getRandomTileValue();
                            return;
                        }
                    }
                }
            }
        }

        private boolean performMove(Direction dir) {
            int[][] initialBoard = copyBoard();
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
            return !Arrays.deepEquals(initialBoard, board);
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
                combineUp(c);
                shiftColumnUp(c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                shiftColumnDown(c);
                combineDown(c);
                shiftColumnDown(c);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                shiftRowLeft(r);
                combineLeft(r);
                shiftRowLeft(r);
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                shiftRowRight(r);
                combineRight(r);
                shiftRowRight(r);
            }
        }

        private void shiftColumnUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == 0) {
                    int temp = board[r][c];
                    board[r][c] = board[r + 1][c];
                    board[r + 1][c] = temp;
                }
            }
        }

        private void shiftColumnDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == 0) {
                    int temp = board[r][c];
                    board[r][c] = board[r - 1][c];
                    board[r - 1][c] = temp;
                }
            }
        }

        private void shiftRowLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[r][c] == 0) {
                    int temp = board[r][c];
                    board[r][c] = board[r][c + 1];
                    board[r][c + 1] = temp;
                }
            }
        }

        private void shiftRowRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[r][c] == 0) {
                    int temp = board[r][c];
                    board[r][c] = board[r][c - 1];
                    board[r][c - 1] = temp;
                }
            }
        }

        private void combineUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == board[r + 1][c]) {
                    int newValue = board[r][c] * 2;
                    board[r][c] = newValue;
                    board[r + 1][c] = 0;
                    score += newValue;
                    return;
                }
            }
        }

        private void combineDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == board[r - 1][c]) {
                    int newValue = board[r][c] * 2;
                    board[r][c] = newValue;
                    board[r - 1][c] = 0;
                    score += newValue;
                    return;
                }
            }
        }

        private void combineLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[r][c] == board[r][c + 1]) {
                    int newValue = board[r][c] * 2;
                    board[r][c] = newValue;
                    board[r][c + 1] = 0;
                    score += newValue;
                    return;
                }
            }
        }

        private void combineRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[r][c] == board[r][c - 1]) {
                    int newValue = board[r][c] * 2;
                    board[r][c] = newValue;
                    board[r][c - 1] = 0;
                    score += newValue;
                    return;
                }
            }
        }

        public boolean move(Direction dir) {
            boolean moved = performMove(dir);
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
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
}