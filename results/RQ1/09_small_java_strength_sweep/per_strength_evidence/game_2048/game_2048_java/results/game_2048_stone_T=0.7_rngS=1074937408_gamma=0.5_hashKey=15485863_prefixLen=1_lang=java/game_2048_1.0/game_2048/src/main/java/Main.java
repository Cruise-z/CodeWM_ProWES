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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
            }
            return copy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
            // Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            // Deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastNonZeroRow = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (lastNonZeroRow == -1 || board[lastNonZeroRow][c] != board[r][c]) {
                            lastNonZeroRow++;
                            if (lastNonZeroRow != r) {
                                board[lastNonZeroRow][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastNonZeroRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastNonZeroRow][c];
                            changed = true;
                            lastNonZeroRow++; // Move past the merged cell
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastNonZeroRow = 4;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (lastNonZeroRow == 4 || board[lastNonZeroRow][c] != board[r][c]) {
                            lastNonZeroRow--;
                            if (lastNonZeroRow != r) {
                                board[lastNonZeroRow][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastNonZeroRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastNonZeroRow][c];
                            changed = true;
                            lastNonZeroRow--; // Move past the merged cell
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastNonZeroCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (lastNonZeroCol == -1 || board[r][lastNonZeroCol] != board[r][c]) {
                            lastNonZeroCol++;
                            if (lastNonZeroCol != c) {
                                board[r][lastNonZeroCol] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                            }
                        } else {
                            board[r][lastNonZeroCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastNonZeroCol];
                            changed = true;
                            lastNonZeroCol++; // Move past the merged cell
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastNonZeroCol = 4;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (lastNonZeroCol == 4 || board[r][lastNonZeroCol] != board[r][c]) {
                            lastNonZeroCol--;
                            if (lastNonZeroCol != c) {
                                board[r][lastNonZeroCol] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                            }
                        } else {
                            board[r][lastNonZeroCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastNonZeroCol];
                            changed = true;
                            lastNonZeroCol--; // Move past the merged cell
                        }
                    }
                }
            }
            return changed;
        }

        private boolean isFull() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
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