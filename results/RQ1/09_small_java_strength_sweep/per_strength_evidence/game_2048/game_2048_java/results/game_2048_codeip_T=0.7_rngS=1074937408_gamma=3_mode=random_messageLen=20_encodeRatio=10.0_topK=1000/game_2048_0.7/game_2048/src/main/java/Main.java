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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i > 0 && board[i][j] == board[i - 1][j]) {
                        return false;
                    }
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j > 0 && board[i][j] == board[i][j - 1]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            // Deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int currentEmpty = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentEmpty == index) {
                            board[i][j] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 0;
                int lastValue = 0;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            lastValue = board[row][col];
                            board[lastRow][col] = lastValue;
                            if (lastRow != row) {
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            if (lastValue == board[row][col]) {
                                board[lastRow][col] += lastValue;
                                score += lastValue * 2;
                                board[row][col] = 0;
                                lastValue = 0;
                                changed = true;
                            } else {
                                lastRow++;
                                if (lastRow != row) {
                                    board[lastRow][col] = board[row][col];
                                    board[row][col] = 0;
                                    changed = true;
                                }
                                lastValue = board[lastRow][col];
                            }
                        }
                    }
                }
                for (int row = lastRow + 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        board[row][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 3;
                int lastValue = 0;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            lastValue = board[row][col];
                            board[lastRow][col] = lastValue;
                            if (lastRow != row) {
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            if (lastValue == board[row][col]) {
                                board[lastRow][col] += lastValue;
                                score += lastValue * 2;
                                board[row][col] = 0;
                                lastValue = 0;
                                changed = true;
                            } else {
                                lastRow--;
                                if (lastRow != row) {
                                    board[lastRow][col] = board[row][col];
                                    board[row][col] = 0;
                                    changed = true;
                                }
                                lastValue = board[lastRow][col];
                            }
                        }
                    }
                }
                for (int row = lastRow - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        board[row][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 0;
                int lastValue = 0;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            lastValue = board[row][col];
                            board[row][lastCol] = lastValue;
                            if (lastCol != col) {
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            if (lastValue == board[row][col]) {
                                board[row][lastCol] += lastValue;
                                score += lastValue * 2;
                                board[row][col] = 0;
                                lastValue = 0;
                                changed = true;
                            } else {
                                lastCol++;
                                if (lastCol != col) {
                                    board[row][lastCol] = board[row][col];
                                    board[row][col] = 0;
                                    changed = true;
                                }
                                lastValue = board[row][lastCol];
                            }
                        }
                    }
                }
                for (int col = lastCol + 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        board[row][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 3;
                int lastValue = 0;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            lastValue = board[row][col];
                            board[row][lastCol] = lastValue;
                            if (lastCol != col) {
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            if (lastValue == board[row][col]) {
                                board[row][lastCol] += lastValue;
                                score += lastValue * 2;
                                board[row][col] = 0;
                                lastValue = 0;
                                changed = true;
                            } else {
                                lastCol--;
                                if (lastCol != col) {
                                    board[row][lastCol] = board[row][col];
                                    board[row][col] = 0;
                                    changed = true;
                                }
                                lastValue = board[row][lastCol];
                            }
                        }
                    }
                }
                for (int col = lastCol - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        board[row][col] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean isFull() {
            // Checks if the board is full.
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}