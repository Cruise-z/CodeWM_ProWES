
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint: Constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            // Initialize a 4x4 board of zeros
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            // Spawn exactly two tiles via the deterministic spawn algorithm
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            return Arrays.stream(board)
                         .map(int[]::clone)
                         .toArray(int[][]::new);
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
            if (!isFull()) {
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
            // Applies a move in the given direction
            boolean boardChanged = false;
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
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = Arrays.stream(board)
                              .map(int[]::clone)
                              .toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic tile spawning
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int spawnIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[r][c] = value;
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
                        int targetRow = findTargetRowUp(c, r, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            changed = true;
                            if (targetRow == lastMergedRow - 1) {
                                lastMergedRow = targetRow;
                            } else {
                                lastMergedRow = targetRow - 1;
                            }
                        } else if (canMerge(r, c)) {
                            board[r - 1][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[r - 1][c];
                            changed = true;
                            lastMergedRow = r - 1;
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
                        int targetRow = findTargetRowDown(c, r, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            changed = true;
                            if (targetRow == lastMergedRow + 1) {
                                lastMergedRow = targetRow;
                            } else {
                                lastMergedRow = targetRow + 1;
                            }
                        } else if (canMerge(r, c)) {
                            board[r + 1][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[r + 1][c];
                            changed = true;
                            lastMergedRow = r + 1;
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
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            changed = true;
                            if (targetCol == lastMergedCol - 1) {
                                lastMergedCol = targetCol;
                            } else {
                                lastMergedCol = targetCol - 1;
                            }
                        } else if (canMerge(r, c)) {
                            board[r][c - 1] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][c - 1];
                            changed = true;
                            lastMergedCol = c - 1;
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
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            changed = true;
                            if (targetCol == lastMergedCol + 1) {
                                lastMergedCol = targetCol;
                            } else {
                                lastMergedCol = targetCol + 1;
                            }
                        } else if (canMerge(r, c)) {
                            board[r][c + 1] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][c + 1];
                            changed = true;
                            lastMergedCol = c + 1;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int col, int startRow, int lastMergedRow) {
            for (int r = startRow - 1; r >= 0; r--) {
                if (board[r][col] != 0) {
                    return r;
                }
            }
            return 0;
        }

        private int findTargetRowDown(int col, int startRow, int lastMergedRow) {
            for (int r = startRow + 1; r < 4; r++) {
                if (board[r][col] != 0) {
                    return r;
                }
            }
            return 3;
        }

        private int findTargetColLeft(int row, int startCol, int lastMergedCol) {
            for (int c = startCol - 1; c >= 0; c--) {
                if (board[row][c] != 0) {
                    return c;
                }
            }
            return 0;
        }

        private int findTargetColRight(int row, int startCol, int lastMergedCol) {
            for (int c = startCol + 1; c < 4; c++) {
                if (board[row][c] != 0) {
                    return c;
                }
            }
            return 3;
        }

        private boolean canMerge(int row, int col) {
            // Check if the current tile can merge with an adjacent tile
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            return false;
        }

        private boolean isFull() {
            // Check if the board is full
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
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