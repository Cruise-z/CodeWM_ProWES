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
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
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
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            if (board.length != 4 || Arrays.stream(board).anyMatch(row -> row.length != 4)) {
                throw new IllegalArgumentException("Board must be a 4x4 array.");
            }
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile with value 2 or 4 at a random empty cell.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (targetIndex == 0) {
                            board[r][c] = value;
                            return;
                        }
                        targetIndex--;
                    }
                }
            }
        }

        private void spawnTwoTiles() {
            // Spawns exactly two tiles using the deterministic spawn algorithm.
            spawnTile();
            spawnTile();
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int insertRow = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (insertRow != r) {
                            board[insertRow][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertRow > 0 && board[insertRow][c] == board[insertRow - 1][c] && lastMergedRow != insertRow - 1) {
                            board[insertRow - 1][c] *= 2;
                            score += board[insertRow - 1][c];
                            board[insertRow][c] = 0;
                            lastMergedRow = insertRow - 1;
                            changed = true;
                        }
                        insertRow++;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int insertRow = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (insertRow != r) {
                            board[insertRow][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertRow < 3 && board[insertRow][c] == board[insertRow + 1][c] && lastMergedRow != insertRow + 1) {
                            board[insertRow + 1][c] *= 2;
                            score += board[insertRow + 1][c];
                            board[insertRow][c] = 0;
                            lastMergedRow = insertRow + 1;
                            changed = true;
                        }
                        insertRow--;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertCol = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (insertCol != c) {
                            board[r][insertCol] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertCol > 0 && board[r][insertCol] == board[r][insertCol - 1] && lastMergedCol != insertCol - 1) {
                            board[r][insertCol - 1] *= 2;
                            score += board[r][insertCol - 1];
                            board[r][insertCol] = 0;
                            lastMergedCol = insertCol - 1;
                            changed = true;
                        }
                        insertCol++;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertCol = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (insertCol != c) {
                            board[r][insertCol] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertCol < 3 && board[r][insertCol] == board[r][insertCol + 1] && lastMergedCol != insertCol + 1) {
                            board[r][insertCol + 1] *= 2;
                            score += board[r][insertCol + 1];
                            board[r][insertCol] = 0;
                            lastMergedCol = insertCol + 1;
                            changed = true;
                        }
                        insertCol--;
                    }
                }
            }
            return changed;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible.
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
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == 0 || board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 3; r > 0; r--) {
                    if (board[r][c] == 0 || board[r][c] == board[r - 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 3; c > 0; c--) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c - 1]) {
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