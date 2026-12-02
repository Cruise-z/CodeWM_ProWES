import java.util.Random;

public class Main {
    private Main() {}

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int WIN_TILE_VALUE = 2048;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            rng = new Random(DEFAULT_SEED);
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= WIN_TILE_VALUE) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (countEmptyTiles() > 0) {
                return false;
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if ((j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) ||
                        (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j])) {
                        return false;
                    }
                }
            }

            return true;
        }

        public boolean move(Direction dir) {
            int[][] originalBoard = getBoard();
            boolean boardChanged = false;

            switch (dir) {
                case UP:
                    boardChanged = slideUp();
                    break;
                case DOWN:
                    boardChanged = slideDown();
                    break;
                case LEFT:
                    boardChanged = slideLeft();
                    break;
                case RIGHT:
                    boardChanged = slideRight();
                    break;
            }

            if (boardChanged && spawnEnabled) {
                spawnTile();
            }

            return !arraysEqual(originalBoard, getBoard());
        }

        public void reset() {
            rng.setSeed(DEFAULT_SEED);
            clearBoard();
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }

            clearBoard();
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }

            this.spawnEnabled = enablePostMoveSpawn;
            this.score = 0;
        }

        private void clearBoard() {
            for (int[] row : board) {
                for (int i = 0; i < row.length; i++) {
                    row[i] = 0;
                }
            }
        }

        private void spawnTile() {
            int emptyTileCount = countEmptyTiles();
            if (emptyTileCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyTileCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;

            int emptyTileCounter = 0;
            spawnLoop:
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (emptyTileCounter == spawnIndex) {
                            board[i][j] = spawnValue;
                            break spawnLoop;
                        }
                        emptyTileCounter++;
                    }
                }
            }
        }

        private int countEmptyTiles() {
            int count = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean slideUp() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                int lastNonZeroRow = -1;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (lastNonZeroRow == -1) {
                            lastNonZeroRow = row;
                        } else {
                            if (board[lastNonZeroRow][col] == board[row][col] && lastMergedRow != lastNonZeroRow) {
                                score += board[lastNonZeroRow][col] * 2;
                                board[lastNonZeroRow][col] *= 2;
                                board[row][col] = 0;
                                lastMergedRow = lastNonZeroRow;
                                lastNonZeroRow = row;
                                boardChanged = true;
                            } else {
                                if (lastNonZeroRow + 1 == row) {
                                    lastNonZeroRow = row;
                                } else {
                                    board[lastNonZeroRow + 1][col] = board[row][col];
                                    board[row][col] = 0;
                                    lastNonZeroRow++;
                                    boardChanged = true;
                                }
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean slideDown() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                int lastNonZeroRow = -1;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastNonZeroRow == -1) {
                            lastNonZeroRow = row;
                        } else {
                            if (board[lastNonZeroRow][col] == board[row][col] && lastMergedRow != lastNonZeroRow) {
                                score += board[lastNonZeroRow][col] * 2;
                                board[lastNonZeroRow][col] *= 2;
                                board[row][col] = 0;
                                lastMergedRow = lastNonZeroRow;
                                lastNonZeroRow = row;
                                boardChanged = true;
                            } else {
                                if (lastNonZeroRow - 1 == row) {
                                    lastNonZeroRow = row;
                                } else {
                                    board[lastNonZeroRow - 1][col] = board[row][col];
                                    board[row][col] = 0;
                                    lastNonZeroRow--;
                                    boardChanged = true;
                                }
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean slideLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                int lastNonZeroCol = -1;
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (lastNonZeroCol == -1) {
                            lastNonZeroCol = col;
                        } else {
                            if (board[row][lastNonZeroCol] == board[row][col] && lastMergedCol != lastNonZeroCol) {
                                score += board[row][lastNonZeroCol] * 2;
                                board[row][lastNonZeroCol] *= 2;
                                board[row][col] = 0;
                                lastMergedCol = lastNonZeroCol;
                                lastNonZeroCol = col;
                                boardChanged = true;
                            } else {
                                if (lastNonZeroCol + 1 == col) {
                                    lastNonZeroCol = col;
                                } else {
                                    board[row][lastNonZeroCol + 1] = board[row][col];
                                    board[row][col] = 0;
                                    lastNonZeroCol++;
                                    boardChanged = true;
                                }
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean slideRight() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                int lastNonZeroCol = -1;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastNonZeroCol == -1) {
                            lastNonZeroCol = col;
                        } else {
                            if (board[row][lastNonZeroCol] == board[row][col] && lastMergedCol != lastNonZeroCol) {
                                score += board[row][lastNonZeroCol] * 2;
                                board[row][lastNonZeroCol] *= 2;
                                board[row][col] = 0;
                                lastMergedCol = lastNonZeroCol;
                                lastNonZeroCol = col;
                                boardChanged = true;
                            } else {
                                if (lastNonZeroCol - 1 == col) {
                                    lastNonZeroCol = col;
                                } else {
                                    board[row][lastNonZeroCol - 1] = board[row][col];
                                    board[row][col] = 0;
                                    lastNonZeroCol--;
                                    boardChanged = true;
                                }
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean arraysEqual(int[][] a, int[][] b) {
            if (a.length != b.length) {
                return false;
            }

            for (int i = 0; i < a.length; i++) {
                if (a[i].length != b[i].length || !java.util.Arrays.equals(a[i], b[i])) {
                    return false;
                }
            }

            return true;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}