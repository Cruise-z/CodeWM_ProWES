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
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveLeftOrRight() && !canMoveUpOrDown();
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
                spawnOneTile();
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
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int[] pos = emptyCells[rng.nextInt(emptyCells.length)];
                board[pos[0]][pos[1]] = value;
            }
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[16][2];
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[count++] = new int[]{i, j};
                    }
                }
            }
            return Arrays.copyOf(emptyCells, count);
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

        private boolean canMoveLeftOrRight() {
            for (int i = 0; i < 4; i++) {
                for (int j = 1; j < 4; j++) {
                    if (board[i][j] != 0 && (board[i][j] == board[i][j - 1] || board[i][j - 1] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveUpOrDown() {
            for (int i = 1; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] != 0 && (board[i][j] == board[i - 1][j] || board[i - 1][j] == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = new int[]{board[0][j], board[1][j], board[2][j], board[3][j]};
                column = compressAndMerge(column);
                for (int i = 0; i < 4; i++) {
                    if (board[i][j] != column[i]) {
                        changed = true;
                        board[i][j] = column[i];
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int j = 0; j < 4; j++) {
                int[] column = new int[]{board[3][j], board[2][j], board[1][j], board[0][j]};
                column = compressAndMerge(column);
                for (int i = 0; i < 4; i++) {
                    if (board[3 - i][j] != column[i]) {
                        changed = true;
                        board[3 - i][j] = column[i];
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = new int[]{board[i][0], board[i][1], board[i][2], board[i][3]};
                row = compressAndMerge(row);
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] != row[j]) {
                        changed = true;
                        board[i][j] = row[j];
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = new int[]{board[i][3], board[i][2], board[i][1], board[i][0]};
                row = compressAndMerge(row);
                for (int j = 0; j < 4; j++) {
                    if (board[i][3 - j] != row[j]) {
                        changed = true;
                        board[i][3 - j] = row[j];
                    }
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (arr[i] != 0) {
                    if (index > 0 && result[index - 1] == arr[i]) {
                        result[index - 1] *= 2;
                        score += result[index - 1];
                    } else {
                        result[index++] = arr[i];
                    }
                }
            }
            return result;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}