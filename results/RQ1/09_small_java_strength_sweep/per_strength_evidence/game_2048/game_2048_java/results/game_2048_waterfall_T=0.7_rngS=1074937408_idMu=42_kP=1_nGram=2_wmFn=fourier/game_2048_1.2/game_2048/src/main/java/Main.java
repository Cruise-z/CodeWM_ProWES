import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            int[][] originalBoard = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean boardChanged = !Arrays.deepEquals(originalBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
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

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                compressColumn(col);
                mergeColumn(col);
                compressColumn(col);
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                compressColumnReverse(col);
                mergeColumnReverse(col);
                compressColumnReverse(col);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                compressRow(row);
                mergeRow(row);
                compressRow(row);
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                compressRowReverse(row);
                mergeRowReverse(row);
                compressRowReverse(row);
            }
        }

        private void compressColumn(int col) {
            for (int i = 0, lastNonZero = -1; i < BOARD_SIZE; i++) {
                if (board[i][col] != 0) {
                    if (lastNonZero != i - 1) {
                        board[lastNonZero + 1][col] = board[i][col];
                        board[i][col] = 0;
                    }
                    lastNonZero++;
                }
            }
        }

        private void compressColumnReverse(int col) {
            for (int i = BOARD_SIZE - 1, lastNonZero = BOARD_SIZE; i >= 0; i--) {
                if (board[i][col] != 0) {
                    if (lastNonZero != i + 1) {
                        board[lastNonZero - 1][col] = board[i][col];
                        board[i][col] = 0;
                    }
                    lastNonZero--;
                }
            }
        }

        private void mergeColumn(int col) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (board[i][col] == board[i + 1][col] && board[i][col] != 0) {
                    board[i][col] *= 2;
                    score += board[i][col];
                    board[i + 1][col] = 0;
                }
            }
        }

        private void mergeColumnReverse(int col) {
            for (int i = BOARD_SIZE - 1; i > 0; i--) {
                if (board[i][col] == board[i - 1][col] && board[i][col] != 0) {
                    board[i][col] *= 2;
                    score += board[i][col];
                    board[i - 1][col] = 0;
                }
            }
        }

        private void compressRow(int row) {
            for (int i = 0, lastNonZero = -1; i < BOARD_SIZE; i++) {
                if (board[row][i] != 0) {
                    if (lastNonZero != i - 1) {
                        board[row][lastNonZero + 1] = board[row][i];
                        board[row][i] = 0;
                    }
                    lastNonZero++;
                }
            }
        }

        private void compressRowReverse(int row) {
            for (int i = BOARD_SIZE - 1, lastNonZero = BOARD_SIZE; i >= 0; i--) {
                if (board[row][i] != 0) {
                    if (lastNonZero != i + 1) {
                        board[row][lastNonZero - 1] = board[row][i];
                        board[row][i] = 0;
                    }
                    lastNonZero--;
                }
            }
        }

        private void mergeRow(int row) {
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (board[row][i] == board[row][i + 1] && board[row][i] != 0) {
                    board[row][i] *= 2;
                    score += board[row][i];
                    board[row][i + 1] = 0;
                }
            }
        }

        private void mergeRowReverse(int row) {
            for (int i = BOARD_SIZE - 1; i > 0; i--) {
                if (board[row][i] == board[row][i - 1] && board[row][i] != 0) {
                    board[row][i] *= 2;
                    score += board[row][i];
                    board[row][i - 1] = 0;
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
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}