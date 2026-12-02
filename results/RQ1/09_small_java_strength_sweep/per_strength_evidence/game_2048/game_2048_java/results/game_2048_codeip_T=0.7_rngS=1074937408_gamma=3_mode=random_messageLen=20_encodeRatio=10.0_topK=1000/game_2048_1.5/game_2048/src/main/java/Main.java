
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
            if (board.length != 4 || Arrays.stream(board).anyMatch(row -> row.length != 4)) {
                throw new IllegalArgumentException("Board must be a 4x4 array");
            }
            this.board = Arrays.stream(board)
                               .map(int[]::clone)
                               .toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn a new tile on the board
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
                return; // No empty cells to spawn into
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
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int newRow = findTargetRowUp(r, c);
                        if (newRow != r || canMerge(newRow, c)) {
                            changed = true;
                            if (canMerge(newRow, c)) {
                                board[newRow][c] += board[r][c];
                                score += board[newRow][c];
                            } else {
                                board[newRow][c] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int newRow = findTargetRowDown(r, c);
                        if (newRow != r || canMerge(newRow, c)) {
                            changed = true;
                            if (canMerge(newRow, c)) {
                                board[newRow][c] += board[r][c];
                                score += board[newRow][c];
                            } else {
                                board[newRow][c] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int newCol = findTargetColLeft(r, c);
                        if (newCol != c || canMerge(r, newCol)) {
                            changed = true;
                            if (canMerge(r, newCol)) {
                                board[r][newCol] += board[r][c];
                                score += board[r][newCol];
                            } else {
                                board[r][newCol] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int newCol = findTargetColRight(r, c);
                        if (newCol != c || canMerge(r, newCol)) {
                            changed = true;
                            if (canMerge(r, newCol)) {
                                board[r][newCol] += board[r][c];
                                score += board[r][newCol];
                            } else {
                                board[r][newCol] = board[r][c];
                            }
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int row, int col) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] != 0) {
                    return r;
                }
            }
            return row;
        }

        private int findTargetRowDown(int row, int col) {
            for (int r = 3; r > row; r--) {
                if (board[r][col] != 0) {
                    return r;
                }
            }
            return row;
        }

        private int findTargetColLeft(int row, int col) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] != 0) {
                    return c;
                }
            }
            return col;
        }

        private int findTargetColRight(int row, int col) {
            for (int c = 3; c > col; c--) {
                if (board[row][c] != 0) {
                    return c;
                }
            }
            return col;
        }

        private boolean canMerge(int row, int col) {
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

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}