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
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMerge(r, c)) {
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[3][c], board[2][c], board[1][c], board[0][c]};
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                if (!Arrays.equals(column, merged)) {
                    changed = true;
                }
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = board[r];
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[r] = merged;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[]{board[r][3], board[r][2], board[r][1], board[r][0]};
                int[] compressed = compress(row);
                int[] merged = merge(compressed);
                if (!Arrays.equals(row, merged)) {
                    changed = true;
                }
                board[r][3] = merged[0];
                board[r][2] = merged[1];
                board[r][1] = merged[2];
                board[r][0] = merged[3];
            }
            return changed;
        }

        private int[] compress(int[] tiles) {
            int[] result = new int[4];
            int index = 0;
            for (int tile : tiles) {
                if (tile != 0) {
                    result[index++] = tile;
                }
            }
            return result;
        }

        private int[] merge(int[] tiles) {
            int[] result = new int[4];
            for (int i = 0; i < 4; i++) {
                result[i] = tiles[i];
            }
            for (int i = 0; i < 3; i++) {
                if (result[i] == result[i + 1]) {
                    result[i] += result[i + 1];
                    score += result[i];
                    result[i + 1] = 0;
                }
            }
            return compress(result);
        }

        private void spawn() {
            int[][] emptyPositions = new int[16][2];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions[emptyCount++] = new int[]{r, c};
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int[] position = emptyPositions[spawnIndex];
            board[position[0]][position[1]] = spawnValue;
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            int currentTile = board[r][c];
            if (currentTile == 0) {
                return false;
            }
            if (r > 0 && board[r - 1][c] == currentTile) {
                return true;
            }
            if (r < 3 && board[r + 1][c] == currentTile) {
                return true;
            }
            if (c > 0 && board[r][c - 1] == currentTile) {
                return true;
            }
            if (c < 3 && board[r][c + 1] == currentTile) {
                return true;
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}