import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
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
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                board[emptyCells[index] / 4][emptyCells[index] % 4] = value;
            }
        }

        private int[] getEmptyCells() {
            // Collects empty cells in row-major order.
            int[] emptyCells = new int[16];
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[count++] = i * 4 + j;
                    }
                }
            }
            return Arrays.copyOf(emptyCells, count);
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < 4; i++) {
                for (int j = 1; j < 4; j++) {
                    if (board[i][j] != 0 && (board[i][j - 1] == 0 || board[i][j - 1] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < 4; i++) {
                for (int j = 2; j >= 0; j--) {
                    if (board[i][j] != 0 && (board[i][j + 1] == 0 || board[i][j + 1] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int i = 1; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] != 0 && (board[i - 1][j] == 0 || board[i - 1][j] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i = 2; i >= 0; i--) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] != 0 && (board[i + 1][j] == 0 || board[i + 1][j] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] newRow = new int[4];
                int pos = 0;
                for (int j = 0; j < 4; j++) {
                    if (row[j] != 0) {
                        if (pos > 0 && newRow[pos - 1] == row[j]) {
                            newRow[pos - 1] *= 2;
                            score += newRow[pos - 1];
                        } else {
                            newRow[pos++] = row[j];
                        }
                        changed |= (newRow[pos - 1] != row[j]);
                    }
                }
                board[i] = newRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] newRow = new int[4];
                int pos = 3;
                for (int j = 3; j >= 0; j--) {
                    if (row[j] != 0) {
                        if (pos < 3 && newRow[pos + 1] == row[j]) {
                            newRow[pos + 1] *= 2;
                            score += newRow[pos + 1];
                        } else {
                            newRow[pos--] = row[j];
                        }
                        changed |= (newRow[pos + 1] != row[j]);
                    }
                }
                board[i] = newRow;
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] col = new int[4];
                for (int i = 0; i < 4; i++) {
                    col[i] = board[i][j];
                }
                int[] newCol = new int[4];
                int pos = 0;
                for (int i = 0; i < 4; i++) {
                    if (col[i] != 0) {
                        if (pos > 0 && newCol[pos - 1] == col[i]) {
                            newCol[pos - 1] *= 2;
                            score += newCol[pos - 1];
                        } else {
                            newCol[pos++] = col[i];
                        }
                        changed |= (newCol[pos - 1] != col[i]);
                    }
                }
                for (int i = 0; i < 4; i++) {
                    board[i][j] = newCol[i];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] col = new int[4];
                for (int i = 0; i < 4; i++) {
                    col[i] = board[i][j];
                }
                int[] newCol = new int[4];
                int pos = 3;
                for (int i = 3; i >= 0; i--) {
                    if (col[i] != 0) {
                        if (pos < 3 && newCol[pos + 1] == col[i]) {
                            newCol[pos + 1] *= 2;
                            score += newCol[pos + 1];
                        } else {
                            newCol[pos--] = col[i];
                        }
                        changed |= (newCol[pos + 1] != col[i]);
                    }
                }
                for (int i = 0; i < 4; i++) {
                    board[i][j] = newCol[i];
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