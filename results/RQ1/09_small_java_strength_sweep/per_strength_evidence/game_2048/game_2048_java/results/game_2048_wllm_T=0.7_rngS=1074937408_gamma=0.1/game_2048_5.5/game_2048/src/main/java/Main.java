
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
                System.arraycopy(board[dir.remapRowIndex(r)], 0, currentRow, 0, 4);

                currentRow = compress(currentRow);
                currentRow = merge(currentRow);
                currentRow = compress(currentRow);

                System.arraycopy(currentRow, 0, board[dir.remapRowIndex(r)], 0, 4);

                // Check if row changed
                if (!Arrays.equals(currentRow, new int[]{board[dir.remapRowIndex(r)][0], board[dir.remapRowIndex(r)][1], board[dir.remapRowIndex(r)][2], board[dir.remapRowIndex(r)][3]})) {
                    boardChanged = true;
                }
            }

            if (boardChanged && spawnEnabled) {
                spawn();
            }

            return boardChanged;
        }

        private int[] merge(int[] currentRow) {
            for (int i = 0; i < 3; i++) {
                if (currentRow[i] != 0 && currentRow[i] == currentRow[i + 1]) {
                    currentRow[i] += currentRow[i + 1];
                    score += currentRow[i];
                    currentRow[i + 1] = 0;
                }
            }
            return currentRow;
        }

        private int[] compress(int[] currentRow) {
            int[] compRow = new int[4];
            for (int i = 0, j = 0; i < 4; i++) {
                if (currentRow[i] != 0) {
                    compRow[j++] = currentRow[i];
                }
            }
            return compRow;
        }

        public void reset() {
            board = new int[4][4];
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
                return; // No empty space, cannot spawn
            }

            int emptyIndex = rng.nextInt(emptyCellsCount);
            for (int r = 0, i = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (i == emptyIndex) {
                            board[r][c] = rng.nextInt(10) == 0 ? 4 : 2;
                            return; // Place spawned tile
                        }
                        i++;
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP {
            @Override
            int remapRowIndex(int row) {
                return row;
            }

            @Override
            int remapColIndex(int col) {
                return col;
            }
        },
        DOWN {
            @Override
            int remapRowIndex(int row) {
                return 3 - row;
            }

            @Override
            int remapColIndex(int col) {
                return col;
            }
        },
        LEFT {
            @Override
            int remapRowIndex(int row) {
                return row;
            }

            @Override
            int remapColIndex(int col) {
                return col;
            }
        },
        RIGHT {
            @Override
            int remapRowIndex(int row) {
                return row;
            }

            @Override
            int remapColIndex(int col) {
                return 3 - col;
            }
        };

        abstract int remapRowIndex(int row);
        abstract int remapColIndex(int col);
    }
}