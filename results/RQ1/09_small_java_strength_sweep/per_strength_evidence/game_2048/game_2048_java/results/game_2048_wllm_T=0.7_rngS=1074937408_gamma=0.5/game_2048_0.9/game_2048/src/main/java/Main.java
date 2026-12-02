import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately without reading input or exiting the JVM.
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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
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
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveLeft() && !canMoveRight() && !canMoveUp() && !canMoveDown();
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
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            if (count == 0) {
                return;
            }
            int index = rng.nextInt(count);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == 0) {
                            board[r][c] = value;
                            return;
                        }
                        index--;
                    }
                }
            }
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                changed |= slideRowLeft(board[i]);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                changed |= slideRowRight(board[i]);
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = new int[4];
                for (int i = 0; i < 4; i++) {
                    column[i] = board[i][j];
                }
                if (slideRowLeft(column)) {
                    for (int i = 0; i < 4; i++) {
                        board[i][j] = column[i];
                    }
                    changed = true;
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = new int[4];
                for (int i = 0; i < 4; i++) {
                    column[i] = board[i][j];
                }
                if (slideRowRight(column)) {
                    for (int i = 0; i < 4; i++) {
                        board[i][j] = column[i];
                    }
                    changed = true;
                }
            }
            return changed;
        }

        private boolean slideRowLeft(int[] row) {
            int lastMergedIndex = -1;
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                if (row[i] != 0) {
                    int j = findNextNonZero(row, i + 1);
                    if (j < 4) {
                        if (row[i] == row[j] && lastMergedIndex != i) {
                            row[i] += row[j];
                            score += row[i];
                            row[j] = 0;
                            lastMergedIndex = i;
                            changed = true;
                        } else if (i != j) {
                            row[i + 1] = row[i];
                            row[i] = 0;
                            changed = true;
                        }
                    } else if (i != j - 1) {
                        row[0] = row[i];
                        row[i] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private boolean slideRowRight(int[] row) {
            int lastMergedIndex = -1;
            boolean changed = false;
            for (int i = 3; i >= 0; i--) {
                if (row[i] != 0) {
                    int j = findPrevNonZero(row, i - 1);
                    if (j >= 0) {
                        if (row[i] == row[j] && lastMergedIndex != i) {
                            row[i] += row[j];
                            score += row[i];
                            row[j] = 0;
                            lastMergedIndex = i;
                            changed = true;
                        } else if (i != j) {
                            row[i - 1] = row[i];
                            row[i] = 0;
                            changed = true;
                        }
                    } else if (i != j + 1) {
                        row[3] = row[i];
                        row[i] = 0;
                        changed = true;
                    }
                }
            }
            return changed;
        }

        private int findNextNonZero(int[] row, int startIndex) {
            for (int i = startIndex; i < 4; i++) {
                if (row[i] != 0) {
                    return i;
                }
            }
            return 4; // Beyond array bounds
        }

        private int findPrevNonZero(int[] row, int startIndex) {
            for (int i = startIndex; i >= 0; i--) {
                if (row[i] != 0) {
                    return i;
                }
            }
            return -1; // Beyond array bounds
        }

        private boolean canMoveLeft() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0 || board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int i = 0; i < 4; i++) {
                for (int j = 3; j > 0; j--) {
                    if (board[i][j] == 0 || board[i][j] == board[i][j - 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int j = 0; j < 4; j++) {
                for (int i = 0; i < 3; i++) {
                    if (board[i][j] == 0 || board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int j = 0; j < 4; j++) {
                for (int i = 3; i > 0; i--) {
                    if (board[i][j] == 0 || board[i][j] == board[i - 1][j]) {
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