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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (canMergeWith(r, c, Direction.UP) || canMergeWith(r, c, Direction.DOWN) ||
                        canMergeWith(r, c, Direction.LEFT) || canMergeWith(r, c, Direction.RIGHT)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            int[][] previousBoard = getBoard();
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
            boolean boardChanged = !Arrays.deepEquals(previousBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            // Deterministically spawns a tile with value 2 or 4 in an empty cell.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCount);
            int index = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWith(int r, int c, Direction dir) {
            int targetRow = r + dir.getRowOffset();
            int targetCol = c + dir.getColOffset();
            if (targetRow < 0 || targetRow >= 4 || targetCol < 0 || targetCol >= 4) {
                return false;
            }
            return board[r][c] == board[targetRow][targetCol];
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            lastMergedRow = targetRow;
                        } else if (canMergeWith(r, c, Direction.UP) && lastMergedRow != r - 1) {
                            board[r - 1][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[r - 1][c];
                            lastMergedRow = r - 1;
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
                        int targetRow = findTargetRowDown(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            lastMergedRow = targetRow;
                        } else if (canMergeWith(r, c, Direction.DOWN) && lastMergedRow != r + 1) {
                            board[r + 1][c] += board[r][c];
                            board[r][c] = 0;
                            score += board[r + 1][c];
                            lastMergedRow = r + 1;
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
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            lastMergedCol = targetCol;
                        } else if (canMergeWith(r, c, Direction.LEFT) && lastMergedCol != c - 1) {
                            board[r][c - 1] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][c - 1];
                            lastMergedCol = c - 1;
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
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            lastMergedCol = targetCol;
                        } else if (canMergeWith(r, c, Direction.RIGHT) && lastMergedCol != c + 1) {
                            board[r][c + 1] += board[r][c];
                            board[r][c] = 0;
                            score += board[r][c + 1];
                            lastMergedCol = c + 1;
                        }
                    }
                }
            }
        }

        private int findTargetRowUp(int row, int col, int lastMergedRow) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] != 0) {
                    return r - 1;
                }
            }
            return 0;
        }

        private int findTargetRowDown(int row, int col, int lastMergedRow) {
            for (int r = 3; r > row; r--) {
                if (board[r][col] != 0) {
                    return r + 1;
                }
            }
            return 3;
        }

        private int findTargetColLeft(int row, int col, int lastMergedCol) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] != 0) {
                    return c - 1;
                }
            }
            return 0;
        }

        private int findTargetColRight(int row, int col, int lastMergedCol) {
            for (int c = 3; c > col; c--) {
                if (board[row][c] != 0) {
                    return c + 1;
                }
            }
            return 3;
        }
    }

    public static enum Direction {
        UP(-1, 0),
        DOWN(1, 0),
        LEFT(0, -1),
        RIGHT(0, 1);

        private final int rowOffset;
        private final int colOffset;

        Direction(int rowOffset, int colOffset) {
            this.rowOffset = rowOffset;
            this.colOffset = colOffset;
        }

        public int getRowOffset() {
            return rowOffset;
        }

        public int getColOffset() {
            return colOffset;
        }
    }
}