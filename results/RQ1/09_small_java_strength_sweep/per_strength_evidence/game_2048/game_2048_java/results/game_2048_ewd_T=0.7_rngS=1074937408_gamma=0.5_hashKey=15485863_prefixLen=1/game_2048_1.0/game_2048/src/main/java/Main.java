import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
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
            // Returns a defensive deep copy of the 4x4 board
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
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
            if (hasZeroCells()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == board[r + 1][c]) {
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasZeroCells() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCount);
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, -1);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (targetRow > 0 && targetRow == lastMergedRow) {
                            board[targetRow - 1][c] += board[targetRow][c];
                            board[targetRow][c] = 0;
                            score += board[targetRow - 1][c];
                            lastMergedRow = targetRow - 1;
                        } else {
                            score += board[targetRow][c];
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, 1);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (targetRow < 3 && targetRow == lastMergedRow) {
                            board[targetRow + 1][c] += board[targetRow][c];
                            board[targetRow][c] = 0;
                            score += board[targetRow + 1][c];
                            lastMergedRow = targetRow + 1;
                        } else {
                            score += board[targetRow][c];
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumn(r, c, -1);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (targetCol > 0 && targetCol == lastMergedCol) {
                            board[r][targetCol - 1] += board[r][targetCol];
                            board[r][targetCol] = 0;
                            score += board[r][targetCol - 1];
                            lastMergedCol = targetCol - 1;
                        } else {
                            score += board[r][targetCol];
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumn(r, c, 1);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (targetCol < 3 && targetCol == lastMergedCol) {
                            board[r][targetCol + 1] += board[r][targetCol];
                            board[r][targetCol] = 0;
                            score += board[r][targetCol + 1];
                            lastMergedCol = targetCol + 1;
                        } else {
                            score += board[r][targetCol];
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRow(int r, int c, int step) {
            int targetRow = r + step;
            while (targetRow >= 0 && targetRow <= 3 && board[targetRow][c] == 0) {
                targetRow += step;
            }
            if (targetRow >= 0 && targetRow <= 3 && board[targetRow][c] == board[r][c]) {
                return targetRow;
            } else if (targetRow - step >= 0 && targetRow - step <= 3) {
                return targetRow - step;
            }
            return r;
        }

        private int findTargetColumn(int r, int c, int step) {
            int targetCol = c + step;
            while (targetCol >= 0 && targetCol <= 3 && board[r][targetCol] == 0) {
                targetCol += step;
            }
            if (targetCol >= 0 && targetCol <= 3 && board[r][targetCol] == board[r][c]) {
                return targetCol;
            } else if (targetCol - step >= 0 && targetCol - step <= 3) {
                return targetCol - step;
            }
            return c;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}