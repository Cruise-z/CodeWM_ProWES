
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

            for (int i = dir == Direction.RIGHT ? row.length - 1 : 0;
                 dir == Direction.RIGHT ? i >= 0 : i < BOARD_SIZE;
                 i += dir == Direction.RIGHT ? -1 : 1) {
                int value = row[i];
                if (value == 0) continue;

                int targetValue = row[targetIndex];
                if (targetValue == 0 || targetValue == value) {
                    row[i] = 0;
                    row[targetIndex] += value;
                    score += row[targetIndex];
                    if (targetValue != 0) targetIndex += dir == Direction.RIGHT ? -1 : 1;
                } else {
                    targetIndex += dir == Direction.RIGHT ? -1 : 1;
                    row[targetIndex] = value;
                }
            }
        }

        private void moveRows(Direction dir) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] row = board[dir == Direction.DOWN ? i : board.length - i - 1];
                int[] copy = row.clone();

                moveRow(row, dir);

                if (!Arrays.equals(row, copy)) {
                    spawnTile();
                }
            }
        }

        private void moveColumns(Direction dir) {
            int[][] transposedBoard = new int[BOARD_SIZE][BOARD_SIZE];

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    transposedBoard[i][j] = board[j][dir == Direction.RIGHT ? board.length - i - 1 : i];
                }
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] column = transposedBoard[i];
                int[] copy = column.clone();

                moveRow(column, Direction.RIGHT); // Always use right as the internal direction for simplicity

                if (!Arrays.equals(column, copy)) {
                    spawnTile();
                }
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[j][dir == Direction.RIGHT ? board.length - i - 1 : i] = transposedBoard[i][j];
                }
            }
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = getBoard();
            int originalScore = score;

            if (dir == Direction.UP || dir == Direction.DOWN) {
                moveRows(dir);
            } else if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                moveColumns(dir);
            }

            int[][] afterMoveBoard = getBoard();
            int afterMoveScore = score;

            if (!equalsBoards(originalBoard, afterMoveBoard)) {
                return true;
            }
            if (originalScore != afterMoveScore) {
                return true;
            }
            return false;
        }

        private static boolean equalsBoards(int[][] b1, int[][] b2) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (b1[i][j] != b2[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public void reset() {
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
            spawnEnabled = enablePostMoveSpawn;
            score = 0;
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}