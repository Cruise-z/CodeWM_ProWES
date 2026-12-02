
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
           (board = new int[4][4]);
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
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
            int[][] mergedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, mergedBoard[r], 0, 4);
            }

            switch (dir) {
                case UP:
                    changed = moveUp(board);
                    break;
                case DOWN:
                    changed = moveDown(board);
                    break;
                case LEFT:
                    changed = moveLeft(board);
                    break;
                case RIGHT:
                    changed = moveRight(board);
                    break;
            }

            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        private boolean moveUp(int[][] board) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (r != mergePosition && board[mergePosition][c] == board[r][c]) {
                            board[mergePosition][c] *= 2;
                            score += board[mergePosition][c];
                            board[r][c] = 0;
                            ++mergePosition;
                            changed = true;
                        } else if (r != mergePosition) {
                            board[mergePosition][c] = board[r][c];
                            board[r][c] = 0;
                            ++mergePosition;
                            changed = true;
                        } else {
                            ++mergePosition;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown(int[][] board) {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (r != mergePosition && board[mergePosition][c] == board[r][c]) {
                            board[mergePosition][c] *= 2;
                            score += board[mergePosition][c];
                            board[r][c] = 0;
                            --mergePosition;
                            changed = true;
                        } else if (r != mergePosition) {
                            board[mergePosition][c] = board[r][c];
                            board[r][c] = 0;
                            --mergePosition;
                            changed = true;
                        } else {
                            --mergePosition;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft(int[][] board) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (c != mergePosition && board[r][mergePosition] == board[r][c]) {
                            board[r][mergePosition] *= 2;
                            score += board[r][mergePosition];
                            board[r][c] = 0;
                            ++mergePosition;
                            changed = true;
                        } else if (c != mergePosition) {
                            board[r][mergePosition] = board[r][c];
                            board[r][c] = 0;
                            ++mergePosition;
                            changed = true;
                        } else {
                            ++mergePosition;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight(int[][] board) {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (c != mergePosition && board[r][mergePosition] == board[r][c]) {
                            board[r][mergePosition] *= 2;
                            score += board[r][mergePosition];
                            board[r][c] = 0;
                            --mergePosition;
                            changed = true;
                        } else if (c != mergePosition) {
                            board[r][mergePosition] = board[r][c];
                            board[r][c] = 0;
                            --mergePosition;
                            changed = true;
                        } else {
                            --mergePosition;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return move(dir);
        }

        public void reset() {
            // Resets to initial deterministic state
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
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
            // Place a random tile at random empty space, value=2, value=4(1/10)
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int emptyIndex = rng.nextInt(emptyCount);
                int emptyCounter = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (emptyCounter == emptyIndex) {
                                board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                                return;
                            }
                            emptyCounter++;
                        }
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}