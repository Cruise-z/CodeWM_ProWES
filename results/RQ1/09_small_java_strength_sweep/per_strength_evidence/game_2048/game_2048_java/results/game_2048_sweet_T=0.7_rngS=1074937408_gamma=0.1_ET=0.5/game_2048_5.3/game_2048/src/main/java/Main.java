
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
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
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
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean changed = false;
            int[][] originalBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, originalBoard[i], 0, 4);
            }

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

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (originalBoard[r][c] != board[r][c]) {
                        return true;
                    }
                }
            }
            return false;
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
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile at a random empty position
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int emptyIndex = rng.nextInt(emptyCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyIndex == 0) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        emptyIndex--;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = false;
                        boolean cellMerged = false;
                        for (int r1 = 0; r1 < r; r1++) {
                            if (board[r1][c] == 0 || (r1 == mergePosition && !cellMerged)) {
                                if (!cellMoved) {
                                    board[r1][c] = board[r][c];
                                    board[r][c] = 0;
                                    r1--;
                                    cellMoved = true;
                                    moved = true;
                                } else {
                                    board[r1][c] += board[r][c];
                                    board[r][c] = 0;
                                    cellMerged = true;
                                    score += board[r1][c];
                                    mergePosition = r1;
                                    moved = true;
                                    break;
                                }
                            } else if (board[r1][c] == board[r][c] && r1 != mergePosition) {
                                board[r1][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[r1][c];
                                mergePosition = r1;
                                moved = true;
                                cellMerged = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = false;
                        boolean cellMerged = false;
                        for (int r1 = 3; r1 > r; r1--) {
                            if (board[r1][c] == 0 || (r1 == mergePosition && !cellMerged)) {
                                if (!cellMoved) {
                                    board[r1][c] = board[r][c];
                                    board[r][c] = 0;
                                    r1++;
                                    cellMoved = true;
                                    moved = true;
                                } else {
                                    board[r1][c] += board[r][c];
                                    board[r][c] = 0;
                                    cellMerged = true;
                                    score += board[r1][c];
                                    mergePosition = r1;
                                    moved = true;
                                    break;
                                }
                            } else if (board[r1][c] == board[r][c] && r1 != mergePosition) {
                                board[r1][c] += board[r][c];
                                board[r][c] = 0;
                                score += board[r1][c];
                                mergePosition = r1;
                                moved = true;
                                cellMerged = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = false;
                        boolean cellMerged = false;
                        for (int c1 = 0; c1 < c; c1++) {
                            if (board[r][c1] == 0 || (c1 == mergePosition && !cellMerged)) {
                                if (!cellMoved) {
                                    board[r][c1] = board[r][c];
                                    board[r][c] = 0;
                                    c1--;
                                    cellMoved = true;
                                    moved = true;
                                } else {
                                    board[r][c1] += board[r][c];
                                    board[r][c] = 0;
                                    cellMerged = true;
                                    score += board[r][c1];
                                    mergePosition = c1;
                                    moved = true;
                                    break;
                                }
                            } else if (board[r][c1] == board[r][c] && c1 != mergePosition) {
                                board[r][c1] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][c1];
                                mergePosition = c1;
                                moved = true;
                                cellMerged = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = false;
                        boolean cellMerged = false;
                        for (int c1 = 3; c1 > c; c1--) {
                            if (board[r][c1] == 0 || (c1 == mergePosition && !cellMerged)) {
                                if (!cellMoved) {
                                    board[r][c1] = board[r][c];
                                    board[r][c] = 0;
                                    c1++;
                                    cellMoved = true;
                                    moved = true;
                                } else {
                                    board[r][c1] += board[r][c];
                                    board[r][c] = 0;
                                    cellMerged = true;
                                    score += board[r][c1];
                                    mergePosition = c1;
                                    moved = true;
                                    break;
                                }
                            } else if (board[r][c1] == board[r][c] && c1 != mergePosition) {
                                board[r][c1] += board[r][c];
                                board[r][c] = 0;
                                score += board[r][c1];
                                mergePosition = c1;
                                moved = true;
                                cellMerged = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            boolean moveMade = false;
            switch (dir) {
                case UP:
                    moveMade = moveUp();
                    break;
                case DOWN:
                    moveMade = moveDown();
                    break;
                case LEFT:
                    moveMade = moveLeft();
                    break;
                case RIGHT:
                    moveMade = moveRight();
                    break;
            }
            for (int r = 0; r < 4; r++) {
                System.arraycopy(copiedBoard[r], 0, board[r], 0, 4);
            }
            return moveMade;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}