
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
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && currentIndex++ == spawnIndex) {
                        board[r][c] = spawnValue;
                        return;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                int[] compressedAndMergedColumn = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != compressedAndMergedColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = compressedAndMergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[3 - r][c];
                }
                int[] compressedAndMergedColumn = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[3 - r][c] != compressedAndMergedColumn[r]) {
                        changed = true;
                    }
                    board[3 - r][c] = compressedAndMergedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                System.arraycopy(board[r], 0, row, 0, 4);
                int[] compressedAndMergedRow = compressAndMerge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != compressedAndMergedRow[c]) {
                        changed = true;
                    }
                    board[r][c] = compressedAndMergedRow[c];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                for (int c = 0; c < 4; c++) {
                    row[c] = board[r][3 - c];
                }
                int[] compressedAndMergedRow = compressAndMerge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][3 - c] != compressedAndMergedRow[c]) {
                        changed = true;
                    }
                    board[r][3 - c] = compressedAndMergedRow[c];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : arr) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (int i = 0; i < 3; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    compressed[i] += compressed[i + 1];
                    score += compressed[i];
                    compressed[i + 1] = 0;
                }
            }
            index = 0;
            for (int value : compressed) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (int i = index; i < 4; i++) {
                compressed[i] = 0;
            }
            return compressed;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] tempBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, tempBoard[r], 0, 4);
            }
            Game tempGame = new Game();
            tempGame.board = tempBoard;
            tempGame.spawnEnabled = false;
            return tempGame.move(dir);
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}