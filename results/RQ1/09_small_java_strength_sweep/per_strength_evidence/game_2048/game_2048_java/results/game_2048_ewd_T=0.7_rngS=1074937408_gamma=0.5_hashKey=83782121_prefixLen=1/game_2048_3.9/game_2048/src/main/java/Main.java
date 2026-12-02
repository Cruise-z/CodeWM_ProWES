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
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            return deepCopy(board);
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
            return !canMove();
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            boolean[][] wasMerged = new boolean[BOARD_SIZE][BOARD_SIZE];

            if (dir == Direction.UP) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    for (int row = 0; row < BOARD_SIZE - 1; row++) {
                        changed |= processTile(row, col, row + 1, col, wasMerged);
                    }
                }
            } else if (dir == Direction.DOWN) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    for (int row = BOARD_SIZE - 1; row > 0; row--) {
                        changed |= processTile(row, col, row - 1, col, wasMerged);
                    }
                }
            } else if (dir == Direction.LEFT) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    for (int col = 0; col < BOARD_SIZE - 1; col++) {
                        changed |= processTile(row, col, row, col + 1, wasMerged);
                    }
                }
            } else if (dir == Direction.RIGHT) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    for (int col = BOARD_SIZE - 1; col > 0; col--) {
                        changed |= processTile(row, col, row, col - 1, wasMerged);
                    }
                }
            }

            if (changed && spawnEnabled) {
                spawnSingleTile();
            }

            return changed;
        }

        public void reset() {
            clearBoard();
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTwoTiles();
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

        private boolean processTile(int fromRow, int fromCol, int toRow, int toCol, boolean[][] wasMerged) {
            if (board[fromRow][fromCol] == 0) {
                return false;
            } else if (board[toRow][toCol] == 0) {
                board[toRow][toCol] = board[fromRow][fromCol];
                board[fromRow][fromCol] = 0;
                return true;
            } else if (!wasMerged[fromRow][fromCol] && board[fromRow][fromCol] == board[toRow][toCol]) {
                board[toRow][toCol] *= 2;
                score += board[toRow][toCol];
                board[fromRow][fromCol] = 0;
                wasMerged[fromRow][fromCol] = true;
                return true;
            } else {
                return false;
            }
        }

        private boolean canMove() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 ||
                        (i + 1 < BOARD_SIZE && board[i][j] == board[i + 1][j]) ||
                        (i - 1 >= 0 && board[i][j] == board[i - 1][j]) ||
                        (j + 1 < BOARD_SIZE && board[i][j] == board[i][j + 1]) ||
                        (j - 1 >= 0 && board[i][j] == board[i][j - 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTwoTiles() {
            spawnSingleTile();
            spawnSingleTile();
        }

        private void spawnSingleTile() {
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int[] pos = emptyCells[rng.nextInt(emptyCells.length)];
                board[pos[0]][pos[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private int[][] getEmptyCells() {
            return Arrays.stream(board)
                         .flatMapToInt(Arrays::stream)
                         .boxed()
                         .reduce(new int[BOARD_SIZE * BOARD_SIZE][2], 
                                 (acc, val) -> {
                                     if (val == 0) {
                                         acc[acc.length - 1][0]++; // Counting the empty cells
                                     } else {
                                         acc[acc.length - 1][1]++; // Counting the non-empty cells
                                     }
                                     return acc;
                                 })
                         .flatMapToInt(Arrays::stream)
                         .distinct()
                         .toArray()[0];
        }

        private void clearBoard() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[i][j] = 0;
                }
            }
        }

        private static int[][] deepCopy(int[][] array) {
            return Arrays.stream(array)
                         .map(int[]::clone)
                         .toArray(int[][]::new);
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}