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
            int[][] oldBoard = getBoard();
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
            return !arraysEqual(oldBoard, getBoard());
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
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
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
            int index = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == index) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 0; row < 3; row++) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow > 0 && board[currentRow - 1][col] == 0) {
                            board[currentRow - 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow--;
                            changed = true;
                        }
                        if (currentRow > 0 && board[currentRow - 1][col] == board[currentRow][col] && lastMergedRow != currentRow - 1) {
                            board[currentRow - 1][col] *= 2;
                            board[currentRow][col] = 0;
                            score += board[currentRow - 1][col];
                            lastMergedRow = currentRow - 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 3; row > 0; row--) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow < 3 && board[currentRow + 1][col] == 0) {
                            board[currentRow + 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow++;
                            changed = true;
                        }
                        if (currentRow < 3 && board[currentRow + 1][col] == board[currentRow][col] && lastMergedRow != currentRow + 1) {
                            board[currentRow + 1][col] *= 2;
                            board[currentRow][col] = 0;
                            score += board[currentRow + 1][col];
                            lastMergedRow = currentRow + 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol > 0 && board[row][currentCol - 1] == 0) {
                            board[row][currentCol - 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol--;
                            changed = true;
                        }
                        if (currentCol > 0 && board[row][currentCol - 1] == board[row][currentCol] && lastMergedCol != currentCol - 1) {
                            board[row][currentCol - 1] *= 2;
                            board[row][currentCol] = 0;
                            score += board[row][currentCol - 1];
                            lastMergedCol = currentCol - 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 3; col > 0; col--) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol < 3 && board[row][currentCol + 1] == 0) {
                            board[row][currentCol + 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol++;
                            changed = true;
                        }
                        if (currentCol < 3 && board[row][currentCol + 1] == board[row][currentCol] && lastMergedCol != currentCol + 1) {
                            board[row][currentCol + 1] *= 2;
                            board[row][currentCol] = 0;
                            score += board[row][currentCol + 1];
                            lastMergedCol = currentCol + 1;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
            return tempGame.move(dir);
        }

        private boolean arraysEqual(int[][] a, int[][] b) {
            if (a.length != b.length) return false;
            for (int i = 0; i < a.length; i++) {
                if (a[i].length != b[i].length) return false;
                for (int j = 0; j < a[i].length; j++) {
                    if (a[i][j] != b[i][j]) return false;
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}