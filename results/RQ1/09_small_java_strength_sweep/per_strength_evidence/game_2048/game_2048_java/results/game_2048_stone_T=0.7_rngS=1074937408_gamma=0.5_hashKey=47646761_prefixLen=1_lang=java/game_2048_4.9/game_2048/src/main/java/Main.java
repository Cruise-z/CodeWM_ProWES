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
                    changed = moveRowLeft();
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
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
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
            int counter = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0 && counter++ == spawnIndex) {
                        board[i][j] = spawnValue;
                        return;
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
                for (int j = BOARD_SIZE - 2; j >= 0; j--) {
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
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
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

        private boolean moveRowLeft() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZero = -1;
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0) {
                        if (lastNonZero == -1) {
                            lastNonZero = j;
                        } else if (board[i][lastNonZero] == board[i][j]) {
                            board[i][lastNonZero] *= 2;
                            score += board[i][lastNonZero];
                            board[i][j] = 0;
                            j++;  // skip next
                            lastNonZero = -1;
                        } else {
                            lastNonZero++;
                            if (lastNonZero != j) {
                                board[i][lastNonZero] = board[i][j];
                                board[i][j] = 0;
                                changed = true;
                                lastNonZero = -1;
                                j--;  // retry current
                            }
                        }
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveRowRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZero = -1;
                for (int j = BOARD_SIZE - 1; j >= 0; j--) {
                    if (board[i][j] != 0) {
                        if (lastNonZero == -1) {
                            lastNonZero = j;
                        } else if (board[i][lastNonZero] == board[i][j]) {
                            board[i][lastNonZero] *= 2;
                            score += board[i][lastNonZero];
                            board[i][j] = 0;
                            j--;  // skip next
                            lastNonZero = -1;
                        } else {
                            lastNonZero--;
                            if (lastNonZero != j) {
                                board[i][lastNonZero] = board[i][j];
                                board[i][j] = 0;
                                changed = true;
                                lastNonZero = -1;
                                j++;  // retry current
                            }
                        }
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveColUp() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZero = -1;
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[j][i] != 0) {
                        if (lastNonZero == -1) {
                            lastNonZero = j;
                        } else if (board[lastNonZero][i] == board[j][i]) {
                            board[lastNonZero][i] *= 2;
                            score += board[lastNonZero][i];
                            board[j][i] = 0;
                            j++;  // skip next
                            lastNonZero = -1;
                        } else {
                            lastNonZero++;
                            if (lastNonZero != j) {
                                board[lastNonZero][i] = board[j][i];
                                board[j][i] = 0;
                                changed = true;
                                lastNonZero = -1;
                                j--;  // retry current
                            }
                        }
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveColDown() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                int lastNonZero = -1;
                for (int j = BOARD_SIZE - 1; j >= 0; j--) {
                    if (board[j][i] != 0) {
                        if (lastNonZero == -1) {
                            lastNonZero = j;
                        } else if (board[lastNonZero][i] == board[j][i]) {
                            board[lastNonZero][i] *= 2;
                            score += board[lastNonZero][i];
                            board[j][i] = 0;
                            j--;  // skip next
                            lastNonZero = -1;
                        } else {
                            lastNonZero--;
                            if (lastNonZero != j) {
                                board[lastNonZero][i] = board[j][i];
                                board[j][i] = 0;
                                changed = true;
                                lastNonZero = -1;
                                j++;  // retry current
                            }
                        }
                        changed = true;
                    }
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}