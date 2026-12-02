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
                    if (canMerge(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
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
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting.
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm.
            int[] emptyCells = new int[16];
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[emptyCount++] = i * 4 + j;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int spawnPosition = emptyCells[spawnIndex];
            board[spawnPosition / 4][spawnPosition % 4] = spawnValue;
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

        private boolean canMerge(int i, int j) {
            if (i > 0 && board[i][j] == board[i - 1][j]) {
                return true;
            }
            if (i < 3 && board[i][j] == board[i + 1][j]) {
                return true;
            }
            if (j > 0 && board[i][j] == board[i][j - 1]) {
                return true;
            }
            if (j < 3 && board[i][j] == board[i][j + 1]) {
                return true;
            }
            return false;
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int pos = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        column[pos++] = board[row][col];
                    }
                }
                for (int i = 0; i < pos - 1; i++) {
                    if (column[i] == column[i + 1]) {
                        column[i] *= 2;
                        score += column[i];
                        column[i + 1] = 0;
                        pos--;
                        i++;
                    }
                }
                for (int row = 0; row < 4; row++) {
                    board[row][col] = (row < pos) ? column[row] : 0;
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int pos = 0;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        column[pos++] = board[row][col];
                    }
                }
                for (int i = 0; i < pos - 1; i++) {
                    if (column[i] == column[i + 1]) {
                        column[i] *= 2;
                        score += column[i];
                        column[i + 1] = 0;
                        pos--;
                        i++;
                    }
                }
                for (int row = 3; row >= 0; row--) {
                    board[row][col] = (3 - row < pos) ? column[3 - row] : 0;
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                int[] currentRow = board[row];
                int pos = 0;
                for (int col = 0; col < 4; col++) {
                    if (currentRow[col] != 0) {
                        currentRow[pos++] = currentRow[col];
                    }
                }
                for (int i = 0; i < pos - 1; i++) {
                    if (currentRow[i] == currentRow[i + 1]) {
                        currentRow[i] *= 2;
                        score += currentRow[i];
                        currentRow[i + 1] = 0;
                        pos--;
                        i++;
                    }
                }
                for (int col = pos; col < 4; col++) {
                    currentRow[col] = 0;
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                int[] currentRow = board[row];
                int pos = 0;
                for (int col = 3; col >= 0; col--) {
                    if (currentRow[col] != 0) {
                        currentRow[pos++] = currentRow[col];
                    }
                }
                for (int i = 0; i < pos - 1; i++) {
                    if (currentRow[i] == currentRow[i + 1]) {
                        currentRow[i] *= 2;
                        score += currentRow[i];
                        currentRow[i + 1] = 0;
                        pos--;
                        i++;
                    }
                }
                for (int col = 0; col < 4 - pos; col++) {
                    currentRow[col] = 0;
                }
                for (int col = 4 - pos; col < 4; col++) {
                    currentRow[col] = currentRow[col - (4 - pos)];
                }
            }
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}