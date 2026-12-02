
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
            // Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically.
            boolean boardChanged = false;
            int[][] oldBoard = getBoard();
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return !Arrays.deepEquals(oldBoard, getBoard());
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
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
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm.
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == targetIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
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

        private boolean canMerge(int x, int y) {
            if (x > 0 && board[x][y] == board[x - 1][y]) {
                return true;
            }
            if (x < 3 && board[x][y] == board[x + 1][y]) {
                return true;
            }
            if (y > 0 && board[x][y] == board[x][y - 1]) {
                return true;
            }
            if (y < 3 && board[x][y] == board[x][y + 1]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastRow == -1 || board[lastRow][col] != board[row][col]) {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 4;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRow == 4 || board[lastRow][col] != board[row][col]) {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            changed = true;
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
                        if (lastCol == -1 || board[row][lastCol] != board[row][col]) {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 4;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastCol == 4 || board[row][lastCol] != board[row][col]) {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}