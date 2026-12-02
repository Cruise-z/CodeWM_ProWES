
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
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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
                    if (canMergeWithNeighbor(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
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
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Determines the position and value of a new tile.
            int emptyCells = countEmptyCells();
            if (emptyCells == 0) {
                return;
            }
            int index = rng.nextInt(emptyCells);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            setRandomEmptyCell(value, index);
        }

        private int countEmptyCells() {
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private void setRandomEmptyCell(int value, int index) {
            int count = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (count == index) {
                            board[r][c] = value;
                            return;
                        }
                        count++;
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

        private boolean canMergeWithNeighbor(int r, int c) {
            return (r > 0 && board[r][c] == board[r - 1][c]) ||
                   (r < 3 && board[r][c] == board[r + 1][c]) ||
                   (c > 0 && board[r][c] == board[r][c - 1]) ||
                   (c < 3 && board[r][c] == board[r][c + 1]);
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        for (int tr = 0; tr < r; tr++) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                r--; // Move back since we shifted the current row up.
                                moved = true;
                                break;
                            } else if (board[tr][c] == board[r][c] && tr != lastMergedRow) {
                                board[tr][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[tr][c];
                                lastMergedRow = tr;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        for (int tr = 3; tr > r; tr--) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                r++; // Move back since we shifted the current row down.
                                moved = true;
                                break;
                            } else if (board[tr][c] == board[r][c] && tr != lastMergedRow) {
                                board[tr][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[tr][c];
                                lastMergedRow = tr;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        for (int tc = 0; tc < c; tc++) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                c--; // Move back since we shifted the current column left.
                                moved = true;
                                break;
                            } else if (board[r][tc] == board[r][c] && tc != lastMergedCol) {
                                board[r][tc] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][tc];
                                lastMergedCol = tc;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        for (int tc = 3; tc > c; tc--) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                c++; // Move back since we shifted the current column right.
                                moved = true;
                                break;
                            } else if (board[r][tc] == board[r][c] && tc != lastMergedCol) {
                                board[r][tc] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][tc];
                                lastMergedCol = tc;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}