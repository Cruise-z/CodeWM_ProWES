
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
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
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
            // Resets to initial deterministic state
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board and sets score and spawnEnabled
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile using the deterministic spawn algorithm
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
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int currentEmpty = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (currentEmpty == emptyIndex) {
                                board[r][c] = value;
                                return;
                            }
                            currentEmpty++;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        for (int tr = r - 1; tr >= 0; tr--) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                r = tr + 1; // Reset inner loop index after shifting
                                break;
                            } else if (board[tr][c] == board[r][c] && lastMergedRow != tr) {
                                board[tr][c] += board[r][c];
                                score += board[tr][c];
                                board[r][c] = 0;
                                lastMergedRow = tr;
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        for (int tr = r + 1; tr <= 3; tr++) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                r = tr - 1; // Reset inner loop index after shifting
                                break;
                            } else if (board[tr][c] == board[r][c] && lastMergedRow != tr) {
                                board[tr][c] += board[r][c];
                                score += board[tr][c];
                                board[r][c] = 0;
                                lastMergedRow = tr;
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        for (int tc = c - 1; tc >= 0; tc--) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                c = tc + 1; // Reset inner loop index after shifting
                                break;
                            } else if (board[r][tc] == board[r][c] && lastMergedCol != tc) {
                                board[r][tc] += board[r][c];
                                score += board[r][tc];
                                board[r][c] = 0;
                                lastMergedCol = tc;
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        for (int tc = c + 1; tc <= 3; tc++) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                c = tc - 1; // Reset inner loop index after shifting
                                break;
                            } else if (board[r][tc] == board[r][c] && lastMergedCol != tc) {
                                board[r][tc] += board[r][c];
                                score += board[r][tc];
                                board[r][c] = 0;
                                lastMergedCol = tc;
                                changed = true;
                                break;
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            return changed;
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

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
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