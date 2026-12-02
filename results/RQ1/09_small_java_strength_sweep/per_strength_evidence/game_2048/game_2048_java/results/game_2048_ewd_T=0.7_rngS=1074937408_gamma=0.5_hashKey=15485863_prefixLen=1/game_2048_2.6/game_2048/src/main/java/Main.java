import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 ||
                        (c < 3 && board[r][c] == board[r][c + 1]) ||
                        (r < 3 && board[r][c] == board[r + 1][c])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int[][] prevBoard = copyBoard(board);
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }
            if (moved) {
                score += calculateScore(prevBoard);
                if (spawnEnabled) {
                    spawn();
                }
            }
            return moved;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, -1);
                        moved |= (targetRow != r);
                        if (targetRow == lastMergedRow) {
                            board[targetRow][c] *= 2;
                            board[r][c] = 0;
                            lastMergedRow--;
                        } else {
                            if (targetRow != r) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, 4);
                        moved |= (targetRow != r);
                        if (targetRow == lastMergedRow) {
                            board[targetRow][c] *= 2;
                            board[r][c] = 0;
                            lastMergedRow++;
                        } else {
                            if (targetRow != r) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetCol(r, c, -1);
                        moved |= (targetCol != c);
                        if (targetCol == lastMergedCol) {
                            board[r][targetCol] *= 2;
                            board[r][c] = 0;
                            lastMergedCol--;
                        } else {
                            if (targetCol != c) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetCol(r, c, 4);
                        moved |= (targetCol != c);
                        if (targetCol == lastMergedCol) {
                            board[r][targetCol] *= 2;
                            board[r][c] = 0;
                            lastMergedCol++;
                        } else {
                            if (targetCol != c) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return moved;
        }

        private int findTargetRow(int startRow, int col, int limit) {
            for (int r = startRow + Math.signum(limit - startRow); r >= 0 && r < 4; r += Math.signum(limit - startRow)) {
                if (board[r][col] == 0 || board[r][col] == board[startRow][col]) {
                    return r;
                }
            }
            return startRow;
        }

        private int findTargetCol(int row, int startCol, int limit) {
            for (int c = startCol + Math.signum(limit - startCol); c >= 0 && c < 4; c += Math.signum(limit - startCol)) {
                if (board[row][c] == 0 || board[row][c] == board[row][startCol]) {
                    return c;
                }
            }
            return startCol;
        }

        private int calculateScore(int[][] prevBoard) {
            int scoreIncrease = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (prevBoard[r][c] > 0 && prevBoard[r][c] == board[r][c] / 2) {
                        scoreIncrease += board[r][c];
                    }
                }
            }
            return scoreIncrease;
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCellCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCellCount++;
                    }
                }
            }
            if (emptyCellCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCellCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private int[][] copyBoard(int[][] original) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(original[r], 4);
            }
            return copy;
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}