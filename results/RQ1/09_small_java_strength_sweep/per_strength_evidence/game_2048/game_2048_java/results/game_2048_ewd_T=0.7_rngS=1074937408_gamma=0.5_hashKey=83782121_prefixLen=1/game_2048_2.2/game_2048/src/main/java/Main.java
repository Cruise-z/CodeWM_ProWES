import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            if (isAvailableCell()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            if (!isAvailableCell()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(countEmptyCells());
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 && --index < 0) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(c, r, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            changed = true;
                            if (targetRow == lastMergedRow - 1) {
                                lastMergedRow--;
                            } else {
                                lastMergedRow = targetRow;
                            }
                        } else if (targetRow != -1) {
                            changed = true;
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(c, r, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            changed = true;
                            if (targetRow == lastMergedRow + 1) {
                                lastMergedRow++;
                            } else {
                                lastMergedRow = targetRow;
                            }
                        } else if (targetRow != -1) {
                            changed = true;
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            changed = true;
                            if (targetCol == lastMergedCol - 1) {
                                lastMergedCol--;
                            } else {
                                lastMergedCol = targetCol;
                            }
                        } else if (targetCol != -1) {
                            changed = true;
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            changed = true;
                            if (targetCol == lastMergedCol + 1) {
                                lastMergedCol++;
                            } else {
                                lastMergedCol = targetCol;
                            }
                        } else if (targetCol != -1) {
                            changed = true;
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int col, int startRow, int lastMergedRow) {
            for (int r = startRow - 1; r >= 0; r--) {
                if (board[r][col] == board[startRow][col]) {
                    if (r == lastMergedRow) {
                        return -1; // Can't merge again in the same turn
                    } else {
                        return r;
                    }
                } else if (board[r][col] == 0) {
                    continue;
                } else {
                    return r + 1; // Found a non-zero cell that blocks the way
                }
            }
            return 0; // No obstacles, move to the top
        }

        private int findTargetRowDown(int col, int startRow, int lastMergedRow) {
            for (int r = startRow + 1; r < BOARD_SIZE; r++) {
                if (board[r][col] == board[startRow][col]) {
                    if (r == lastMergedRow) {
                        return -1; // Can't merge again in the same turn
                    } else {
                        return r;
                    }
                } else if (board[r][col] == 0) {
                    continue;
                } else {
                    return r - 1; // Found a non-zero cell that blocks the way
                }
            }
            return BOARD_SIZE - 1; // No obstacles, move to the bottom
        }

        private int findTargetColLeft(int row, int startCol, int lastMergedCol) {
            for (int c = startCol - 1; c >= 0; c--) {
                if (board[row][c] == board[row][startCol]) {
                    if (c == lastMergedCol) {
                        return -1; // Can't merge again in the same turn
                    } else {
                        return c;
                    }
                } else if (board[row][c] == 0) {
                    continue;
                } else {
                    return c + 1; // Found a non-zero cell that blocks the way
                }
            }
            return 0; // No obstacles, move to the leftmost side
        }

        private int findTargetColRight(int row, int startCol, int lastMergedCol) {
            for (int c = startCol + 1; c < BOARD_SIZE; c++) {
                if (board[row][c] == board[row][startCol]) {
                    if (c == lastMergedCol) {
                        return -1; // Can't merge again in the same turn
                    } else {
                        return c;
                    }
                } else if (board[row][c] == 0) {
                    continue;
                } else {
                    return c - 1; // Found a non-zero cell that blocks the way
                }
            }
            return BOARD_SIZE - 1; // No obstacles, move to the rightmost side
        }

        private boolean isAvailableCell() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private int countEmptyCells() {
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}