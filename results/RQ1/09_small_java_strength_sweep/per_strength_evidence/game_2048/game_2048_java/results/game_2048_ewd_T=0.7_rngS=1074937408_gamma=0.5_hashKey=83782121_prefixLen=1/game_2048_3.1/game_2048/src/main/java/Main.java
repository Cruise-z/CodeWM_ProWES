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
            if (containsZero() || canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
                return false;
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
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
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int index = rng.nextInt(emptyCells.length);
                int row = emptyCells[index] / BOARD_SIZE;
                int col = emptyCells[index] % BOARD_SIZE;
                board[row][col] = value;
            }
        }

        private int[] getEmptyCells() {
            List<Integer> emptyCellsList = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsList.add(i * BOARD_SIZE + j);
                    }
                }
            }
            return emptyCellsList.stream().mapToInt(Integer::intValue).toArray();
        }

        private boolean containsZero() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 1; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j] == board[i][j - 1] || board[i][j - 1] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = BOARD_SIZE - 2; j >= 0; j--) {
                    if (board[i][j] != 0 && (board[i][j] == board[i][j + 1] || board[i][j + 1] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int i = 1; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j] == board[i - 1][j] || board[i - 1][j] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int i = BOARD_SIZE - 2; i >= 0; i--) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != 0 && (board[i][j] == board[i + 1][j] || board[i + 1][j] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    for (int k = j + 1; k < BOARD_SIZE; k++) {
                        if (board[k][i] != 0) {
                            if (board[j][i] == 0) {
                                board[j][i] = board[k][i];
                                board[k][i] = 0;
                                changed = true;
                                j--;
                            } else if (board[j][i] == board[k][i]) {
                                board[j][i] *= 2;
                                board[k][i] = 0;
                                score += board[j][i];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = BOARD_SIZE - 1; j > 0; j--) {
                    for (int k = j - 1; k >= 0; k--) {
                        if (board[k][i] != 0) {
                            if (board[j][i] == 0) {
                                board[j][i] = board[k][i];
                                board[k][i] = 0;
                                changed = true;
                                j++;
                            } else if (board[j][i] == board[k][i]) {
                                board[j][i] *= 2;
                                board[k][i] = 0;
                                score += board[j][i];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    for (int k = j + 1; k < BOARD_SIZE; k++) {
                        if (board[i][k] != 0) {
                            if (board[i][j] == 0) {
                                board[i][j] = board[i][k];
                                board[i][k] = 0;
                                changed = true;
                                j--;
                            } else if (board[i][j] == board[i][k]) {
                                board[i][j] *= 2;
                                board[i][k] = 0;
                                score += board[i][j];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = BOARD_SIZE - 1; j > 0; j--) {
                    for (int k = j - 1; k >= 0; k--) {
                        if (board[i][k] != 0) {
                            if (board[i][j] == 0) {
                                board[i][j] = board[i][k];
                                board[i][k] = 0;
                                changed = true;
                                j++;
                            } else if (board[i][j] == board[i][k]) {
                                board[i][j] *= 2;
                                board[i][k] = 0;
                                score += board[i][j];
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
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