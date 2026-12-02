import java.util.Arrays;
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
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            if (count > 0) {
                int index = rng.nextInt(count);
                int pos = 0;
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        if (board[i][j] == 0) {
                            if (pos == index) {
                                board[i][j] = value;
                                return;
                            }
                            pos++;
                        }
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int index = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        column[index++] = board[row][col];
                    }
                }
                for (int i = 0; i < 3; i++) {
                    if (column[i] == column[i + 1] && column[i] != 0) {
                        column[i] *= 2;
                        score += column[i];
                        column[i + 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != column[index]) {
                        board[row][col] = column[index];
                        changed = true;
                    }
                    if (column[index] != 0) {
                        index++;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                int index = 3;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        column[index--] = board[row][col];
                    }
                }
                for (int i = 3; i > 0; i--) {
                    if (column[i] == column[i - 1] && column[i] != 0) {
                        column[i] *= 2;
                        score += column[i];
                        column[i - 1] = 0;
                        changed = true;
                    }
                }
                index = 3;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != column[index]) {
                        board[row][col] = column[index];
                        changed = true;
                    }
                    if (column[index] != 0) {
                        index--;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = new int[4];
                int index = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        rowArray[index++] = board[row][col];
                    }
                }
                for (int i = 0; i < 3; i++) {
                    if (rowArray[i] == rowArray[i + 1] && rowArray[i] != 0) {
                        rowArray[i] *= 2;
                        score += rowArray[i];
                        rowArray[i + 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != rowArray[index]) {
                        board[row][col] = rowArray[index];
                        changed = true;
                    }
                    if (rowArray[index] != 0) {
                        index++;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = new int[4];
                int index = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        rowArray[index--] = board[row][col];
                    }
                }
                for (int i = 3; i > 0; i--) {
                    if (rowArray[i] == rowArray[i - 1] && rowArray[i] != 0) {
                        rowArray[i] *= 2;
                        score += rowArray[i];
                        rowArray[i - 1] = 0;
                        changed = true;
                    }
                }
                index = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != rowArray[index]) {
                        board[row][col] = rowArray[index];
                        changed = true;
                    }
                    if (rowArray[index] != 0) {
                        index--;
                    }
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}