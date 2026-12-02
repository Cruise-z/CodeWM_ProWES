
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
                int[] currentRow = new int[4];
                System.arraycopy(board[dir.remapRow(r)], 0, currentRow, 0, 4);

                currentRow = compress(currentRow);
                currentRow = merge(currentRow);
                currentRow = compress(currentRow);

                System.arraycopy(currentRow, 0, board[dir.remapRow(r)], 0, 4);

                if (!Arrays.equals(currentRow, board[dir.remapRow(r)])) {
                    boardChanged = true;
                }

            }

            if (spawnEnabled && boardChanged) {
                spawn();
            }

            return boardChanged;
        }

        private int[] merge(int[] currentRow) {
            for (int col = 0; col < 3; col++) {
                if (currentRow[col] != 0 && currentRow[col] == currentRow[col + 1]) {
                    currentRow[col] += currentRow[col + 1];
                    score += currentRow[col];
                    currentRow[col + 1] = 0;
                }
            }
            return currentRow;
        }

        private int[] compress(int[] currentRow) {
            int[] compRow = new int[4];
            for (int col = 0, cc = 0; col < 4; col++) {
                if (currentRow[col] != 0) {
                    compRow[cc++] = currentRow[col];
                }
            }
            return compRow;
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

        private void spawn() {
            int emptyCellsCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCellsCount++;
                    }
                }
            }
            if (emptyCellsCount == 0) {
                return; // Cannot spawn any tile
            }

            int emptyCellPos = rng.nextInt(emptyCellsCount);
            for (int r = 0, cc = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && cc++ == emptyCellPos) {
                        board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                        return; // Place only one tile
                    }
                }
            }
        }
    }

    public static enum Direction {
        LEFT(0, 4, 4, 4),
        RIGHT(0, 4, -4, 4),
        UP(4, 4, 4, 4),
        DOWN(4, 4, 4, -4);

        private final int rowStep;
        private final int rowMax;
        private final int colStep;
        private final int colMax;

        Direction(int rowStep, int rowMax, int colStep, int colMax) {
            this.rowStep = rowStep;
            this.rowMax = rowMax;
            this.colStep = colStep;
            this.colMax = colMax;
        }

        int remapRow(int row) {
            return (rowStep > 0 || (rowStep == 0 && colStep <= 0)) ? ((rowMax - 4 + rowStep) * rowStep) / 4 + 4 + rowStep
                                                                 : (row * rowStep) % rowMax;
        }

        int remapCol(int col) {
            return (colStep > 0 || (colStep <= 0 && rowStep <= 0)) ? ((colMax - 4 + colStep) * colStep) / 4 + 4 + colStep
                                                                 : (col * colStep) % colMax;
        }
    }
}