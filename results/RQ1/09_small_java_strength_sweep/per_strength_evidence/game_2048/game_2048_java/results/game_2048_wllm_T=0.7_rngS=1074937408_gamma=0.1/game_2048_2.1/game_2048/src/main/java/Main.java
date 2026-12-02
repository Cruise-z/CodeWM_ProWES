
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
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
            // Returns true when no moves are possible
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean changed = false;
            int[][] originalBoard = cloneBoard(board);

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
            // Resets to initial deterministic state
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically
            int emptyCellsCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return; // No empty cells to spawn
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;

            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (count == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] compressed = compress(column);
                int[] merged = merge(compressed);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != merged[r]) {
                        changed = true;
                    }
                    board[r][c] = merged[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] reversedColumn = reverseArray(column);
                int[] compressed = compress(reversedColumn);
                int[] merged = merge(compressed);
                int[] finalColumn = reverseArray(merged);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != finalColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = finalColumn[r];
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
                int[] row = board[r];
                int[] reversedRow = reverseArray(row);
                int[] compressed = compress(reversedRow);
                int[] merged = merge(compressed);
                int[] finalRow = reverseArray(merged);
                if (!Arrays.equals(row, finalRow)) {
                    changed = true;
                }
                board[r] = finalRow;
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    result[index++] = num;
                }
            }
            return result;
        }

        private int[] merge(int[] arr) {
            int[] result = new int[4];
            for (int i = 0; i < 4; i++) {
                result[i] = arr[i];
            }
            for (int i = 0; i < 3; i++) {
                if (result[i] == result[i + 1]) {
                    result[i] += result[i + 1];
                    score += result[i];
                    result[i + 1] = 0;
                    i++; // Skip the next cell as it has been merged
                }
            }
            return result;
        }

        private int[] reverseArray(int[] arr) {
            int[] result = new int[4];
            for (int i = 0; i < 4; i++) {
                result[i] = arr[3 - i];
            }
            return result;
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] clone = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, clone[i], 0, 4);
            }
            return clone;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] originalBoard = cloneBoard(board);
            boolean canMove = false;
            switch (dir) {
                case UP:
                    canMove = moveUp();
                    break;
                case DOWN:
                    canMove = moveDown();
                    break;
                case LEFT:
                    canMove = moveLeft();
                    break;
                case RIGHT:
                    canMove = moveRight();
                    break;
            }
            board = originalBoard; // Restore the original board state
            return canMove;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}