
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                    if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean changed = false;
            int[][] originalBoard = deepCopy(board);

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

            return !Arrays.deepEquals(originalBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm.
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int currentEmpty = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                int pos = 0;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        column[pos++] = board[row][col];
                    }
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = 0;
                }
                for (int row = 0; row < pos; row++) {
                    board[row][col] = column[row];
                }
                for (int row = 0; row < pos - 1; row++) {
                    if (board[row][col] == board[row + 1][col]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row + 1][col] = 0;
                        changed = true;
                        row++; // Skip the next cell as it's already merged
                    }
                }
                for (int row = 0, pos2 = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (row != pos2) {
                            changed = true;
                        }
                        board[pos2++][col] = board[row][col];
                        if (row != pos2 - 1) {
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                int pos = 0;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        column[pos++] = board[row][col];
                    }
                }
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = 0;
                }
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    board[row][col] = column[--pos];
                }
                for (int row = BOARD_SIZE - 1; row > 0; row--) {
                    if (board[row][col] == board[row - 1][col]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row - 1][col] = 0;
                        changed = true;
                        row--; // Skip the next cell as it's already merged
                    }
                }
                for (int row = BOARD_SIZE - 1, pos2 = BOARD_SIZE; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (row != --pos2) {
                            changed = true;
                        }
                        board[pos2][col] = board[row][col];
                        if (row != pos2) {
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] currentRow = new int[BOARD_SIZE];
                int pos = 0;
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        currentRow[pos++] = board[row][col];
                    }
                }
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][col] = 0;
                }
                for (int col = 0; col < pos; col++) {
                    board[row][col] = currentRow[col];
                }
                for (int col = 0; col < pos - 1; col++) {
                    if (board[row][col] == board[row][col + 1]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row][col + 1] = 0;
                        changed = true;
                        col++; // Skip the next cell as it's already merged
                    }
                }
                for (int col = 0, pos2 = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (col != pos2) {
                            changed = true;
                        }
                        board[row][pos2++] = board[row][col];
                        if (col != pos2 - 1) {
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] currentRow = new int[BOARD_SIZE];
                int pos = 0;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        currentRow[pos++] = board[row][col];
                    }
                }
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[row][col] = 0;
                }
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    board[row][col] = currentRow[--pos];
                }
                for (int col = BOARD_SIZE - 1; col > 0; col--) {
                    if (board[row][col] == board[row][col - 1]) {
                        board[row][col] *= 2;
                        score += board[row][col];
                        board[row][col - 1] = 0;
                        changed = true;
                        col--; // Skip the next cell as it's already merged
                    }
                }
                for (int col = BOARD_SIZE - 1, pos2 = BOARD_SIZE; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (col != --pos2) {
                            changed = true;
                        }
                        board[row][pos2] = board[row][col];
                        if (col != pos2) {
                            board[row][col] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}