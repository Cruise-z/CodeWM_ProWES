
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

        private int countEmptyCells() {
            // Counts the number of empty cells on the board.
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

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int emptyRow = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] == 0) {
                        if (emptyRow == -1) {
                            emptyRow = r;
                        }
                    } else {
                        if (emptyRow != -1) {
                            board[emptyRow][c] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            r = emptyRow++;
                        }
                        if (lastMergedRow == r - 1 && board[r][c] == board[lastMergedRow][c]) {
                            board[lastMergedRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastMergedRow][c];
                            moved = true;
                            lastMergedRow = -1;
                        } else {
                            lastMergedRow = r;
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
                int emptyRow = -1;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] == 0) {
                        if (emptyRow == -1) {
                            emptyRow = r;
                        }
                    } else {
                        if (emptyRow != -1) {
                            board[emptyRow][c] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            r = emptyRow--;
                        }
                        if (lastMergedRow == r + 1 && board[r][c] == board[lastMergedRow][c]) {
                            board[lastMergedRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastMergedRow][c];
                            moved = true;
                            lastMergedRow = -1;
                        } else {
                            lastMergedRow = r;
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
                int emptyCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyCol == -1) {
                            emptyCol = c;
                        }
                    } else {
                        if (emptyCol != -1) {
                            board[r][emptyCol] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            c = emptyCol++;
                        }
                        if (lastMergedCol == c - 1 && board[r][c] == board[r][lastMergedCol]) {
                            board[r][lastMergedCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastMergedCol];
                            moved = true;
                            lastMergedCol = -1;
                        } else {
                            lastMergedCol = c;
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
                int emptyCol = -1;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] == 0) {
                        if (emptyCol == -1) {
                            emptyCol = c;
                        }
                    } else {
                        if (emptyCol != -1) {
                            board[r][emptyCol] = board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            c = emptyCol--;
                        }
                        if (lastMergedCol == c + 1 && board[r][c] == board[r][lastMergedCol]) {
                            board[r][lastMergedCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastMergedCol];
                            moved = true;
                            lastMergedCol = -1;
                        } else {
                            lastMergedCol = c;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean isBoardFull() {
            // Checks if the board is full of non-zero tiles.
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithNeighbor(int row, int col) {
            // Checks if a tile can merge with any of its neighbors.
            int[][] directions = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}};
            for (int[] dir : directions) {
                int newRow = row + dir[0];
                int newCol = col + dir[1];
                if (isValidPosition(newRow, newCol) && board[row][col] == board[newRow][newCol]) {
                    return true;
                }
            }
            return false;
        }

        private boolean isValidPosition(int row, int col) {
            // Checks if the position is within the board boundaries.
            return row >= 0 && row < 4 && col >= 0 && col < 4;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}