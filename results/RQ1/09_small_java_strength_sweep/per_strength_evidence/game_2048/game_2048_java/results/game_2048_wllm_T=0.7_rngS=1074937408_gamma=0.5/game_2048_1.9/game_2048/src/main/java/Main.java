
import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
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
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMergeWithNeighbor(r, c)) {
                        return false;
                    }
                }
            }
            return true;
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

        private boolean canMergeWithNeighbor(int r, int c) {
            if (r > 0 && board[r][c] == board[r - 1][c]) {
                return true;
            }
            if (r < 3 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            if (c > 0 && board[r][c] == board[r][c - 1]) {
                return true;
            }
            if (c < 3 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move. Returns true if the board changed.
            int[][] previousBoard = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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
            boolean boardChanged = !Arrays.deepEquals(board, previousBoard);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                compressColumnUp(c);
                mergeColumnUp(c);
                compressColumnUp(c);
            }
        }

        private void compressColumnUp(int c) {
            for (int r = 0; r < 3; r++) {
                if (board[r][c] == 0) {
                    for (int r2 = r + 1; r2 < 4; r2++) {
                        if (board[r2][c] != 0) {
                            board[r][c] = board[r2][c];
                            board[r2][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeColumnUp(int c) {
            for (int r = 0; r < 3; r++) {
                if (board[r][c] != 0 && board[r][c] == board[r + 1][c]) {
                    board[r][c] *= 2;
                    board[r + 1][c] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                compressColumnDown(c);
                mergeColumnDown(c);
                compressColumnDown(c);
            }
        }

        private void compressColumnDown(int c) {
            for (int r = 3; r > 0; r--) {
                if (board[r][c] == 0) {
                    for (int r2 = r - 1; r2 >= 0; r2--) {
                        if (board[r2][c] != 0) {
                            board[r][c] = board[r2][c];
                            board[r2][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeColumnDown(int c) {
            for (int r = 3; r > 0; r--) {
                if (board[r][c] != 0 && board[r][c] == board[r - 1][c]) {
                    board[r][c] *= 2;
                    board[r - 1][c] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                compressRowLeft(r);
                mergeRowLeft(r);
                compressRowLeft(r);
            }
        }

        private void compressRowLeft(int r) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == 0) {
                    for (int c2 = c + 1; c2 < 4; c2++) {
                        if (board[r][c2] != 0) {
                            board[r][c] = board[r][c2];
                            board[r][c2] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeRowLeft(int r) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] != 0 && board[r][c] == board[r][c + 1]) {
                    board[r][c] *= 2;
                    board[r][c + 1] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                compressRowRight(r);
                mergeRowRight(r);
                compressRowRight(r);
            }
        }

        private void compressRowRight(int r) {
            for (int c = 3; c > 0; c--) {
                if (board[r][c] == 0) {
                    for (int c2 = c - 1; c2 >= 0; c2--) {
                        if (board[r][c2] != 0) {
                            board[r][c] = board[r][c2];
                            board[r][c2] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeRowRight(int r) {
            for (int c = 3; c > 0; c--) {
                if (board[r][c] != 0 && board[r][c] == board[r][c - 1]) {
                    board[r][c] *= 2;
                    board[r][c - 1] = 0;
                    score += board[r][c];
                }
            }
        }

        private void spawnTile() {
            // Deterministic spawn algorithm: find empty cells, choose one randomly, and place a 2 or 4.
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == 0) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        index--;
                    }
                }
            }
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be a 4x4 array");
            }
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}