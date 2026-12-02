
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            int[][] originalBoard = getBoard();
            boolean moved = false;

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(originalBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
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
            // Spawns a tile at a random empty position
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int index = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == 0) {
                            board[r][c] = value;
                            return;
                        }
                        index--;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressed = compress(column);
                if (!Arrays.equals(column, compressed)) {
                    moved = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = compressed[row];
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] reversed = reverseArray(column);
                int[] compressed = compress(reversed);
                if (!Arrays.equals(column, reverseArray(compressed))) {
                    moved = true;
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = reverseArray(compressed)[row];
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int[] compressed = compress(board[row]);
                if (!Arrays.equals(board[row], compressed)) {
                    moved = true;
                }
                board[row] = compressed;
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int[] reversed = reverseArray(board[row]);
                int[] compressed = compress(reversed);
                if (!Arrays.equals(board[row], reverseArray(compressed))) {
                    moved = true;
                }
                board[row] = reverseArray(compressed);
            }
            return moved;
        }

        private int[] compress(int[] line) {
            int[] result = new int[4];
            int pos = 0;

            for (int i = 0; i < 4; i++) {
                if (line[i] != 0) {
                    if (pos > 0 && result[pos - 1] == line[i]) {
                        result[pos - 1] *= 2;
                        score += result[pos - 1];
                    } else {
                        result[pos++] = line[i];
                    }
                }
            }
            return result;
        }

        private int[] reverseArray(int[] array) {
            int[] result = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                result[i] = array[array.length - 1 - i];
            }
            return result;
        }

        private boolean canMove(Direction dir) {
            int[][] originalBoard = getBoard();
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

            setBoardFixture(originalBoard, spawnEnabled);
            return canMove;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}