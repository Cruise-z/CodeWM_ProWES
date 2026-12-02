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
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveLeftOrRight() && !canMoveUpOrDown();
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
                spawnOneTile();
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
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int[] pos = emptyCells[rng.nextInt(emptyCells.length)];
                board[pos[0]][pos[1]] = value;
            }
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[16][2];
            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells[count++] = new int[]{r, c};
                    }
                }
            }
            return Arrays.copyOf(emptyCells, count);
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeftOrRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c] == board[r][c - 1] || board[r][c - 1] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUpOrDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r][c] == board[r - 1][c] || board[r - 1][c] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                if (compressAndMerge(column)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[r][c] = column[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[3][c], board[2][c], board[1][c], board[0][c]};
                if (compressAndMerge(column)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = column[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                if (compressAndMerge(board[r])) {
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] reversedRow = new int[]{board[r][3], board[r][2], board[r][1], board[r][0]};
                if (compressAndMerge(reversedRow)) {
                    changed = true;
                }
                for (int c = 0; c < 4; c++) {
                    board[r][3 - c] = reversedRow[c];
                }
            }
            return changed;
        }

        private boolean compressAndMerge(int[] line) {
            boolean changed = false;
            int[] compressed = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (int i = 0; i < 3; i++) {
                if (compressed[i] == compressed[i + 1] && compressed[i] != 0) {
                    compressed[i] *= 2;
                    score += compressed[i];
                    compressed[i + 1] = 0;
                    changed = true;
                }
            }
            index = 0;
            for (int value : compressed) {
                if (value != 0) {
                    line[index++] = value;
                }
            }
            if (!Arrays.equals(line, compressed)) {
                changed = true;
            }
            return changed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}