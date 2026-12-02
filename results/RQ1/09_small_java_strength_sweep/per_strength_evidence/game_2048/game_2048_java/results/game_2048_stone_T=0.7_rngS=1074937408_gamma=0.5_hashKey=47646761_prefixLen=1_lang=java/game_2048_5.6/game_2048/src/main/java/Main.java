import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long RANDOM_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng = new Random(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isFull() || canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case LEFT:
                    changed = moveRowLeft(false);
                    break;
                case RIGHT:
                    changed = moveRowRight();
                    break;
                case UP:
                    changed = moveColUp();
                    break;
                case DOWN:
                    changed = moveColDown();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(RANDOM_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    this.board[i][j] = board[i][j];
                }
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int fillCounter = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (spawnIndex == fillCounter) {
                            board[i][j] = spawnValue;
                        }
                        fillCounter++;
                    }
                }
            }
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 1; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j - 1] == 0 || board[i][j - 1] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j =BOARD_SIZE - 2; j >= 0; j--) {
                    if (board[i][j] != 0 && (board[i][j + 1] == 0 || board[i][j + 1] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i - 1][j] == 0 || board[i - 1][j] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i =BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i + 1][j] == 0 || board[i + 1][j] == board[i][j])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean moveRow(int[] row, boolean compressOnly) {
            int pos = 0;
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (row[i] != 0) {
                    if (compressOnly) {
                        if (row[pos] == 0) {
                            row[pos] = row[i];
                            row[i] = 0;
                            changed = true;
                        } else {
                            row[pos + 1] = row[i];
                            row[i] = 0;
                        }
                    } else {
                        if (row[pos] == 0) {
                            row[pos] = row[i];
                            row[i] = 0;
                        } else if (row[pos] == row[i]) {
                            row[pos] += row[i];
                            row[i] = 0;
                            score += row[pos];
                            changed = true;
                        } else {
                            row[pos + 1] = row[i];
                            row[i] = 0;
                        }
                    }
                    pos = Math.min(row[pos] == 0 ? pos : pos + 1, BOARD_SIZE - 1);
                }
            }
            return changed;
        }

        private boolean moveRowLeft(boolean compressOnly) {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                changed |= moveRow(board[i], compressOnly);
            }
            return changed;
        }

        private boolean moveRowRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] reverseRow = new int[BOARD_SIZE];
                for (int j = 0; j < BOARD_SIZE; j++) {
                    reverseRow[j] = board[i][BOARD_SIZE - 1 - j];
                }
                changed |= moveRow(reverseRow, false);
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[i][BOARD_SIZE - 1 - j] = reverseRow[j];
                }
            }
            return changed;
        }

        private boolean moveColUp() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] col = new int[BOARD_SIZE];
                for (int j = 0; j < BOARD_SIZE; j++) {
                    col[j] = board[j][i];
                }
                changed |= moveRow(col, false);
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[j][i] = col[j];
                }
            }
            return changed;
        }

        private boolean moveColDown() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int[] reverseCol = new int[BOARD_SIZE];
                for (int j = 0; j < BOARD_SIZE; j++) {
                    reverseCol[j] = board[BOARD_SIZE - 1 - j][i];
                }
                changed |= moveRow(reverseCol, false);
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[BOARD_SIZE - 1 - j][i] = reverseCol[j];
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}