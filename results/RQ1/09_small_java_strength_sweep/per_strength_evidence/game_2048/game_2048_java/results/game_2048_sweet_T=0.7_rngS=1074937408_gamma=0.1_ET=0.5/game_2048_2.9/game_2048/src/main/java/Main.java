
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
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
            // Returns a defensive deep copy of the 4x4 board
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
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
            // Returns true when no moves are possible
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules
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
            // Resets to initial deterministic state
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile using the deterministic spawn algorithm
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        for (int tr = 0; tr < r; tr++) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                r--; // Re-check the current row after shifting
                                break;
                            } else if (board[tr][c] == board[r][c] && lastMergedRow != tr) {
                                board[tr][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[tr][c];
                                changed = true;
                                lastMergedRow = tr;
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
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        for (int tr = 3; tr > r; tr--) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                r++; // Re-check the current row after shifting
                                break;
                            } else if (board[tr][c] == board[r][c] && lastMergedRow != tr) {
                                board[tr][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[tr][c];
                                changed = true;
                                lastMergedRow = tr;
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
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        for (int tc = 0; tc < c; tc++) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                c--; // Re-check the current column after shifting
                                break;
                            } else if (board[r][tc] == board[r][c] && lastMergedCol != tc) {
                                board[r][tc] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][tc];
                                changed = true;
                                lastMergedCol = tc;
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
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        for (int tc = 3; tc > c; tc--) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                c++; // Re-check the current column after shifting
                                break;
                            } else if (board[r][tc] == board[r][c] && lastMergedCol != tc) {
                                board[r][tc] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][tc];
                                changed = true;
                                lastMergedCol = tc;
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMove() {
            // Checks if any move is possible
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                    if (r > 0 && board[r][c] == board[r - 1][c]) {
                        return true;
                    }
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                    if (c > 0 && board[r][c] == board[r][c - 1]) {
                        return true;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}