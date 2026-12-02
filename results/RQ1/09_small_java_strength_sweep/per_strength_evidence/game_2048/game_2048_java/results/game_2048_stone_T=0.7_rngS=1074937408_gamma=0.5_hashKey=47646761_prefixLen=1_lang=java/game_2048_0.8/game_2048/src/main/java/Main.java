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
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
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
            if (!isFull()) {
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

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                compress(col);
                merge(col);
                compress(col);
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                reverse(col);
                compress(col);
                merge(col);
                compress(col);
                reverse(col);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                compressRow(row);
                mergeRow(row);
                compressRow(row);
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                reverseRow(row);
                compressRow(row);
                mergeRow(row);
                compressRow(row);
                reverseRow(row);
            }
        }

        private void compress(int col) {
            int[] column = new int[4];
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (board[i][col] != 0) {
                    column[idx++] = board[i][col];
                }
            }
            for (int i = 0; i < 4; i++) {
                board[i][col] = column[i];
            }
        }

        private void merge(int col) {
            for (int i = 0; i < 3; i++) {
                if (board[i][col] == board[i + 1][col]) {
                    board[i][col] *= 2;
                    score += board[i][col];
                    board[i + 1][col] = 0;
                }
            }
        }

        private void reverse(int col) {
            for (int i = 0; i < 2; i++) {
                int temp = board[i][col];
                board[i][col] = board[3 - i][col];
                board[3 - i][col] = temp;
            }
        }

        private void compressRow(int row) {
            int[] rowArray = new int[4];
            int idx = 0;
            for (int i = 0; i < 4; i++) {
                if (board[row][i] != 0) {
                    rowArray[idx++] = board[row][i];
                }
            }
            for (int i = 0; i < 4; i++) {
                board[row][i] = rowArray[i];
            }
        }

        private void mergeRow(int row) {
            for (int i = 0; i < 3; i++) {
                if (board[row][i] == board[row][i + 1]) {
                    board[row][i] *= 2;
                    score += board[row][i];
                    board[row][i + 1] = 0;
                }
            }
        }

        private void reverseRow(int row) {
            for (int i = 0; i < 2; i++) {
                int temp = board[row][i];
                board[row][i] = board[row][3 - i];
                board[row][3 - i] = temp;
            }
        }

        private void spawnTile() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int target = rng.nextInt(emptyCells);
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == target) {
                            board[i][j] = value;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}