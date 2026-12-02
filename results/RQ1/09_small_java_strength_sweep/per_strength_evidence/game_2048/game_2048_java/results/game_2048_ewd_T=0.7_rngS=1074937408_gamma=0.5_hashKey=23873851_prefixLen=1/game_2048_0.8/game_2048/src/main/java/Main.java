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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copy[i], 0, 4);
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
            if (hasEmptyCell()) {
                return false;
            }
            return !canMoveLeftOrRight() && !canMoveUpOrDown();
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
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int current = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (current == index) {
                            board[i][j] = value;
                            return;
                        }
                        current++;
                    }
                }
            }
        }

        private boolean hasEmptyCell() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeftOrRight() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == board[i][j + 1] || board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUpOrDown() {
            for (int j = 0; j < 4; j++) {
                for (int i = 0; i < 3; i++) {
                    if (board[i][j] == board[i + 1][j] || board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] newRow = compressAndMerge(row);
                if (!Arrays.equals(row, newRow)) {
                    changed = true;
                    board[i] = newRow;
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = board[i];
                int[] newRow = compressAndMerge(reverseArray(row));
                if (!Arrays.equals(row, reverseArray(newRow))) {
                    changed = true;
                    board[i] = reverseArray(newRow);
                }
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = extractColumn(j);
                int[] newColumn = compressAndMerge(column);
                if (!Arrays.equals(column, newColumn)) {
                    changed = true;
                    fillColumn(j, newColumn);
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = extractColumn(j);
                int[] newColumn = compressAndMerge(reverseArray(column));
                if (!Arrays.equals(column, reverseArray(newColumn))) {
                    changed = true;
                    fillColumn(j, reverseArray(newColumn));
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (arr[i] != 0) {
                    if (index > 0 && compressed[index - 1] == arr[i]) {
                        compressed[index - 1] *= 2;
                        score += compressed[index - 1];
                    } else {
                        compressed[index++] = arr[i];
                    }
                }
            }
            return compressed;
        }

        private int[] reverseArray(int[] arr) {
            int[] reversed = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                reversed[i] = arr[arr.length - 1 - i];
            }
            return reversed;
        }

        private int[] extractColumn(int j) {
            int[] column = new int[4];
            for (int i = 0; i < 4; i++) {
                column[i] = board[i][j];
            }
            return column;
        }

        private void fillColumn(int j, int[] column) {
            for (int i = 0; i < 4; i++) {
                board[i][j] = column[i];
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}