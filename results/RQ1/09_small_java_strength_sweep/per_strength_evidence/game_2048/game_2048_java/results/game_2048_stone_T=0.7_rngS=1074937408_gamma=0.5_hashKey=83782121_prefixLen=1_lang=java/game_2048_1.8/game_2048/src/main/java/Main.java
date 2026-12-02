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
            if (hasEmptyCell()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                    if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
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
            this.rng.setSeed(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int currentEmpty = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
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
                int newRow = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (column[i] != 0) {
                        if (newRow > 0 && column[newRow - 1] == column[i]) {
                            board[newRow - 1][c] *= 2;
                            score += board[newRow - 1][c];
                            changed = true;
                        } else {
                            board[newRow][c] = column[i];
                            if (newRow != i) {
                                changed = true;
                            }
                            newRow++;
                        }
                    }
                }
                while (newRow < BOARD_SIZE) {
                    board[newRow][c] = 0;
                    newRow++;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                int index = BOARD_SIZE - 1;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        column[index--] = board[r][c];
                    }
                }
                int newRow = BOARD_SIZE - 1;
                for (int i = BOARD_SIZE - 1; i >= 0; i--) {
                    if (column[i] != 0) {
                        if (newRow < BOARD_SIZE - 1 && column[newRow + 1] == column[i]) {
                            board[newRow + 1][c] *= 2;
                            score += board[newRow + 1][c];
                            changed = true;
                        } else {
                            board[newRow][c] = column[i];
                            if (newRow != i) {
                                changed = true;
                            }
                            newRow--;
                        }
                    }
                }
                while (newRow >= 0) {
                    board[newRow][c] = 0;
                    newRow--;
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
                int newCol = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    if (row[i] != 0) {
                        if (newCol > 0 && row[newCol - 1] == row[i]) {
                            board[r][newCol - 1] *= 2;
                            score += board[r][newCol - 1];
                            changed = true;
                        } else {
                            board[r][newCol] = row[i];
                            if (newCol != i) {
                                changed = true;
                            }
                            newCol++;
                        }
                    }
                }
                while (newCol < BOARD_SIZE) {
                    board[r][newCol] = 0;
                    newCol++;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                int index = BOARD_SIZE - 1;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        row[index--] = board[r][c];
                    }
                }
                int newCol = BOARD_SIZE - 1;
                for (int i = BOARD_SIZE - 1; i >= 0; i--) {
                    if (row[i] != 0) {
                        if (newCol < BOARD_SIZE - 1 && row[newCol + 1] == row[i]) {
                            board[r][newCol + 1] *= 2;
                            score += board[r][newCol + 1];
                            changed = true;
                        } else {
                            board[r][newCol] = row[i];
                            if (newCol != i) {
                                changed = true;
                            }
                            newCol--;
                        }
                    }
                }
                while (newCol >= 0) {
                    board[r][newCol] = 0;
                    newCol--;
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}