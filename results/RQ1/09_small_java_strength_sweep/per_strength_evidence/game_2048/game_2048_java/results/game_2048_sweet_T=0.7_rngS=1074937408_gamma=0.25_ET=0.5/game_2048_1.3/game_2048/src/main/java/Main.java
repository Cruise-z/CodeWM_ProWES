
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
            // Deterministic spawn algorithm.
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
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentEmptyIndex = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyIndex == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentEmptyIndex++;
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
                        int newRow = compressUp(r, c);
                        if (newRow > 0 && board[newRow - 1][c] == board[newRow][c] && lastMergedRow != newRow - 1) {
                            board[newRow - 1][c] *= 2;
                            score += board[newRow - 1][c];
                            board[newRow][c] = 0;
                            lastMergedRow = newRow - 1;
                            moved = true;
                        } else if (newRow != r) {
                            board[newRow][c] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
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
                        int newRow = compressDown(r, c);
                        if (newRow < BOARD_SIZE - 1 && board[newRow + 1][c] == board[newRow][c] && lastMergedRow != newRow + 1) {
                            board[newRow + 1][c] *= 2;
                            score += board[newRow + 1][c];
                            board[newRow][c] = 0;
                            lastMergedRow = newRow + 1;
                            moved = true;
                        } else if (newRow != r) {
                            board[newRow][c] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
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
                        int newCol = compressLeft(r, c);
                        if (newCol > 0 && board[r][newCol - 1] == board[r][newCol] && lastMergedCol != newCol - 1) {
                            board[r][newCol - 1] *= 2;
                            score += board[r][newCol - 1];
                            board[r][newCol] = 0;
                            lastMergedCol = newCol - 1;
                            moved = true;
                        } else if (newCol != c) {
                            board[r][newCol] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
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
                        int newCol = compressRight(r, c);
                        if (newCol < BOARD_SIZE - 1 && board[r][newCol + 1] == board[r][newCol] && lastMergedCol != newCol + 1) {
                            board[r][newCol + 1] *= 2;
                            score += board[r][newCol + 1];
                            board[r][newCol] = 0;
                            lastMergedCol = newCol + 1;
                            moved = true;
                        } else if (newCol != c) {
                            board[r][newCol] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private int compressUp(int row, int col) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] == 0) {
                    return r;
                }
            }
            return row;
        }

        private int compressDown(int row, int col) {
            for (int r = BOARD_SIZE - 1; r > row; r--) {
                if (board[r][col] == 0) {
                    return r;
                }
            }
            return row;
        }

        private int compressLeft(int row, int col) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] == 0) {
                    return c;
                }
            }
            return col;
        }

        private int compressRight(int row, int col) {
            for (int c = BOARD_SIZE - 1; c > col; c--) {
                if (board[row][c] == 0) {
                    return c;
                }
            }
            return col;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}