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
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMerge(r, c)) {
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
                spawnTile();
            }
            return changed;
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
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            int currentValue = board[r][c];
            if (currentValue == 0) {
                return false;
            }
            if (r > 0 && board[r - 1][c] == currentValue) {
                return true;
            }
            if (r < 3 && board[r + 1][c] == currentValue) {
                return true;
            }
            if (c > 0 && board[r][c - 1] == currentValue) {
                return true;
            }
            if (c < 3 && board[r][c + 1] == currentValue) {
                return true;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        int targetRow = r;
                        for (int tr = 0; tr < r; tr++) {
                            if (board[tr][c] == 0) {
                                targetRow = tr;
                            } else if (board[tr][c] == currentValue && lastMergedRow != tr) {
                                targetRow = tr;
                                lastMergedRow = tr;
                                break;
                            }
                        }
                        if (targetRow != r) {
                            board[targetRow][c] += currentValue;
                            score += board[targetRow][c];
                            changed = true;
                        } else {
                            board[r][c] = currentValue;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        int targetRow = r;
                        for (int tr = 3; tr > r; tr--) {
                            if (board[tr][c] == 0) {
                                targetRow = tr;
                            } else if (board[tr][c] == currentValue && lastMergedRow != tr) {
                                targetRow = tr;
                                lastMergedRow = tr;
                                break;
                            }
                        }
                        if (targetRow != r) {
                            board[targetRow][c] += currentValue;
                            score += board[targetRow][c];
                            changed = true;
                        } else {
                            board[r][c] = currentValue;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        int targetCol = c;
                        for (int tc = 0; tc < c; tc++) {
                            if (board[r][tc] == 0) {
                                targetCol = tc;
                            } else if (board[r][tc] == currentValue && lastMergedCol != tc) {
                                targetCol = tc;
                                lastMergedCol = tc;
                                break;
                            }
                        }
                        if (targetCol != c) {
                            board[r][targetCol] += currentValue;
                            score += board[r][targetCol];
                            changed = true;
                        } else {
                            board[r][c] = currentValue;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int currentValue = board[r][c];
                        board[r][c] = 0;
                        int targetCol = c;
                        for (int tc = 3; tc > c; tc--) {
                            if (board[r][tc] == 0) {
                                targetCol = tc;
                            } else if (board[r][tc] == currentValue && lastMergedCol != tc) {
                                targetCol = tc;
                                lastMergedCol = tc;
                                break;
                            }
                        }
                        if (targetCol != c) {
                            board[r][targetCol] += currentValue;
                            score += board[r][targetCol];
                            changed = true;
                        } else {
                            board[r][c] = currentValue;
                        }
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