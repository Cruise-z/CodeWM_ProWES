import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            return boardCopy;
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMergeWithNeighbor(i, j)) {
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            if (count == 0) {
                return;
            }
            int index = rng.nextInt(count);
            int current = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (current == index) {
                            board[i][j] = value;
                            return;
                        }
                        current++;
                    }
                }
            }
        }

        private boolean isAvailableCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMergeWithNeighbor(int row, int col) {
            if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, -1, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            if (lastMergedRow != targetRow) {
                                score += board[targetRow][col];
                                lastMergedRow = targetRow;
                            }
                            changed = true;
                        } else if (targetRow > -1 && board[targetRow][col] == board[row][col] && lastMergedRow != targetRow) {
                            board[targetRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow][col];
                            lastMergedRow = targetRow;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, 1, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            if (lastMergedRow != targetRow) {
                                score += board[targetRow][col];
                                lastMergedRow = targetRow;
                            }
                            changed = true;
                        } else if (targetRow > -1 && board[targetRow][col] == board[row][col] && lastMergedRow != targetRow) {
                            board[targetRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow][col];
                            lastMergedRow = targetRow;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetColumn(row, col, -1, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            if (lastMergedCol != targetCol) {
                                score += board[row][targetCol];
                                lastMergedCol = targetCol;
                            }
                            changed = true;
                        } else if (targetCol > -1 && board[row][targetCol] == board[row][col] && lastMergedCol != targetCol) {
                            board[row][targetCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol];
                            lastMergedCol = targetCol;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetColumn(row, col, 1, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            if (lastMergedCol != targetCol) {
                                score += board[row][targetCol];
                                lastMergedCol = targetCol;
                            }
                            changed = true;
                        } else if (targetCol > -1 && board[row][targetCol] == board[row][col] && lastMergedCol != targetCol) {
                            board[row][targetCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol];
                            lastMergedCol = targetCol;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRow(int row, int col, int step, int lastMergedRow) {
            for (int r = row + step; r >= 0 && r < BOARD_SIZE; r += step) {
                if (board[r][col] == 0) {
                    return r;
                } else if (board[r][col] == board[row][col] && r != lastMergedRow) {
                    return r;
                }
            }
            return -1;
        }

        private int findTargetColumn(int row, int col, int step, int lastMergedCol) {
            for (int c = col + step; c >= 0 && c < BOARD_SIZE; c += step) {
                if (board[row][c] == 0) {
                    return c;
                } else if (board[row][c] == board[row][col] && c != lastMergedCol) {
                    return c;
                }
            }
            return -1;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}