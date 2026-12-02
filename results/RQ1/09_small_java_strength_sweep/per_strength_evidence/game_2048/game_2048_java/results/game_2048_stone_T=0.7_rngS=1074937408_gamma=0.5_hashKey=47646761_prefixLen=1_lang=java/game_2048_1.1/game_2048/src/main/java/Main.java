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
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (canMoveLeft() || canMoveRight() || canMoveUp() || canMoveDown()) {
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
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state.
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4.");
            }
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn a new tile using the deterministic spawn algorithm.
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
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int currentIndex = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentIndex++;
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
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = 0;
                }
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (column[r] == column[r + 1] && column[r] != 0) {
                        column[r] *= 2;
                        score += column[r];
                        column[r + 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (column[r] != 0) {
                        board[index++][c] = column[r];
                        if (index != r + 1) {
                            changed = true;
                        }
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
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = 0;
                }
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    if (column[r] == column[r - 1] && column[r] != 0) {
                        column[r] *= 2;
                        score += column[r];
                        column[r - 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (column[r] != 0) {
                        board[BOARD_SIZE - 1 - index][c] = column[r];
                        if (index != BOARD_SIZE - 1 - r) {
                            changed = true;
                        }
                        index++;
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
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = 0;
                }
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (row[c] == row[c + 1] && row[c] != 0) {
                        row[c] *= 2;
                        score += row[c];
                        row[c + 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (row[c] != 0) {
                        board[r][index++] = row[c];
                        if (index != c + 1) {
                            changed = true;
                        }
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
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][c] = 0;
                }
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    if (row[c] == row[c - 1] && row[c] != 0) {
                        row[c] *= 2;
                        score += row[c];
                        row[c - 1] = 0;
                        changed = true;
                    }
                }
                index = 0;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (row[c] != 0) {
                        board[r][BOARD_SIZE - 1 - index] = row[c];
                        if (index != BOARD_SIZE - 1 - c) {
                            changed = true;
                        }
                        index++;
                    }
                }
            }
            return changed;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c - 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == 0 || board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    if (board[r][c] == 0 || board[r][c] == board[r - 1][c]) {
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