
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
           (board = new int[4][4]);
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible
            if (isEmptyCell()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules
            int originalScore = score;
            boolean moveMade = false;

            switch (dir) {
                case UP:
                    moveMade = moveUp();
                    break;
                case DOWN:
                    moveMade = moveDown();
                    break;
                case LEFT:
                    moveMade = moveLeft();
                    break;
                case RIGHT:
                    moveMade = moveRight();
                    break;
            }

            if (moveMade) {
                score += (score - originalScore);
                if (spawnEnabled) {
                    spawnTile();
                }
            }
            return moveMade;
        }

        public void reset() {
            // Resets to initial deterministic state
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Place a random tile at the earliest unoccupied square of the matrix; with one chance in ten there is a 4; with nine chances in ten there is a 2
            int emptyCellsCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCellsCount++;
                    }
                }
            }
            if (emptyCellsCount == 0) {
                return;
            }
            int emptyIndex = rng.nextInt(emptyCellsCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && --emptyIndex == -1) {
                        board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                        return;
                    }
                }
            }
        }

        private boolean isEmptyCell() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean moveMade = false;
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
                compressColumn(c);
                compressColumn(c);
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int r = 1; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == board[r - 1][c] && board[r][c] != 0) {
                        board[r - 1][c] += board[r][c];
                        board[r][c] = 0;
                        moveMade = true;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            return moveMade;
        }

        private boolean moveDown() {
            boolean moveMade = false;
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
                compressColumnReversed(c);
                compressColumnReversed(c);
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int r = 2; r >= 0; r--) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == board[r + 1][c] && board[r][c] != 0) {
                        board[r + 1][c] += board[r][c];
                        board[r][c] = 0;
                        moveMade = true;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            return moveMade;
        }

        private boolean moveLeft() {
            boolean moveMade = false;
            for (int r = 0; r < 4; r++) {
                compressRow(r);
                compressRow(r);
                compressRow(r);
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] == board[r][c - 1] && board[r][c] != 0) {
                        board[r][c - 1] += board[r][c];
                        board[r][c] = 0;
                        moveMade = true;
                    }
                }
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            return moveMade;
        }

        private boolean moveRight() {
            boolean moveMade = false;
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
                compressRowReversed(r);
                compressRowReversed(r);
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] == board[r][c + 1] && board[r][c] != 0) {
                        board[r][c + 1] += board[r][c];
                        board[r][c] = 0;
                        moveMade = true;
                    }
                }
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            return moveMade;
        }

        private void compressRow(int row) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == 0 && board[row][col + 1] != 0) {
                    board[row][col] = board[row][col + 1];
                    board[row][col + 1] = 0;
                }
            }
        }

        private void compressRowReversed(int row) {
            for (int col = 3; col > 0; col--) {
                if (board[row][col] == 0 && board[row][col - 1] != 0) {
                    board[row][col] = board[row][col - 1];
                    board[row][col - 1] = 0;
                }
            }
        }

        private void compressColumn(int column) {
            for (int row = 0; row < 3; row++) {
                if (board[row][column] == 0 && board[row + 1][column] != 0) {
                    board[row][column] = board[row + 1][column];
                    board[row + 1][column] = 0;
                }
            }
        }

        private void compressColumnReversed(int column) {
            for (int row = 3; row > 0; row--) {
                if (board[row][column] == 0 && board[row - 1][column] != 0) {
                    board[row][column] = board[row - 1][column];
                    board[row - 1][column] = 0;
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}