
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return false;
                    }
                }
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
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            // Spawns exactly one new tile deterministically.
            int emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            emptyCount = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (emptyCount == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        emptyCount++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(c, r, -1);
                        if (targetRow != r || (targetRow > 0 && board[targetRow - 1][c] == board[targetRow][c])) {
                            moved = true;
                        }
                        if (targetRow > 0 && board[targetRow - 1][c] == board[targetRow][c] && lastMergedRow != targetRow - 1) {
                            board[targetRow - 1][c] *= 2;
                            score += board[targetRow - 1][c];
                            board[targetRow][c] = 0;
                            lastMergedRow = targetRow - 1;
                        } else if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(c, r, BOARD_SIZE);
                        if (targetRow != r || (targetRow < BOARD_SIZE - 1 && board[targetRow + 1][c] == board[targetRow][c])) {
                            moved = true;
                        }
                        if (targetRow < BOARD_SIZE - 1 && board[targetRow + 1][c] == board[targetRow][c] && lastMergedRow != targetRow + 1) {
                            board[targetRow + 1][c] *= 2;
                            score += board[targetRow + 1][c];
                            board[targetRow][c] = 0;
                            lastMergedRow = targetRow + 1;
                        } else if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumn(r, c, -1);
                        if (targetCol != c || (targetCol > 0 && board[r][targetCol - 1] == board[r][targetCol])) {
                            moved = true;
                        }
                        if (targetCol > 0 && board[r][targetCol - 1] == board[r][targetCol] && lastMergedCol != targetCol - 1) {
                            board[r][targetCol - 1] *= 2;
                            score += board[r][targetCol - 1];
                            board[r][targetCol] = 0;
                            lastMergedCol = targetCol - 1;
                        } else if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumn(r, c, BOARD_SIZE);
                        if (targetCol != c || (targetCol < BOARD_SIZE - 1 && board[r][targetCol + 1] == board[r][targetCol])) {
                            moved = true;
                        }
                        if (targetCol < BOARD_SIZE - 1 && board[r][targetCol + 1] == board[r][targetCol] && lastMergedCol != targetCol + 1) {
                            board[r][targetCol + 1] *= 2;
                            score += board[r][targetCol + 1];
                            board[r][targetCol] = 0;
                            lastMergedCol = targetCol + 1;
                        } else if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
            return moved;
        }

        private int findTargetRow(int col, int startRow, int direction) {
            for (int r = startRow + direction; r >= 0 && r < BOARD_SIZE; r += direction) {
                if (board[r][col] == 0) {
                    return r;
                }
            }
            return startRow;
        }

        private int findTargetColumn(int row, int startCol, int direction) {
            for (int c = startCol + direction; c >= 0 && c < BOARD_SIZE; c += direction) {
                if (board[row][c] == 0) {
                    return c;
                }
            }
            return startCol;
        }

        private boolean isMovePossible() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 ||
                        (r > 0 && board[r][c] == board[r - 1][c]) ||
                        (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) ||
                        (c > 0 && board[r][c] == board[r][c - 1]) ||
                        (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}