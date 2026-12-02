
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
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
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
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean boardChanged = !Arrays.deepEquals(originalBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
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
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int emptyIndex = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (emptyIndex == index) {
                                board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                                return;
                            }
                            emptyIndex++;
                        }
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            // Checks if there is a possible move in the given direction
            int[][] boardCopy = getBoard();
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean canMove = !Arrays.deepEquals(boardCopy, board);
            for (int i = 0; i < 4; i++) {
                System.arraycopy(boardCopy[i], 0, board[i], 0, 4);
            }
            return canMove;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] mergedColumn = mergeArray(column);
                for (int r = 0; r < 4; r++) {
                    board[r][c] = mergedColumn[r];
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[3 - r][c];
                }
                int[] mergedColumn = mergeArray(column);
                for (int r = 0; r < 4; r++) {
                    board[3 - r][c] = mergedColumn[r];
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                int[] row = board[r];
                int[] mergedRow = mergeArray(row);
                board[r] = mergedRow;
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                for (int c = 0; c < 4; c++) {
                    row[c] = board[r][3 - c];
                }
                int[] mergedRow = mergeArray(row);
                for (int c = 0; c < 4; c++) {
                    board[r][3 - c] = mergedRow[c];
                }
            }
        }

        private int[] mergeArray(int[] arr) {
            // Compresses and merges the array according to 2048 rules
            int[] compressed = new int[4];
            int index = 0;
            for (int value : arr) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (int i = 0; i < 3; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    compressed[i] += compressed[i + 1];
                    score += compressed[i];
                    compressed[i + 1] = 0;
                }
            }
            index = 0;
            for (int i = 0; i < 4; i++) {
                if (compressed[i] != 0) {
                    compressed[index++] = compressed[i];
                }
            }
            return compressed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}