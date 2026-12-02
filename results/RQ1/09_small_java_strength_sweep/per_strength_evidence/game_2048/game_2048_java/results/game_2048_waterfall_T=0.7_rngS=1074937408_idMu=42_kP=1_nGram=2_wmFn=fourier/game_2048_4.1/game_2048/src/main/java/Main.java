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
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                    if ((i < 3 && board[i][j] == board[i + 1][j]) || (j < 3 && board[i][j] == board[i][j + 1])) {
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
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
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
                int target = rng.nextInt(count);
                count = 0;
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
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastRow != -1 && board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastRow = -1;
                            changed = true;
                        } else {
                            if (lastRow + 1 != row) {
                                board[lastRow + 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastRow++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRow != -1 && board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastRow = -1;
                            changed = true;
                        } else {
                            if (lastRow - 1 != row) {
                                board[lastRow - 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastRow--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = -1;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (lastCol != -1 && board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastCol = -1;
                            changed = true;
                        } else {
                            if (lastCol + 1 != col) {
                                board[row][lastCol + 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastCol++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = -1;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastCol != -1 && board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastCol = -1;
                            changed = true;
                        } else {
                            if (lastCol - 1 != col) {
                                board[row][lastCol - 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastCol--;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}