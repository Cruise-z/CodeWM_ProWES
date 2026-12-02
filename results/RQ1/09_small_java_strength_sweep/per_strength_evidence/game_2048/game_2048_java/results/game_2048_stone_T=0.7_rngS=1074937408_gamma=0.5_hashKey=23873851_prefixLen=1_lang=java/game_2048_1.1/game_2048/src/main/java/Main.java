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
            return !areBoardsEqual(oldBoard, getBoard());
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
            // Deterministic spawn algorithm.
            int[] emptyCells = new int[16];
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[emptyCount++] = i * 4 + j;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[emptyCells[index] / 4][emptyCells[index] % 4] = value;
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow > 0 && board[currentRow - 1][col] == 0) {
                            board[currentRow - 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow--;
                            changed = true;
                        }
                        if (currentRow > 0 && board[currentRow - 1][col] == board[currentRow][col] && currentRow - 1 != lastMergedRow) {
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
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int currentRow = row;
                        while (currentRow < 3 && board[currentRow + 1][col] == 0) {
                            board[currentRow + 1][col] = board[currentRow][col];
                            board[currentRow][col] = 0;
                            currentRow++;
                            changed = true;
                        }
                        if (currentRow < 3 && board[currentRow + 1][col] == board[currentRow][col] && currentRow + 1 != lastMergedRow) {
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
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol > 0 && board[row][currentCol - 1] == 0) {
                            board[row][currentCol - 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol--;
                            changed = true;
                        }
                        if (currentCol > 0 && board[row][currentCol - 1] == board[row][currentCol] && currentCol - 1 != lastMergedCol) {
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
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int currentCol = col;
                        while (currentCol < 3 && board[row][currentCol + 1] == 0) {
                            board[row][currentCol + 1] = board[row][currentCol];
                            board[row][currentCol] = 0;
                            currentCol++;
                            changed = true;
                        }
                        if (currentCol < 3 && board[row][currentCol + 1] == board[row][currentCol] && currentCol + 1 != lastMergedCol) {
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

        private boolean areBoardsEqual(int[][] board1, int[][] board2) {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board1[i][j] != board2[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}