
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
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMerge(r, c)) {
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
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Determines the position and value of the next spawned tile.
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
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int value = board[r][c];
                        board[r][c] = 0;
                        int newRow = findTargetRowUp(c, r, lastMergedRow);
                        if (newRow != r) {
                            board[newRow][c] = value;
                            changed = true;
                        }
                        if (newRow > 0 && board[newRow - 1][c] == value) {
                            board[newRow - 1][c] += value;
                            score += value;
                            board[newRow][c] = 0;
                            lastMergedRow = newRow - 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int value = board[r][c];
                        board[r][c] = 0;
                        int newRow = findTargetRowDown(c, r, lastMergedRow);
                        if (newRow != r) {
                            board[newRow][c] = value;
                            changed = true;
                        }
                        if (newRow < 3 && board[newRow + 1][c] == value) {
                            board[newRow + 1][c] += value;
                            score += value;
                            board[newRow][c] = 0;
                            lastMergedRow = newRow + 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int value = board[r][c];
                        board[r][c] = 0;
                        int newCol = findTargetColLeft(r, c, lastMergedCol);
                        if (newCol != c) {
                            board[r][newCol] = value;
                            changed = true;
                        }
                        if (newCol > 0 && board[r][newCol - 1] == value) {
                            board[r][newCol - 1] += value;
                            score += value;
                            board[r][newCol] = 0;
                            lastMergedCol = newCol - 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int value = board[r][c];
                        board[r][c] = 0;
                        int newCol = findTargetColRight(r, c, lastMergedCol);
                        if (newCol != c) {
                            board[r][newCol] = value;
                            changed = true;
                        }
                        if (newCol < 3 && board[r][newCol + 1] == value) {
                            board[r][newCol + 1] += value;
                            score += value;
                            board[r][newCol] = 0;
                            lastMergedCol = newCol + 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int col, int startRow, int lastMergedRow) {
            for (int r = 0; r < startRow; r++) {
                if (board[r][col] == 0) {
                    return r;
                }
                if (r == lastMergedRow) {
                    return r + 1;
                }
            }
            return startRow;
        }

        private int findTargetRowDown(int col, int startRow, int lastMergedRow) {
            for (int r = 3; r > startRow; r--) {
                if (board[r][col] == 0) {
                    return r;
                }
                if (r == lastMergedRow) {
                    return r - 1;
                }
            }
            return startRow;
        }

        private int findTargetColLeft(int row, int startCol, int lastMergedCol) {
            for (int c = 0; c < startCol; c++) {
                if (board[row][c] == 0) {
                    return c;
                }
                if (c == lastMergedCol) {
                    return c + 1;
                }
            }
            return startCol;
        }

        private int findTargetColRight(int row, int startCol, int lastMergedCol) {
            for (int c = 3; c > startCol; c--) {
                if (board[row][c] == 0) {
                    return c;
                }
                if (c == lastMergedCol) {
                    return c - 1;
                }
            }
            return startCol;
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int row, int col) {
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}