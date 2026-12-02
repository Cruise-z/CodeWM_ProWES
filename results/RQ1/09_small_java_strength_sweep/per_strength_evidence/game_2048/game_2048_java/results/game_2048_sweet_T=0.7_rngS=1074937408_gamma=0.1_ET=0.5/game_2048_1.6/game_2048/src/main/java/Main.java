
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
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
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
            // Spawns a new tile in a random empty cell.
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compress(column);
                int[] mergedColumn = merge(compressedColumn);
                if (!Arrays.equals(column, mergedColumn)) {
                    changed = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = mergedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                reverseArray(column);
                int[] compressedColumn = compress(column);
                int[] mergedColumn = merge(compressedColumn);
                reverseArray(mergedColumn);
                if (!Arrays.equals(column, mergedColumn)) {
                    changed = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = mergedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressedRow = compress(board[row]);
                int[] mergedRow = merge(compressedRow);
                if (!Arrays.equals(board[row], mergedRow)) {
                    changed = true;
                }
                System.arraycopy(mergedRow, 0, board[row], 0, 4);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                reverseArray(board[row]);
                int[] compressedRow = compress(board[row]);
                int[] mergedRow = merge(compressedRow);
                reverseArray(mergedRow);
                if (!Arrays.equals(board[row], mergedRow)) {
                    changed = true;
                }
                System.arraycopy(mergedRow, 0, board[row], 0, 4);
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] compressed = new int[4];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }
            return compressed;
        }

        private int[] merge(int[] arr) {
            int[] merged = new int[4];
            for (int i = 0; i < 4; i++) {
                merged[i] = arr[i];
            }
            for (int i = 0; i < 3; i++) {
                if (merged[i] == merged[i + 1]) {
                    merged[i] += merged[i + 1];
                    score += merged[i];
                    merged[i + 1] = 0;
                }
            }
            return compress(merged);
        }

        private void reverseArray(int[] arr) {
            int left = 0;
            int right = arr.length - 1;
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        private boolean canMove(Direction dir) {
            int[][] originalBoard = getBoard();
            boolean canMove = move(dir);
            setBoardFixture(originalBoard, spawnEnabled);
            return canMove;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}