import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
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
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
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
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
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
            int emptyCells = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUpOrLeft(false);
                case DOWN:
                    return canMoveDownOrRight(false);
                case LEFT:
                    return canMoveUpOrLeft(true);
                case RIGHT:
                    return canMoveDownOrRight(true);
                default:
                    return false;
            }
        }

        private boolean moveUp() {
            return compressAndMerge(true, false);
        }

        private boolean moveDown() {
            return compressAndMerge(true, true);
        }

        private boolean moveLeft() {
            return compressAndMerge(false, false);
        }

        private boolean moveRight() {
            return compressAndMerge(false, true);
        }

        private boolean canMoveUpOrLeft(boolean isVertical) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 3; j++) {
                    int k = isVertical ? i : j;
                    int l = isVertical ? j : i;
                    int nextK = isVertical ? k + 1 : k;
                    int nextL = isVertical ? l : l + 1;
                    if (board[k][l] != 0 && (board[nextK][nextL] == 0 || board[k][l] == board[nextK][nextL])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDownOrRight(boolean isVertical) {
            for (int i = 3; i >= 0; i--) {
                for (int j = 3; j > 0; j--) {
                    int k = isVertical ? i : j;
                    int l = isVertical ? j : i;
                    int nextK = isVertical ? k - 1 : k;
                    int nextL = isVertical ? l : l - 1;
                    if (board[k][l] != 0 && (board[nextK][nextL] == 0 || board[k][l] == board[nextK][nextL])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean compressAndMerge(boolean isVertical, boolean reverse) {
            boolean changed = false;
            for (int i = 0; i < 4; i++) {
                int[] row = new int[4];
                int index = 0;
                for (int j = 0; j < 4; j++) {
                    int k = reverse ? 3 - j : j;
                    if (board[isVertical ? k : i][isVertical ? i : k] != 0) {
                        row[index++] = board[isVertical ? k : i][isVertical ? i : k];
                    }
                }
                for (int j = 0; j < 3; j++) {
                    if (row[j] == row[j + 1] && row[j] != 0) {
                        score += row[j];
                        row[j] *= 2;
                        row[j + 1] = 0;
                    }
                }
                int[] newRow = new int[4];
                index = 0;
                for (int j = 0; j < 4; j++) {
                    if (row[j] != 0) {
                        newRow[index++] = row[j];
                    }
                }
                for (int j = 0; j < 4; j++) {
                    int k = reverse ? 3 - j : j;
                    if (board[isVertical ? k : i][isVertical ? i : k] != newRow[j]) {
                        changed = true;
                    }
                    board[isVertical ? k : i][isVertical ? i : k] = newRow[j];
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}