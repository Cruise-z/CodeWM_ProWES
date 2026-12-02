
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
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean moveMade = false;
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }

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

            if (moveMade && spawnEnabled) {
                spawnTile();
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
            // Place a new tile at random according to PRNG with specified spawn position logic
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

        private boolean moveUp() {
            boolean moveMade = false;
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        board[r][c] += board[r + 1][c];
                        board[r + 1][c] = 0;
                        score += board[r][c];
                        moveMade = true;
                    }
                }
                compressColumn(c);
            }
            return moveMade;
        }

        private boolean moveDown() {
            boolean moveMade = false;
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
                for (int r = 3; r > 0; r--) {
                    if (board[r][c] == board[r - 1][c]) {
                        board[r][c] += board[r - 1][c];
                        board[r - 1][c] = 0;
                        score += board[r][c];
                        moveMade = true;
                    }
                }
                compressColumnReversed(c);
            }
            return moveMade;
        }

        private boolean moveLeft() {
            boolean moveMade = false;
            for (int r = 0; r < 4; r++) {
                compressRow(r);
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        board[r][c] += board[r][c + 1];
                        board[r][c + 1] = 0;
                        score += board[r][c];
                        moveMade = true;
                    }
                }
                compressRow(r);
            }
            return moveMade;
        }

        private boolean moveRight() {
            boolean moveMade = false;
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
                for (int c = 3; c > 0; c--) {
                    if (board[r][c] == board[r][c - 1]) {
                        board[r][c] += board[r][c - 1];
                        board[r][c - 1] = 0;
                        score += board[r][c];
                        moveMade = true;
                    }
                }
                compressRowReversed(r);
            }
            return moveMade;
        }

        private void compressColumn(int col) {
            for (int r = 0; r < 3; r++) {
                if (board[r][col] == 0) {
                    for (int r1 = r + 1; r1 < 4; r1++) {
                        if (board[r1][col] != 0) {
                            board[r][col] = board[r1][col];
                            board[r1][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressColumnReversed(int col) {
            for (int r = 3; r > 0; r--) {
                if (board[r][col] == 0) {
                    for (int r1 = r - 1; r1 >= 0; r1--) {
                        if (board[r1][col] != 0) {
                            board[r][col] = board[r1][col];
                            board[r1][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRow(int row) {
            for (int c = 0; c < 3; c++) {
                if (board[row][c] == 0) {
                    for (int c1 = c + 1; c1 < 4; c1++) {
                        if (board[row][c1] != 0) {
                            board[row][c] = board[row][c1];
                            board[row][c1] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowReversed(int row) {
            for (int c = 3; c > 0; c--) {
                if (board[row][c] == 0) {
                    for (int c1 = c - 1; c1 >= 0; c1--) {
                        if (board[row][c1] != 0) {
                            board[row][c] = board[row][c1];
                            board[row][c1] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            Game tempGame = new Game();
            tempGame.board = copiedBoard;
            tempGame.spawnEnabled = false;
            return tempGame.move(dir);
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}