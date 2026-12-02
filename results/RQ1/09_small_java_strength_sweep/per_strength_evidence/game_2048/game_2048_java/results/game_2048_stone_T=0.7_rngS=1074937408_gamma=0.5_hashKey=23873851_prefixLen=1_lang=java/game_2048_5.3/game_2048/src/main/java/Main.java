import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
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
            if (containsZero()) {
                return false;
            }
            return !canMoveUp() && !canMoveDown() && !canMoveLeft() && !canMoveRight();
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveAndMergeRows(-1, 0);
                    break;
                case DOWN:
                    changed = moveAndMergeRows(1, 3);
                    break;
                case LEFT:
                    changed = moveAndMergeCols(-1, 0);
                    break;
                case RIGHT:
                    changed = moveAndMergeCols(1, 3);
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.spawnEnabled = enablePostMoveSpawn;
            this.score = 0;
        }

        private void spawnTile() {
            int emptyCellsCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCellsCount++;
                    }
                }
            }
            if (emptyCellsCount == 0) {
                return;
            }

            int index = rng.nextInt(emptyCellsCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;

            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean moveAndMergeRows(int step, int startIndex) {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedIndex = Integer.MIN_VALUE;
                for (int row = startIndex; row >= 0 && row < 4; row += step) {
                    if (board[row][col] != 0) {
                        int current = board[row][col];
                        for (int newRow = row + step; newRow >= 0 && newRow < 4; newRow += step) {
                            if (board[newRow][col] == 0) {
                                continue;
                            }
                            if (board[newRow][col] == current && newRow != lastMergedIndex) {
                                score += board[newRow][col] + board[row][col];
                                lastMergedIndex = newRow;
                                if (newRow == startIndex) {
                                    board[newRow][col] += board[row][col];
                                    board[row][col] = 0;
                                    row += -step; // Adjust for the next inner loop increment
                                } else {
                                    board[newRow - step][col] += board[row][col];
                                    board[row][col] = 0;
                                    row += -step; // Adjust for the next inner loop increment
                                }
                                changed = true;
                            } else {
                                if (newRow - step != row) {
                                    board[newRow - step][col] = board[row][col];
                                    board[row][col] = 0;
                                    row += -step; // Adjust for the next inner loop increment
                                }
                                lastMergedIndex = Integer.MIN_VALUE;
                                changed = true;
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveAndMergeCols(int step, int startIndex) {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedIndex = Integer.MIN_VALUE;
                for (int col = startIndex; col >= 0 && col < 4; col += step) {
                    if (board[row][col] != 0) {
                        int current = board[row][col];
                        for (int newCol = col + step; newCol >= 0 && newCol < 4; newCol += step) {
                            if (board[row][newCol] == 0) {
                                continue;
                            }
                            if (board[row][newCol] == current && newCol != lastMergedIndex) {
                                score += board[row][newCol] + board[row][col];
                                lastMergedIndex = newCol;
                                if (newCol == startIndex) {
                                    board[row][newCol] += board[row][col];
                                    board[row][col] = 0;
                                    col += -step; // Adjust for the next inner loop increment
                                } else {
                                    board[row][newCol - step] += board[row][col];
                                    board[row][col] = 0;
                                    col += -step; // Adjust for the next inner loop increment
                                }
                                changed = true;
                            } else {
                                if (newCol - step != col) {
                                    board[row][newCol - step] = board[row][col];
                                    board[row][col] = 0;
                                    col += -step; // Adjust for the next inner loop increment
                                }
                                lastMergedIndex = Integer.MIN_VALUE;
                                changed = true;
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean containsZero() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int col = 0; col < 4; col++) {
                for (int row = 0; row < 3; row++) {
                    if (board[row + 1][col] == 0 || board[row + 1][col] == board[row][col]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < 4; col++) {
                for (int row = 3; row > 0; row--) {
                    if (board[row - 1][col] == 0 || board[row - 1][col] == board[row][col]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 3; col++) {
                    if (board[row][col + 1] == 0 || board[row][col + 1] == board[row][col]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < 4; row++) {
                for (int col = 3; col > 0; col--) {
                    if (board[row][col - 1] == 0 || board[row][col - 1] == board[row][col]) {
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