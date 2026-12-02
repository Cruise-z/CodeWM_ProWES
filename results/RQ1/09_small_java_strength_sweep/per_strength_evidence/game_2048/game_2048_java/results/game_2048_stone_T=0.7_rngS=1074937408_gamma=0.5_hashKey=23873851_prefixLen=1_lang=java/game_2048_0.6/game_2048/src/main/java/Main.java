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
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCell()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int current = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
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

        private boolean hasEmptyCell() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int value = board[row][col];
                        board[row][col] = 0;
                        int targetRow = findTargetRowUp(col, row, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += value;
                            if (targetRow != row - 1) {
                                lastMergedRow = targetRow;
                            }
                            score += board[targetRow][col];
                            changed = true;
                        } else {
                            board[targetRow][col] = value;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int value = board[row][col];
                        board[row][col] = 0;
                        int targetRow = findTargetRowDown(col, row, lastMergedRow);
                        if (targetRow != row) {
                            board[targetRow][col] += value;
                            if (targetRow != row + 1) {
                                lastMergedRow = targetRow;
                            }
                            score += board[targetRow][col];
                            changed = true;
                        } else {
                            board[targetRow][col] = value;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int value = board[row][col];
                        board[row][col] = 0;
                        int targetCol = findTargetColLeft(row, col, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += value;
                            if (targetCol != col - 1) {
                                lastMergedCol = targetCol;
                            }
                            score += board[row][targetCol];
                            changed = true;
                        } else {
                            board[row][targetCol] = value;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int value = board[row][col];
                        board[row][col] = 0;
                        int targetCol = findTargetColRight(row, col, lastMergedCol);
                        if (targetCol != col) {
                            board[row][targetCol] += value;
                            if (targetCol != col + 1) {
                                lastMergedCol = targetCol;
                            }
                            score += board[row][targetCol];
                            changed = true;
                        } else {
                            board[row][targetCol] = value;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRowUp(int col, int startRow, int lastMergedRow) {
            for (int row = startRow - 1; row >= 0; row--) {
                if (board[row][col] == 0) {
                    continue;
                }
                if (board[row][col] == board[startRow][col] && row != lastMergedRow) {
                    return row;
                }
                break;
            }
            return startRow - 1;
        }

        private int findTargetRowDown(int col, int startRow, int lastMergedRow) {
            for (int row = startRow + 1; row < 4; row++) {
                if (board[row][col] == 0) {
                    continue;
                }
                if (board[row][col] == board[startRow][col] && row != lastMergedRow) {
                    return row;
                }
                break;
            }
            return startRow + 1;
        }

        private int findTargetColLeft(int row, int startCol, int lastMergedCol) {
            for (int col = startCol - 1; col >= 0; col--) {
                if (board[row][col] == 0) {
                    continue;
                }
                if (board[row][col] == board[row][startCol] && col != lastMergedCol) {
                    return col;
                }
                break;
            }
            return startCol - 1;
        }

        private int findTargetColRight(int row, int startCol, int lastMergedCol) {
            for (int col = startCol + 1; col < 4; col++) {
                if (board[row][col] == 0) {
                    continue;
                }
                if (board[row][col] == board[row][startCol] && col != lastMergedCol) {
                    return col;
                }
                break;
            }
            return startCol + 1;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}