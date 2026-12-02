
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
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, boardCopy[r], 0, 4);
            }
            return boardCopy;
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
            if (hasEmptyCells()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r > 0 && board[r][c] == board[r - 1][c]) {
                        return false;
                    }
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c > 0 && board[r][c] == board[r][c - 1]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean hasChanged = false;
            switch (dir) {
                case UP:
                    hasChanged = moveUp();
                    break;
                case DOWN:
                    hasChanged = moveDown();
                    break;
                case LEFT:
                    hasChanged = moveLeft();
                    break;
                case RIGHT:
                    hasChanged = moveRight();
                    break;
            }
            if (hasChanged && spawnEnabled) {
                spawn();
            }
            return hasChanged;
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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

        private boolean moveUp() {
            boolean hasChanged = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int insertPos = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (insertPos == r) {
                            continue;
                        }
                        if (lastMergedRow == insertPos - 1 && board[lastMergedRow][c] == board[r][c]) {
                            board[lastMergedRow][c] *= 2;
                            score += board[lastMergedRow][c];
                            board[r][c] = 0;
                            lastMergedRow++;
                        } else {
                            board[insertPos][c] = board[r][c];
                            board[r][c] = 0;
                            if (lastMergedRow == insertPos - 1) {
                                insertPos++;
                            } else {
                                lastMergedRow = insertPos;
                                insertPos++;
                            }
                        }
                        hasChanged = true;
                    }
                }
            }
            return hasChanged;
        }

        private boolean moveDown() {
            boolean hasChanged = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int insertPos = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (insertPos == r) {
                            continue;
                        }
                        if (lastMergedRow == insertPos + 1 && board[lastMergedRow][c] == board[r][c]) {
                            board[lastMergedRow][c] *= 2;
                            score += board[lastMergedRow][c];
                            board[r][c] = 0;
                            lastMergedRow--;
                        } else {
                            board[insertPos][c] = board[r][c];
                            board[r][c] = 0;
                            if (lastMergedRow == insertPos + 1) {
                                insertPos--;
                            } else {
                                lastMergedRow = insertPos;
                                insertPos--;
                            }
                        }
                        hasChanged = true;
                    }
                }
            }
            return hasChanged;
        }

        private boolean moveLeft() {
            boolean hasChanged = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertPos = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (insertPos == c) {
                            continue;
                        }
                        if (lastMergedCol == insertPos - 1 && board[r][lastMergedCol] == board[r][c]) {
                            board[r][lastMergedCol] *= 2;
                            score += board[r][lastMergedCol];
                            board[r][c] = 0;
                            lastMergedCol++;
                        } else {
                            board[r][insertPos] = board[r][c];
                            board[r][c] = 0;
                            if (lastMergedCol == insertPos - 1) {
                                insertPos++;
                            } else {
                                lastMergedCol = insertPos;
                                insertPos++;
                            }
                        }
                        hasChanged = true;
                    }
                }
            }
            return hasChanged;
        }

        private boolean moveRight() {
            boolean hasChanged = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertPos = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (insertPos == c) {
                            continue;
                        }
                        if (lastMergedCol == insertPos + 1 && board[r][lastMergedCol] == board[r][c]) {
                            board[r][lastMergedCol] *= 2;
                            score += board[r][lastMergedCol];
                            board[r][c] = 0;
                            lastMergedCol--;
                        } else {
                            board[r][insertPos] = board[r][c];
                            board[r][c] = 0;
                            if (lastMergedCol == insertPos + 1) {
                                insertPos--;
                            } else {
                                lastMergedCol = insertPos;
                                insertPos--;
                            }
                        }
                        hasChanged = true;
                    }
                }
            }
            return hasChanged;
        }

        private boolean hasEmptyCells() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            if (!hasEmptyCells()) {
                return;
            }
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            int k = rng.nextInt(emptyCount);
            emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyCount == k) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        emptyCount++;
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}