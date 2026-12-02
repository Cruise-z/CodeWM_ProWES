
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

        private int[] merge(int[] row) {
            for (int col = 0; col < 3; col++) {
                if (row[col] != 0 && row[col] == row[col + 1]) {
                    row[col] += row[col + 1];
                    score += row[col];
                    row[col + 1] = 0;
                }
            }
            return row;
        }

        private int[] compress(int[] row) {
            int[] newRow = new int[4];
            for (int colOld = 0, colNew = 0; colOld < 4; colOld++) {
                if (row[colOld] != 0) {
                    newRow[colNew++] = row[colOld];
                }
            }
            return newRow;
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

        public void reset() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP {
            @Override
            int remapRow(int row) {
                return row;
            }

            @Override
            int remapCol(int col) {
                return col;
            }
        },
        DOWN {
            @Override
            int remapRow(int row) {
                return 3 - row;
            }

            @Override
            int remapCol(int col) {
                return col;
            }
        },
        LEFT {
            @Override
            int remapRow(int row) {
                return row;
            }

            @Override
            int remapCol(int col) {
                return col;
            }
        },
        RIGHT {
            @Override
            int remapRow(int row) {
                return row;
            }

            @Override
            int remapCol(int col) {
                return 3 - col;
            }
        };

        abstract int remapRow(int row);
        abstract int remapCol(int col);
    }
}