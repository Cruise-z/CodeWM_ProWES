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
            rng.setSeed(123456789L);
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
            // Determines the position and value of the next spawned tile.
            int emptyCells = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentEmptyIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyIndex == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentEmptyIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] compressedColumn = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != compressedColumn[r]) {
                        changed = true;
                    }
                    board[r][c] = compressedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[]{board[3][c], board[2][c], board[1][c], board[0][c]};
                int[] compressedColumn = compressAndMerge(column);
                for (int r = 0; r < 4; r++) {
                    if (board[3 - r][c] != compressedColumn[r]) {
                        changed = true;
                    }
                    board[3 - r][c] = compressedColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[]{board[r][0], board[r][1], board[r][2], board[r][3]};
                int[] compressedRow = compressAndMerge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != compressedRow[c]) {
                        changed = true;
                    }
                    board[r][c] = compressedRow[c];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[]{board[r][3], board[r][2], board[r][1], board[r][0]};
                int[] compressedRow = compressAndMerge(row);
                for (int c = 0; c < 4; c++) {
                    if (board[r][3 - c] != compressedRow[c]) {
                        changed = true;
                    }
                    board[r][3 - c] = compressedRow[c];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (line[i] != 0) {
                    compressed[index++] = line[i];
                }
            }
            for (int i = 0; i < 3; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    compressed[i] *= 2;
                    score += compressed[i];
                    compressed[i + 1] = 0;
                    i++;
                }
            }
            return compressed;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible.
            int[][] originalBoard = getBoard();
            boolean canMove = move(dir);
            setBoardFixture(originalBoard, spawnEnabled);
            return canMove;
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

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}