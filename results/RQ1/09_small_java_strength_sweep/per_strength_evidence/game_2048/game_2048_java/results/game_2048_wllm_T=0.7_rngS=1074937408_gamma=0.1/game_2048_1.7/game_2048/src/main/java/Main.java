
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
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int index = 0;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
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

                for (int i = 0; i < index - 1; i++) {
                    if (column[i] == column[i + 1]) {
                        column[i] += column[i + 1];
                        column[i + 1] = 0;
                        score += column[i];
                        i++; // Skip the next cell since it has been merged
                        changed = true;
                    }
                }

                for (int row = 0; row < 4; row++) {
                    board[row][col] = column[row];
                    if (board[row][col] != 0 && board[row][col] != column[row]) {
                        changed = true;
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
                    if (column[i] == column[i - 1]) {
                        column[i] += column[i - 1];
                        column[i - 1] = 0;
                        score += column[i];
                        i--; // Skip the next cell since it has been merged
                        changed = true;
                    }
                }

                for (int row = 3; row >= 0; row--) {
                    board[row][col] = column[row];
                    if (board[row][col] != 0 && board[row][col] != column[row]) {
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] currentRow = new int[4];
                int index = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        currentRow[index++] = board[row][col];
                    }
                }

                for (int i = 0; i < index - 1; i++) {
                    if (currentRow[i] == currentRow[i + 1]) {
                        currentRow[i] += currentRow[i + 1];
                        currentRow[i + 1] = 0;
                        score += currentRow[i];
                        i++; // Skip the next cell since it has been merged
                        changed = true;
                    }
                }

                for (int col = 0; col < 4; col++) {
                    board[row][col] = currentRow[col];
                    if (board[row][col] != 0 && board[row][col] != currentRow[col]) {
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] currentRow = new int[4];
                int index = 3;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        currentRow[index--] = board[row][col];
                    }
                }

                for (int i = 3; i > 0; i--) {
                    if (currentRow[i] == currentRow[i - 1]) {
                        currentRow[i] += currentRow[i - 1];
                        currentRow[i - 1] = 0;
                        score += currentRow[i];
                        i--; // Skip the next cell since it has been merged
                        changed = true;
                    }
                }

                for (int col = 3; col >= 0; col--) {
                    board[row][col] = currentRow[col];
                    if (board[row][col] != 0 && board[row][col] != currentRow[col]) {
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] tempBoard = cloneBoard(board);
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

            board = tempBoard;
            return canMove;
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] clone = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, clone[i], 0, 4);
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