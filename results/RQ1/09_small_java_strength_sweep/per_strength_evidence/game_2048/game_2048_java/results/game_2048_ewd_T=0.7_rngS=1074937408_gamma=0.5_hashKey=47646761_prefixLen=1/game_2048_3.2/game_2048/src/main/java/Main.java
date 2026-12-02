
import java.util.Arrays;
import java.util.Random;

public class Main {

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(RANDOM_SEED);
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCellsCount = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 && --spawnIndex == -1) {
                        board[i][j] = value;
                        return;
                    }
                }
            }
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    copiedBoard[i][j] = board[i][j];
                }
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 ||
                        (i > 0 && board[i][j] == board[i - 1][j]) ||
                        (j > 0 && board[i][j] == board[i][j - 1]) ||
                        (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) ||
                        (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void moveRow(int[] row, Direction dir) {
            int targetIndex = dir == Direction.RIGHT ? BOARD_SIZE - 1 : 0;
            int step = dir == Direction.RIGHT ? -1 : 1;

            for (int i = targetIndex; i >= 0 && i < BOARD_SIZE; i += step) {
                if (row[i] == 0) {
                    continue;
                }
                for (int j = targetIndex; j != i; j += step) {
                    if (row[j] == 0 || row[j] == row[i]) {
                        if (row[j] == 0) {
                            row[j] = row[i];
                            row[i] = 0;
                        } else {
                            row[j] += row[i];
                            row[i] = 0;
                            score += row[j];
                        }
                        break;
                    }
                }
            }
        }

        private void moveRows(Direction dir) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] row = board[dir == Direction.DOWN || dir == Direction.UP ? i : 0];
                for (int j = 0; j < BOARD_SIZE; j++) {
                    row[j] = board[dir == Direction.DOWN || dir == Direction.UP ? i : j][dir == Direction.DOWN || dir == Direction.RIGHT ? BOARD_SIZE - 1 - j : j];
                }
                moveRow(row, dir == Direction.DOWN || dir == Direction.RIGHT ? Direction.RIGHT : Direction.LEFT);
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[dir == Direction.DOWN || dir == Direction.UP ? i : j][dir == Direction.DOWN || dir == Direction.RIGHT ? BOARD_SIZE - 1 - j : j] = row[j];
                }
            }
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = deepCopy(board);
            moveRows(dir);
            if (!isSameBoard(board, originalBoard)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }

        private boolean isSameBoard(int[][] a, int[][] b) {
            for (int i = 0; i < a.length; i++) {
                for (int j = 0; j < a[i].length; j++) {
                    if (a[i][j] != b[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public void reset() {
            board.length;
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    this.board[i][j] = board[i][j];
                }
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}