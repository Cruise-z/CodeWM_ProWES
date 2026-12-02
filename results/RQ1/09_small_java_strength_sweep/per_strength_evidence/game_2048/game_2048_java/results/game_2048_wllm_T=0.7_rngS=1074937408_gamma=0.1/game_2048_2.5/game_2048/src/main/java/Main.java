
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] result = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != result[row]) {
                        changed = true;
                    }
                    board[row][col] = result[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[3 - row] = board[row][col];
                }
                int[] result = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[3 - row][col] != result[row]) {
                        changed = true;
                    }
                    board[3 - row][col] = result[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] result = compressAndMerge(board[row]);
                if (!Arrays.equals(board[row], result)) {
                    changed = true;
                }
                board[row] = result;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] reversedRow = new int[4];
                for (int col = 0; col < 4; col++) {
                    reversedRow[3 - col] = board[row][col];
                }
                int[] result = compressAndMerge(reversedRow);
                for (int col = 0; col < 4; col++) {
                    if (board[row][3 - col] != result[col]) {
                        changed = true;
                    }
                    board[row][3 - col] = result[col];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[4];
            int index = 0;

            for (int num : arr) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }

            for (index = 0; index < 3; index++) {
                if (compressed[index] == compressed[index + 1]) {
                    compressed[index] += compressed[index + 1];
                    score += compressed[index];
                    compressed[index + 1] = 0;
                    index++;
                }
            }

            int[] result = new int[4];
            index = 0;
            for (int num : compressed) {
                if (num != 0) {
                    result[index++] = num;
                }
            }

            return result;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }

            if (emptyCells > 0) {
                int targetCell = rng.nextInt(emptyCells);
                int count = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (count == targetCell) {
                                board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] tempBoard = cloneBoard(board);
            boolean moved = move(dir);
            board = tempBoard;
            return moved;
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] clone = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(original[r], 0, clone[r], 0, 4);
            }
            return clone;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}