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
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, BOARD_SIZE);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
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
            return !canMove(Direction.UP) && !canMove(Direction.DOWN) && !canMove(Direction.LEFT) && !canMove(Direction.RIGHT);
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int current = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (current == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        current++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                int index = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (column[r] == column[r + 1]) {
                        column[r] += column[r + 1];
                        score += column[r];
                        column[r + 1] = 0;
                        changed = true;
                    }
                }
                for (int r = 0, w = 0; r < BOARD_SIZE; r++) {
                    if (column[r] != 0) {
                        if (board[w][c] != column[r]) {
                            board[w][c] = column[r];
                            changed = true;
                        } else if (w != r) {
                            changed = true;
                        }
                        w++;
                    }
                    if (w < BOARD_SIZE) {
                        board[w][c] = 0;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                int index = 0;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column[index++] = board[r][c];
                    }
                }
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (column[r] == column[r + 1]) {
                        column[r] += column[r + 1];
                        score += column[r];
                        column[r + 1] = 0;
                        changed = true;
                    }
                }
                for (int r = BOARD_SIZE - 1, w = BOARD_SIZE - 1; r >= 0; r--) {
                    if (column[r] != 0) {
                        if (board[w][c] != column[r]) {
                            board[w][c] = column[r];
                            changed = true;
                        } else if (w != r) {
                            changed = true;
                        }
                        w--;
                    }
                    if (w >= 0) {
                        board[w][c] = 0;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                int index = 0;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        row[index++] = board[r][c];
                    }
                }
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (row[c] == row[c + 1]) {
                        row[c] += row[c + 1];
                        score += row[c];
                        row[c + 1] = 0;
                        changed = true;
                    }
                }
                for (int c = 0, w = 0; c < BOARD_SIZE; c++) {
                    if (row[c] != 0) {
                        if (board[r][w] != row[c]) {
                            board[r][w] = row[c];
                            changed = true;
                        } else if (w != c) {
                            changed = true;
                        }
                        w++;
                    }
                    if (w < BOARD_SIZE) {
                        board[r][w] = 0;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                int index = 0;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row[index++] = board[r][c];
                    }
                }
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (row[c] == row[c + 1]) {
                        row[c] += row[c + 1];
                        score += row[c];
                        row[c + 1] = 0;
                        changed = true;
                    }
                }
                for (int c = BOARD_SIZE - 1, w = BOARD_SIZE - 1; c >= 0; c--) {
                    if (row[c] != 0) {
                        if (board[r][w] != row[c]) {
                            board[r][w] = row[c];
                            changed = true;
                        } else if (w != c) {
                            changed = true;
                        }
                        w--;
                    }
                    if (w >= 0) {
                        board[r][w] = 0;
                    }
                }
            }
            return changed;
        }

        private boolean hasEmptyCell() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
                default:
                    return false;
            }
        }

        private boolean canMoveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}