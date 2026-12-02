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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (canMerge(r, c)) {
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
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCells);
            int current = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (current == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        current++;
                    }
                }
            }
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

        private boolean canMerge(int r, int c) {
            if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                return true;
            }
            if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                return true;
            }
            return false;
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
                for (int i = 0; i < index - 1; i++) {
                    if (column[i] == column[i + 1]) {
                        column[i] += column[i + 1];
                        score += column[i];
                        for (int j = i + 1; j < index - 1; j++) {
                            column[j] = column[j + 1];
                        }
                        index--;
                        changed = true;
                    }
                }
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = r < index ? column[r] : 0;
                    if (board[r][c] != board[r][c]) {
                        changed = true;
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
                for (int i = 0; i < index - 1; i++) {
                    if (column[i] == column[i + 1]) {
                        column[i] += column[i + 1];
                        score += column[i];
                        for (int j = i + 1; j < index - 1; j++) {
                            column[j] = column[j + 1];
                        }
                        index--;
                        changed = true;
                    }
                }
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[BOARD_SIZE - 1 - r][c] = r < index ? column[r] : 0;
                    if (board[BOARD_SIZE - 1 - r][c] != board[BOARD_SIZE - 1 - r][c]) {
                        changed = true;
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
                for (int i = 0; i < index - 1; i++) {
                    if (row[i] == row[i + 1]) {
                        row[i] += row[i + 1];
                        score += row[i];
                        for (int j = i + 1; j < index - 1; j++) {
                            row[j] = row[j + 1];
                        }
                        index--;
                        changed = true;
                    }
                }
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = c < index ? row[c] : 0;
                    if (board[r][c] != board[r][c]) {
                        changed = true;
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
                for (int i = 0; i < index - 1; i++) {
                    if (row[i] == row[i + 1]) {
                        row[i] += row[i + 1];
                        score += row[i];
                        for (int j = i + 1; j < index - 1; j++) {
                            row[j] = row[j + 1];
                        }
                        index--;
                        changed = true;
                    }
                }
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][BOARD_SIZE - 1 - c] = c < index ? row[c] : 0;
                    if (board[r][BOARD_SIZE - 1 - c] != board[r][BOARD_SIZE - 1 - c]) {
                        changed = true;
                    }
                }
            }
            return changed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}