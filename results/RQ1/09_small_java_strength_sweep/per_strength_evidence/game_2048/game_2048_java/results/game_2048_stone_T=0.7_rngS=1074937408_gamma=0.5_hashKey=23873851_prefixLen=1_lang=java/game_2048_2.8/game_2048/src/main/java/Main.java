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
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            int[][] originalBoard = getBoard();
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
            return !arraysEqual(originalBoard, getBoard());
        }

        private boolean arraysEqual(int[][] a, int[][] b) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (a[i][j] != b[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
            return tempGame.move(dir);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != compressedColumn[row]) {
                        changed = true;
                    }
                    board[row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] compressedColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (board[3 - row][col] != compressedColumn[row]) {
                        changed = true;
                    }
                    board[3 - row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressedRow = compressAndMerge(board[row]);
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != compressedRow[col]) {
                        changed = true;
                    }
                    board[row][col] = compressedRow[col];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] rowReversed = new int[4];
                for (int col = 0; col < 4; col++) {
                    rowReversed[col] = board[row][3 - col];
                }
                int[] compressedRow = compressAndMerge(rowReversed);
                for (int col = 0; col < 4; col++) {
                    if (board[row][3 - col] != compressedRow[col]) {
                        changed = true;
                    }
                    board[row][3 - col] = compressedRow[col];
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

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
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
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}