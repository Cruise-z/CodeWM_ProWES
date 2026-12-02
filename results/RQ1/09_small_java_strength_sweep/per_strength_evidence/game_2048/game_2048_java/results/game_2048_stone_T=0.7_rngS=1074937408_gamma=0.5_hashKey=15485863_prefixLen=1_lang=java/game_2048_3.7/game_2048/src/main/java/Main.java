import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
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
            if (countZeros() > 0) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == board[r][c + 1] || board[c][r] == board[c + 1][r]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCount = countZeros();
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int index = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && index++ == spawnIndex) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
        }

        private int countZeros() {
            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPosition = -2; // Initialize to invalid position
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = compressUp(board, r, c);
                        if (targetRow != r) {
                            changed = true;
                        }
                        if (targetRow > 0 && board[targetRow - 1][c] == board[targetRow][c]
                                && lastMergedPosition != targetRow - 1) {
                            board[targetRow - 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow - 1][c];
                            changed = true;
                            lastMergedPosition = targetRow - 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPosition = 6; // Initialize to invalid position
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = compressDown(board, r, c);
                        if (targetRow != r) {
                            changed = true;
                        }
                        if (targetRow < 3 && board[targetRow + 1][c] == board[targetRow][c]
                                && lastMergedPosition != targetRow + 1) {
                            board[targetRow + 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow + 1][c];
                            changed = true;
                            lastMergedPosition = targetRow + 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPosition = -2; // Initialize to invalid position
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = compressLeft(board, r, c);
                        if (targetCol != c) {
                            changed = true;
                        }
                        if (targetCol > 0 && board[r][targetCol - 1] == board[r][targetCol]
                                && lastMergedPosition != targetCol - 1) {
                            board[r][targetCol - 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol - 1];
                            changed = true;
                            lastMergedPosition = targetCol - 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPosition = 6; // Initialize to invalid position
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = compressRight(board, r, c);
                        if (targetCol != c) {
                            changed = true;
                        }
                        if (targetCol < 3 && board[r][targetCol + 1] == board[r][targetCol]
                                && lastMergedPosition != targetCol + 1) {
                            board[r][targetCol + 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol + 1];
                            changed = true;
                            lastMergedPosition = targetCol + 1;
                        }
                    }
                }
            }
            return changed;
        }

        private int compressUp(int[][] board, int row, int col) {
            int targetRow = row;
            while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                board[targetRow - 1][col] = board[targetRow][col];
                board[targetRow][col] = 0;
                targetRow--;
            }
            return targetRow;
        }

        private int compressDown(int[][] board, int row, int col) {
            int targetRow = row;
            while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                board[targetRow + 1][col] = board[targetRow][col];
                board[targetRow][col] = 0;
                targetRow++;
            }
            return targetRow;
        }

        private int compressLeft(int[][] board, int row, int col) {
            int targetCol = col;
            while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                board[row][targetCol - 1] = board[row][targetCol];
                board[row][targetCol] = 0;
                targetCol--;
            }
            return targetCol;
        }

        private int compressRight(int[][] board, int row, int col) {
            int targetCol = col;
            while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                board[row][targetCol + 1] = board[row][targetCol];
                board[row][targetCol] = 0;
                targetCol++;
            }
            return targetCol;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}