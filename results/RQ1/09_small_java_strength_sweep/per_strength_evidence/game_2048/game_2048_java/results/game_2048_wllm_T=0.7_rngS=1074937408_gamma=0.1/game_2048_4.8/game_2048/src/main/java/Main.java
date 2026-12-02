
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Construct a new Game with default deterministic seed and return immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the 4x4 board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 || (r < 3 && board[r][c] == board[r + 1][c])
                            || (c < 3 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                System.arraycopy(board[dir.remapRowIndex(r)], 0, row, 0, 4);

                // Compress row, ignoring zeroes
                compress(row);

                // Merge equal, adjacent numbers
                for (int i = 0; i < 3; i++) {
                    if (row[i] != 0 && row[i] == row[i + 1]) {
                        row[i] += row[i + 1];
                        row[i + 1] = 0;
                        score += row[i];
                        boardChanged = true;
                    }
                }

                // Compress row, ignoring zeroes again
                compress(row);

                // Place resulting row back into board
                System.arraycopy(row, 0, board[dir.remapRowIndex(r)], 0, 4);

                // Vertical moves need column index remapping
                for (int c = 0; c < 4; c++) {
                    board[dir.remapRowIndex(r)][dir.remapColIndex(c)] = row[c];
                }

            }
            if (spawnEnabled && boardChanged) {
                spawn();
            }
            return boardChanged;
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void compress(int[] row) {
            for (int r = 0, i = 0; i < 4; i++) {
                if (row[i] != 0) {
                    if (r != i) {
                        row[r] = row[i];
                        row[i] = 0;
                    }
                    r++;
                }
            }
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int emptyIndex = rng.nextInt(emptyCount);
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0 && --emptyIndex == -1) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;

        public int remapRowIndex(int row) {
            return this == DOWN ? 3 - row : row;
        }

        public int remapColIndex(int col) {
            return this == RIGHT ? 3 - col : col;
        }
    }
}