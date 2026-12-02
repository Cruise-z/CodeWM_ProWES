
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin entry point that constructs a new Game and returns immediately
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
            // Return a defensive deep copy of the board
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
            int[][] tempBoard = new int[4][4];

            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, tempBoard[r], 0, 4);
            }

            switch (dir) {
                case UP:
                    boardChanged = moveUp(board);
                    break;
                case DOWN:
                    rotate180();
                    boardChanged = moveUp(board);
                    rotate180();
                    break;
                case LEFT:
                    boardChanged = moveUp(transpose(board));
                    transpose(tempBoard);
                    break;
                case RIGHT:
                    rotate180();
                    boardChanged = moveUp(transpose(board));
                    rotate180();
                    transpose(tempBoard);
                    break;
            }

            if (boardChanged && spawnEnabled) {
                spawn();
            }

            for (int r = 0; r < 4; r++) {
                System.arraycopy(tempBoard[r], 0, board[r], 0, 4);
            }

            return boardChanged;
        }

        private boolean moveUp(int[][] board) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                int index = 0;

                // Collect non-zero tiles
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }

                // Merge tiles
                for (int r = 0; r < index - 1; r++) {
                    if (column[r] == column[r + 1]) {
                        column[r] += column[r + 1];
                        score += column[r];
                        column[r + 1] = 0;
                        changed = true;
                    }
                }

                // Place merged tiles back
                index = 0;
                for (int r = 0; r < 4; r++) {
                    board[r][c] = column[index++];
                }

                // If any tile was moved, mark board as changed
                if (!Arrays.equals(column, board[c])) {
                    changed = true;
                }
            }
            return changed;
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

            if (emptyCount == 0) {
                return; // No empty space to spawn
            }

            int emptyIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && --emptyIndex == -1) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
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

        private void rotate180() {
            for (int r = 0; r < 2; r++) {
                for (int c = 0; c < 4; c++) {
                    int temp = board[r][c];
                    board[r][c] = board[3 - r][3 - c];
                    board[3 - r][3 - c] = temp;
                }
            }
        }

        private int[][] transpose(int[][] matrix) {
            int[][] transposed = new int[4][4];
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    transposed[c][r] = matrix[r][c];
                }
            }
            return transposed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}