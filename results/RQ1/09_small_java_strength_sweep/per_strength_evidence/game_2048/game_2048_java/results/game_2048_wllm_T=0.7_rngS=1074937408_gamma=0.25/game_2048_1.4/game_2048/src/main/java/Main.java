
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
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            int[][] originalBoard = getBoard();
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean boardChanged = !Arrays.deepEquals(originalBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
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
            // Replaces all 16 cells of the board
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile at a random empty position
            int emptyCount = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int emptyIndex = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (emptyIndex == index) {
                                board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                                return;
                            }
                            emptyIndex++;
                        }
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible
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

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(r, c);
                        if (targetRow != r) {
                            if (board[targetRow][c] == board[r][c] && targetRow != lastMergedRow) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                if (targetRow + 1 != r) {
                                    board[targetRow + 1][c] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(r, c);
                        if (targetRow != r) {
                            if (board[targetRow][c] == board[r][c] && targetRow != lastMergedRow) {
                                board[targetRow][c] *= 2;
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                if (targetRow - 1 != r) {
                                    board[targetRow - 1][c] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColLeft(r, c);
                        if (targetCol != c) {
                            if (board[r][targetCol] == board[r][c] && targetCol != lastMergedCol) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                if (targetCol + 1 != c) {
                                    board[r][targetCol + 1] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColRight(r, c);
                        if (targetCol != c) {
                            if (board[r][targetCol] == board[r][c] && targetCol != lastMergedCol) {
                                board[r][targetCol] *= 2;
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                if (targetCol - 1 != c) {
                                    board[r][targetCol - 1] = board[r][c];
                                    board[r][c] = 0;
                                }
                            }
                        }
                    }
                }
            }
        }

        private int findTargetRowUp(int row, int col) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] != 0) {
                    return r - 1;
                }
            }
            return 0;
        }

        private int findTargetRowDown(int row, int col) {
            for (int r = 3; r > row; r--) {
                if (board[r][col] != 0) {
                    return r + 1;
                }
            }
            return 3;
        }

        private int findTargetColLeft(int row, int col) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] != 0) {
                    return c - 1;
                }
            }
            return 0;
        }

        private int findTargetColRight(int row, int col) {
            for (int c = 3; c > col; c--) {
                if (board[row][c] != 0) {
                    return c + 1;
                }
            }
            return 3;
        }

        private boolean canMoveUp() {
            for (int r = 1; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int r = 2; r >= 0; r--) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}