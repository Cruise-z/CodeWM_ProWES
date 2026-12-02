import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copyBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copyBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copyBoard;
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
            int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];
                if (isValidPosition(nr, nc) && board[nr][nc] == board[r][c]) {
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
            int[][] copyBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copyBoard[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copyBoard;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                slideAndCombine(0, 1, c, 0, -1);
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                slideAndCombine(BOARD_SIZE - 1, -1, c, 0, 1);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                slideAndCombine(0, 1, r, -1, 0);
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                slideAndCombine(BOARD_SIZE - 1, -1, r, 1, 0);
            }
        }

        private void slideAndCombine(int start, int dr, int fixedIndex, int dc1, int dc2) {
            for (int c = start; isValidPosition(c, fixedIndex); c += dr) {
                if (board[fixedIndex][c] == 0) {
                    continue;
                }
                int targetRow = fixedIndex;
                int targetCol = c;
                if (isValidPosition(targetRow + dc1, targetCol + dc2)) {
                    int targetValue = board[targetRow + dc1][targetCol + dc2];
                    if (targetValue > 0 && targetValue == board[targetRow][targetCol]) {
                        board[targetRow + dc1][targetCol + dc2] *= 2;
                        board[targetRow][targetCol] = 0;
                        score += board[targetRow + dc1][targetCol + dc2];
                        return;
                    } else if (targetValue == 0) {
                        while (isValidPosition(targetRow + dc1, targetCol + dc2)) {
                            board[targetRow + dc1][targetCol + dc2] = board[targetRow + dc1 - dc1][targetCol + dc2 - dc2];
                            board[targetRow + dc1 - dc1][targetCol + dc2 - dc2] = 0;
                            targetRow += dc1;
                            targetCol += dc2;
                        }
                    }
                }
                if (targetRow == fixedIndex && targetCol == c) {
                    continue;
                }
                board[targetRow][targetCol] = board[fixedIndex][c];
                board[fixedIndex][c] = 0;
            }
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCellCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCellCount++;
                    }
                }
            }
            int targetIndex = rng.nextInt(emptyCellCount);
            for (int r = 0, i = -1; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        i++;
                        if (i == targetIndex) {
                            board[r][c] = value;
                            return;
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
            spawn();
            spawn();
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