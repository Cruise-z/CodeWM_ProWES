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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                int row = emptyCells[index] / BOARD_SIZE;
                int col = emptyCells[index] % BOARD_SIZE;
                board[row][col] = value;
            }
        }

        private int[] getEmptyCells() {
            return Arrays.stream(board)
                    .flatMapToInt(Arrays::stream)
                    .boxed()
                    .collect(java.util.stream.Collectors.toList())
                    .stream()
                    .filter(cell -> cell == 0)
                    .mapToInt(i -> i)
                    .toArray();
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    for (int tr = r + 1; tr < BOARD_SIZE; tr++) {
                        if (board[tr][c] != 0) {
                            if (board[r][c] == 0) {
                                board[r][c] = board[tr][c];
                                board[tr][c] = 0;
                                changed = true;
                                tr--; // Stay in the same position to check again
                            } else if (board[r][c] == board[tr][c]) {
                                board[r][c] *= 2;
                                board[tr][c] = 0;
                                score += board[r][c];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    for (int tr = r - 1; tr >= 0; tr--) {
                        if (board[tr][c] != 0) {
                            if (board[r][c] == 0) {
                                board[r][c] = board[tr][c];
                                board[tr][c] = 0;
                                changed = true;
                                tr++; // Stay in the same position to check again
                            } else if (board[r][c] == board[tr][c]) {
                                board[r][c] *= 2;
                                board[tr][c] = 0;
                                score += board[r][c];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    for (int tc = c + 1; tc < BOARD_SIZE; tc++) {
                        if (board[r][tc] != 0) {
                            if (board[r][c] == 0) {
                                board[r][c] = board[r][tc];
                                board[r][tc] = 0;
                                changed = true;
                                tc--; // Stay in the same position to check again
                            } else if (board[r][c] == board[r][tc]) {
                                board[r][c] *= 2;
                                board[r][tc] = 0;
                                score += board[r][c];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    for (int tc = c - 1; tc >= 0; tc--) {
                        if (board[r][tc] != 0) {
                            if (board[r][c] == 0) {
                                board[r][c] = board[r][tc];
                                board[r][tc] = 0;
                                changed = true;
                                tc++; // Stay in the same position to check again
                            } else if (board[r][c] == board[r][tc]) {
                                board[r][c] *= 2;
                                board[r][tc] = 0;
                                score += board[r][c];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}