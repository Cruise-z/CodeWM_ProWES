import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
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
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copiedBoard[i] = Arrays.copyOf(board[i], 4);
            }
            return copiedBoard;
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
            if (hasEmptyCells()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if ((c < 3 && board[r][c] == board[r][c + 1]) || 
                        (r < 3 && board[r][c] == board[r + 1][c])) {
                        return false;
                    }
                }
            }
            return true;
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
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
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

        private void spawnTile() {
            int[] emptyCells = new int[16];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells[emptyCount++] = r * 4 + c;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[emptyCells[index] / 4][emptyCells[index] % 4] = value;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                for (int r = 0; r < 4; r++) {
                    column[r] = board[r][c];
                }
                column = compress(column);
                column = merge(column);
                column = compress(column);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != column[r]) {
                        changed = true;
                        board[r][c] = column[r];
                    }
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
                column = compress(column);
                column = merge(column);
                column = compress(column);
                for (int r = 0; r < 4; r++) {
                    if (board[3 - r][c] != column[r]) {
                        changed = true;
                        board[3 - r][c] = column[r];
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                board[r] = compress(board[r]);
                board[r] = merge(board[r]);
                board[r] = compress(board[r]);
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
                row = compress(row);
                row = merge(row);
                row = compress(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][3 - c] != row[c]) {
                        changed = true;
                        board[r][3 - c] = row[c];
                    }
                }
            }
            return changed;
        }

        private int[] compress(int[] array) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : array) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            return compressed;
        }

        private int[] merge(int[] array) {
            for (int i = 0; i < 3; i++) {
                if (array[i] == array[i + 1] && array[i] != 0) {
                    array[i] += array[i + 1];
                    score += array[i];
                    array[i + 1] = 0;
                }
            }
            return array;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}