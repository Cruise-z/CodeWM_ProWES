import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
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
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean changed = false;
            int[][] originalBoard = getBoard();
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
            return !areBoardsEqual(originalBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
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
            // Determines the position and value of the next tile to spawn.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                board[emptyCells[index] / 4][emptyCells[index] % 4] = value;
            }
        }

        private int[] getEmptyCells() {
            // Collects empty cells in row-major order.
            int[] cells = new int[16];
            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        cells[count++] = r * 4 + c;
                    }
                }
            }
            return java.util.Arrays.copyOf(cells, count);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] compressed = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != compressed[r]) {
                        changed = true;
                    }
                    board[r][c] = compressed[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[3 - r][c];
                }
                int[] compressed = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[3 - r][c] != compressed[r]) {
                        changed = true;
                    }
                    board[3 - r][c] = compressed[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = board[r].clone();
                int[] compressed = compressAndMerge(row);
                if (!areArraysEqual(row, compressed)) {
                    changed = true;
                }
                board[r] = compressed;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                for (int c = 0; c < 4; c++) {
                    row[c] = board[r][3 - c];
                }
                int[] compressed = compressAndMerge(row);
                if (!areArraysEqual(row, compressed)) {
                    changed = true;
                }
                for (int c = 0; c < 4; c++) {
                    board[r][3 - c] = compressed[c];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] result = new int[4];
            int pos = 0;
            for (int i = 0; i < 4; i++) {
                if (arr[i] != 0) {
                    if (pos > 0 && result[pos - 1] == arr[i]) {
                        result[pos - 1] *= 2;
                        score += result[pos - 1];
                    } else {
                        result[pos++] = arr[i];
                    }
                }
            }
            return result;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible.
            switch (dir) {
                case UP:
                    return canMoveUpOrDown(true);
                case DOWN:
                    return canMoveUpOrDown(false);
                case LEFT:
                    return canMoveLeftOrRight(true);
                case RIGHT:
                    return canMoveLeftOrRight(false);
            }
            return false;
        }

        private boolean canMoveUpOrDown(boolean isUp) {
            for (int c = 0; c < 4; c++) {
                for (int r = isUp ? 0 : 3; isUp ? r < 3 : r > 0; r += isUp ? 1 : -1) {
                    if (board[r][c] == 0 && board[r + (isUp ? 1 : -1)][c] != 0) {
                        return true;
                    }
                    if (board[r][c] == board[r + (isUp ? 1 : -1)][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeftOrRight(boolean isLeft) {
            for (int r = 0; r < 4; r++) {
                for (int c = isLeft ? 0 : 3; isLeft ? c < 3 : c > 0; c += isLeft ? 1 : -1) {
                    if (board[r][c] == 0 && board[r][c + (isLeft ? 1 : -1)] != 0) {
                        return true;
                    }
                    if (board[r][c] == board[r][c + (isLeft ? 1 : -1)]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean areArraysEqual(int[] arr1, int[] arr2) {
            // Helper method to check if two arrays are equal.
            if (arr1.length != arr2.length) {
                return false;
            }
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    return false;
                }
            }
            return true;
        }

        private boolean areBoardsEqual(int[][] board1, int[][] board2) {
            // Helper method to check if two boards are equal.
            for (int i = 0; i < 4; i++) {
                if (!areArraysEqual(board1[i], board2[i])) {
                    return false;
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}