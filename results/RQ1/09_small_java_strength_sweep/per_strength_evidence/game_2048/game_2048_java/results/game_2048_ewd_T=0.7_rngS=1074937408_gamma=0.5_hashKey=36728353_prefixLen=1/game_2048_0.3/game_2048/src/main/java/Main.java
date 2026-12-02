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
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible.
            if (hasEmptyCell()) {
                return false;
            }
            return !canMoveInAnyDirection();
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInAnyDirection() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if ((i > 0 && board[i][j] == board[i - 1][j]) ||
                        (i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j > 0 && board[i][j] == board[i][j - 1]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTile() {
            if (!hasEmptyCell()) {
                return;
            }
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int index = rng.nextInt(countEmptyCells());
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0 && --index < 0) {
                        board[i][j] = value;
                        return;
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (board[row - 1][col] == 0) {
                            board[row - 1][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                            row--; // Stay in the same row to check for further merges
                        } else if (board[row - 1][col] == board[row][col] && lastMergedRow != row - 1) {
                            board[row - 1][col] *= 2;
                            score += board[row - 1][col];
                            board[row][col] = 0;
                            lastMergedRow = row - 1;
                            changed = true;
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
                        if (board[row + 1][col] == 0) {
                            board[row + 1][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                            row++; // Stay in the same row to check for further merges
                        } else if (board[row + 1][col] == board[row][col] && lastMergedRow != row + 1) {
                            board[row + 1][col] *= 2;
                            score += board[row + 1][col];
                            board[row][col] = 0;
                            lastMergedRow = row + 1;
                            changed = true;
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
                        if (board[row][col - 1] == 0) {
                            board[row][col - 1] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                            col--; // Stay in the same column to check for further merges
                        } else if (board[row][col - 1] == board[row][col] && lastMergedCol != col - 1) {
                            board[row][col - 1] *= 2;
                            score += board[row][col - 1];
                            board[row][col] = 0;
                            lastMergedCol = col - 1;
                            changed = true;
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
                        if (board[row][col + 1] == 0) {
                            board[row][col + 1] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                            col++; // Stay in the same column to check for further merges
                        } else if (board[row][col + 1] == board[row][col] && lastMergedCol != col + 1) {
                            board[row][col + 1] *= 2;
                            score += board[row][col + 1];
                            board[row][col] = 0;
                            lastMergedCol = col + 1;
                            changed = true;
                        }
                    }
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