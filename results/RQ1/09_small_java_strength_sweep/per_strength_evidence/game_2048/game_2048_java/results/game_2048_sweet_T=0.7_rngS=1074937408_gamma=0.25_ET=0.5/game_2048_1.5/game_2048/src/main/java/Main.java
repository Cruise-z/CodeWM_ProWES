
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (isMovePossible()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
                spawn();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean isMovePossible() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                    if ((r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) ||
                        (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            // Determines the position and value of the new tile.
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
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int placed = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (placed == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        placed++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                            boardChanged = true;
                        }
                        if (targetRow > 0 && board[targetRow - 1][c] == board[targetRow][c]) {
                            board[targetRow - 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow - 1][c];
                            lastMergedRow = targetRow - 1;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                            boardChanged = true;
                        }
                        if (targetRow < BOARD_SIZE - 1 && board[targetRow + 1][c] == board[targetRow][c]) {
                            board[targetRow + 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow + 1][c];
                            lastMergedRow = targetRow + 1;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                            boardChanged = true;
                        }
                        if (targetCol > 0 && board[r][targetCol - 1] == board[r][targetCol]) {
                            board[r][targetCol - 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol - 1];
                            lastMergedCol = targetCol - 1;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                            boardChanged = true;
                        }
                        if (targetCol < BOARD_SIZE - 1 && board[r][targetCol + 1] == board[r][targetCol]) {
                            board[r][targetCol + 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol + 1];
                            lastMergedCol = targetCol + 1;
                            boardChanged = true;
                        }
                    }
                }
            }
            return boardChanged;
        }

        private int findTargetRowUp(int row, int col, int lastMergedRow) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] != 0 || r == lastMergedRow) {
                    return r - 1;
                }
            }
            return row - 1;
        }

        private int findTargetRowDown(int row, int col, int lastMergedRow) {
            for (int r = BOARD_SIZE - 1; r > row; r--) {
                if (board[r][col] != 0 || r == lastMergedRow) {
                    return r + 1;
                }
            }
            return row + 1;
        }

        private int findTargetColLeft(int row, int col, int lastMergedCol) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] != 0 || c == lastMergedCol) {
                    return c - 1;
                }
            }
            return col - 1;
        }

        private int findTargetColRight(int row, int col, int lastMergedCol) {
            for (int c = BOARD_SIZE - 1; c > col; c--) {
                if (board[row][c] != 0 || c == lastMergedCol) {
                    return c + 1;
                }
            }
            return col + 1;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}