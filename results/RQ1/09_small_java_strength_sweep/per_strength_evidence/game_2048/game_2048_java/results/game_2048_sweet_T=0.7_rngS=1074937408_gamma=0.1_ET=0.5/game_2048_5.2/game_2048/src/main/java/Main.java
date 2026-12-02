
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
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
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
            // Returns true when no moves are possible
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean changed = false;
            int[][] originalBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, originalBoard[i], 0, 4);
            }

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

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (originalBoard[r][c] != board[r][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            // Spawns a tile at a random empty position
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
            int emptyIndex = rng.nextInt(emptyCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyIndex == 0) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        emptyIndex--;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        boolean merged = false;
                        if (r > 0 && board[r - 1][c] == board[r][c]) {
                            board[r - 1][c] *= 2;
                            score += board[r - 1][c];
                            board[r][c] = 0;
                            if (mergePosition == r - 1) {
                                board[mergePosition][c] = 0;
                                if (r > 1) {
                                    board[r - 1][c] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                            mergePosition = r - 1;
                            merged = true;
                        } else if (r > 0 && board[r - 1][c] == 0) {
                            board[r - 1][c] = board[r][c];
                            board[r][c] = 0;
                        }
                        moved |= merged;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                compressColumn(c);
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        boolean merged = false;
                        if (r < 3 && board[r + 1][c] == board[r][c]) {
                            board[r + 1][c] *= 2;
                            score += board[r + 1][c];
                            board[r][c] = 0;
                            if (mergePosition == r + 1) {
                                board[mergePosition][c] = 0;
                                if (r < 2) {
                                    board[r + 1][c] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                            mergePosition = r + 1;
                            merged = true;
                        } else if (r < 3 && board[r + 1][c] == 0) {
                            board[r + 1][c] = board[r][c];
                            board[r][c] = 0;
                        }
                        moved |= merged;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                compressColumnReversed(c);
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        boolean merged = false;
                        if (c > 0 && board[r][c - 1] == board[r][c]) {
                            board[r][c - 1] *= 2;
                            score += board[r][c - 1];
                            board[r][c] = 0;
                            if (mergePosition == c - 1) {
                                board[r][mergePosition] = 0;
                                if (c > 1) {
                                    board[r][c - 1] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                            mergePosition = c - 1;
                            merged = true;
                        } else if (c > 0 && board[r][c - 1] == 0) {
                            board[r][c - 1] = board[r][c];
                            board[r][c] = 0;
                        }
                        moved |= merged;
                    }
                }
            }
            for (int r = 0; r < 4; r++) {
                compressRow(r);
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        boolean merged = false;
                        if (c < 3 && board[r][c + 1] == board[r][c]) {
                            board[r][c + 1] *= 2;
                            score += board[r][c + 1];
                            board[r][c] = 0;
                            if (mergePosition == c + 1) {
                                board[r][mergePosition] = 0;
                                if (c < 2) {
                                    board[r][c + 1] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                            mergePosition = c + 1;
                            merged = true;
                        } else if (c < 3 && board[r][c + 1] == 0) {
                            board[r][c + 1] = board[r][c];
                            board[r][c] = 0;
                        }
                        moved |= merged;
                    }
                }
            }
            for (int r = 0; r < 4; r++) {
                compressRowReversed(r);
            }
            return moved;
        }

        private void compressColumn(int col) {
            int emptyIndex = 0;
            for (int r = 0; r < 4; r++) {
                if (board[r][col] != 0) {
                    if (r != emptyIndex) {
                        board[emptyIndex][col] = board[r][col];
                        board[r][col] = 0;
                    }
                    emptyIndex++;
                }
            }
        }

        private void compressColumnReversed(int col) {
            int emptyIndex = 3;
            for (int r = 3; r >= 0; r--) {
                if (board[r][col] != 0) {
                    if (r != emptyIndex) {
                        board[emptyIndex][col] = board[r][col];
                        board[r][col] = 0;
                    }
                    emptyIndex--;
                }
            }
        }

        private void compressRow(int row) {
            int emptyIndex = 0;
            for (int c = 0; c < 4; c++) {
                if (board[row][c] != 0) {
                    if (c != emptyIndex) {
                        board[row][emptyIndex] = board[row][c];
                        board[row][c] = 0;
                    }
                    emptyIndex++;
                }
            }
        }

        private void compressRowReversed(int row) {
            int emptyIndex = 3;
            for (int c = 3; c >= 0; c--) {
                if (board[row][c] != 0) {
                    if (c != emptyIndex) {
                        board[row][emptyIndex] = board[row][c];
                        board[row][c] = 0;
                    }
                    emptyIndex--;
                }
            }
        }

        private boolean canMoveInDirection(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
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