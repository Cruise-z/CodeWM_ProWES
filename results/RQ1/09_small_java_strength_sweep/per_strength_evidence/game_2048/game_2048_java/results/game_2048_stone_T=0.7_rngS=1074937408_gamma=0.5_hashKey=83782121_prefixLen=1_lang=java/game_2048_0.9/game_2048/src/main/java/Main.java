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
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                board[emptyCells[index] / 4][emptyCells[index] % 4] = value;
            }
        }

        private int[] getEmptyCells() {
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

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressed = compress(column);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != compressed[row]) {
                        changed = true;
                    }
                    board[row][col] = compressed[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] compressed = compress(column);
                for (int row = 0; row < 4; row++) {
                    if (board[3 - row][col] != compressed[row]) {
                        changed = true;
                    }
                    board[3 - row][col] = compressed[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressed = compress(board[row]);
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != compressed[col]) {
                        changed = true;
                    }
                    board[row][col] = compressed[col];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] reversed = new int[4];
                for (int col = 0; col < 4; col++) {
                    reversed[col] = board[row][3 - col];
                }
                int[] compressed = compress(reversed);
                for (int col = 0; col < 4; col++) {
                    if (board[row][3 - col] != compressed[col]) {
                        changed = true;
                    }
                    board[row][3 - col] = compressed[col];
                }
            }
            return changed;
        }

        private int[] compress(int[] tiles) {
            int[] compressed = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (tiles[i] != 0) {
                    if (index > 0 && compressed[index - 1] == tiles[i]) {
                        compressed[index - 1] *= 2;
                        score += compressed[index - 1];
                    } else {
                        compressed[index++] = tiles[i];
                    }
                }
            }
            return compressed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}