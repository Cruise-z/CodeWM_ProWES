import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasZeroCell()) {
                return false;
            }
            for (Direction dir : Direction.values()) {
                if (canMove(dir)) {
                    return false;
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
            Arrays.stream(board).forEach(arr -> Arrays.fill(arr, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int pos = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (pos == index) {
                                board[r][c] = value;
                                return;
                            }
                            pos++;
                        }
                    }
                }
            }
        }

        private boolean hasZeroCell() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            int[][] copy = getBoard();
            switch (dir) {
                case UP:
                    return !Arrays.deepEquals(copy, compressUp(board));
                case DOWN:
                    return !Arrays.deepEquals(copy, compressDown(board));
                case LEFT:
                    return !Arrays.deepEquals(copy, compressLeft(board));
                case RIGHT:
                    return !Arrays.deepEquals(copy, compressRight(board));
            }
            return false;
        }

        private boolean moveUp() {
            int[][] prev = compressUp(board);
            boolean changed = !Arrays.deepEquals(prev, board);
            board = mergeUp(prev);
            return changed;
        }

        private boolean moveDown() {
            int[][] prev = compressDown(board);
            boolean changed = !Arrays.deepEquals(prev, board);
            board = mergeDown(prev);
            return changed;
        }

        private boolean moveLeft() {
            int[][] prev = compressLeft(board);
            boolean changed = !Arrays.deepEquals(prev, board);
            board = mergeLeft(prev);
            return changed;
        }

        private boolean moveRight() {
            int[][] prev = compressRight(board);
            boolean changed = !Arrays.deepEquals(prev, board);
            board = mergeRight(prev);
            return changed;
        }

        private int[][] compressUp(int[][] board) {
            int[][] compressed = new int[4][4];
            for (int c = 0; c < 4; c++) {
                int pos = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        compressed[pos][c] = board[r][c];
                        pos++;
                    }
                }
            }
            return compressed;
        }

        private int[][] compressDown(int[][] board) {
            int[][] compressed = new int[4][4];
            for (int c = 0; c < 4; c++) {
                int pos = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        compressed[pos][c] = board[r][c];
                        pos--;
                    }
                }
            }
            return compressed;
        }

        private int[][] compressLeft(int[][] board) {
            int[][] compressed = new int[4][4];
            for (int r = 0; r < 4; r++) {
                int pos = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        compressed[r][pos] = board[r][c];
                        pos++;
                    }
                }
            }
            return compressed;
        }

        private int[][] compressRight(int[][] board) {
            int[][] compressed = new int[4][4];
            for (int r = 0; r < 4; r++) {
                int pos = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        compressed[r][pos] = board[r][c];
                        pos--;
                    }
                }
            }
            return compressed;
        }

        private int[][] mergeUp(int[][] board) {
            for (int c = 0; c < 4; c++) {
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        board[r][c] += board[r + 1][c];
                        score += board[r][c];
                        board[r + 1][c] = 0;
                        compressUp(board);
                        break;
                    }
                }
            }
            return board;
        }

        private int[][] mergeDown(int[][] board) {
            for (int c = 0; c < 4; c++) {
                for (int r = 3; r > 0; r--) {
                    if (board[r][c] == board[r - 1][c]) {
                        board[r][c] += board[r - 1][c];
                        score += board[r][c];
                        board[r - 1][c] = 0;
                        compressDown(board);
                        break;
                    }
                }
            }
            return board;
        }

        private int[][] mergeLeft(int[][] board) {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        board[r][c] += board[r][c + 1];
                        score += board[r][c];
                        board[r][c + 1] = 0;
                        compressLeft(board);
                        break;
                    }
                }
            }
            return board;
        }

        private int[][] mergeRight(int[][] board) {
            for (int r = 0; r < 4; r++) {
                for (int c = 3; c > 0; c--) {
                    if (board[r][c] == board[r][c - 1]) {
                        board[r][c] += board[r][c - 1];
                        score += board[r][c];
                        board[r][c - 1] = 0;
                        compressRight(board);
                        break;
                    }
                }
            }
            return board;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}