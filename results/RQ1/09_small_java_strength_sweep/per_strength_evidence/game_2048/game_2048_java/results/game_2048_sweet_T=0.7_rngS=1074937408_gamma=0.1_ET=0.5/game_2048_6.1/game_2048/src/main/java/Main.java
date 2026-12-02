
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
                        boolean cellMoved = tryPullOrMerge(mergePosition, r, c);
                        if (cellMoved) {
                            moved = true;
                            mergePosition += (mergePosition == -1) ? 1 : 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int mergePosition = 4;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = tryPullOrMerge(mergePosition, r, c);
                        if (cellMoved) {
                            moved = true;
                            mergePosition -= (mergePosition == 4) ? 1 : 0;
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
                        boolean cellMoved = tryPullOrMerge(mergePosition, r, c);
                        if (cellMoved) {
                            moved = true;
                            mergePosition += (mergePosition == -1) ? 1 : 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int mergePosition = 4;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        boolean cellMoved = tryPullOrMerge(mergePosition, r, c);
                        if (cellMoved) {
                            moved = true;
                            mergePosition -= (mergePosition == 4) ? 1 : 0;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean tryPullOrMerge(int newPosition, int oldR, int oldC) {
            int oldTileValue = board[oldR][oldC];
            board[oldR][oldC] = 0;
            for (int r = Math.min(newPosition, oldR); r <= Math.max(newPosition, oldR); r++) {
                for (int c = Math.min(newPosition, oldC); c <= Math.max(newPosition, oldC); c++) {
                    if (r == oldR && c == oldC) {
                        continue;
                    }
                    if (r == oldR) {
                        if (board[r][c] == 0) {
                            board[r][c] = oldTileValue;
                            return true;
                        } else if (board[r][c] == oldTileValue) {
                            board[r][c] += oldTileValue;
                            score += board[r][c];
                            return true;
                        }
                    } else if (c == oldC) {
                        if (board[r][c] == 0) {
                            board[r][c] = oldTileValue;
                            return true;
                        } else if (board[r][c] == oldTileValue) {
                            board[r][c] += oldTileValue;
                            score += board[r][c];
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        private boolean canMoveInDirection(Direction dir) {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (cellCanMove(r, c, dir)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean cellCanMove(int r, int c, Direction dir) {
            if (board[r][c] == 0) {
                return false;
            }
            switch (dir) {
                case UP:
                    return (r > 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c]));
                case DOWN:
                    return (r < 3 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c]));
                case LEFT:
                    return (c > 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c]));
                case RIGHT:
                    return (c < 3 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c]));
            }
            return false;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}