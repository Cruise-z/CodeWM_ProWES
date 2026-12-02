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
                    if (canMerge(r, c)) {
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
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int index = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (index == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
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

        private boolean canMerge(int r, int c) {
            if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    for (int rr = 0; rr < r; rr++) {
                        if (board[rr][c] == 0) {
                            board[rr][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                            r--;
                            break;
                        } else if (board[rr][c] == board[r][c]) {
                            board[rr][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[rr][c];
                            changed = true;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    for (int rr = BOARD_SIZE - 1; rr > r; rr--) {
                        if (board[rr][c] == 0) {
                            board[rr][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                            r++;
                            break;
                        } else if (board[rr][c] == board[r][c]) {
                            board[rr][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[rr][c];
                            changed = true;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    for (int cc = 0; cc < c; cc++) {
                        if (board[r][cc] == 0) {
                            board[r][cc] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                            c--;
                            break;
                        } else if (board[r][cc] == board[r][c]) {
                            board[r][cc] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][cc];
                            changed = true;
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] == 0) {
                        continue;
                    }
                    for (int cc = BOARD_SIZE - 1; cc > c; cc--) {
                        if (board[r][cc] == 0) {
                            board[r][cc] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                            c++;
                            break;
                        } else if (board[r][cc] == board[r][c]) {
                            board[r][cc] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][cc];
                            changed = true;
                            break;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}