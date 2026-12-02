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
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isBoardFull()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    int value = board[r][c];
                    if ((c < 3 && board[r][c + 1] == value) || (r < 3 && board[r + 1][c] == value)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawn a new tile using the deterministic spawn algorithm.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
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
                int lastMergedRow = -1;
                int insertAt = 0;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (insertAt != r) {
                            board[insertAt][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertAt > 0 && board[insertAt - 1][c] == board[insertAt][c] && lastMergedRow != insertAt - 1) {
                            board[insertAt - 1][c] *= 2;
                            score += board[insertAt - 1][c];
                            board[insertAt][c] = 0;
                            lastMergedRow = insertAt - 1;
                            changed = true;
                        }
                        insertAt++;
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                int insertAt = 3;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (insertAt != r) {
                            board[insertAt][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertAt < 3 && board[insertAt + 1][c] == board[insertAt][c] && lastMergedRow != insertAt + 1) {
                            board[insertAt + 1][c] *= 2;
                            score += board[insertAt + 1][c];
                            board[insertAt][c] = 0;
                            lastMergedRow = insertAt + 1;
                            changed = true;
                        }
                        insertAt--;
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertAt = 0;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (insertAt != c) {
                            board[r][insertAt] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertAt > 0 && board[r][insertAt - 1] == board[r][insertAt] && lastMergedCol != insertAt - 1) {
                            board[r][insertAt - 1] *= 2;
                            score += board[r][insertAt - 1];
                            board[r][insertAt] = 0;
                            lastMergedCol = insertAt - 1;
                            changed = true;
                        }
                        insertAt++;
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                int insertAt = 3;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (insertAt != c) {
                            board[r][insertAt] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (insertAt < 3 && board[r][insertAt + 1] == board[r][insertAt] && lastMergedCol != insertAt + 1) {
                            board[r][insertAt + 1] *= 2;
                            score += board[r][insertAt + 1];
                            board[r][insertAt] = 0;
                            lastMergedCol = insertAt + 1;
                            changed = true;
                        }
                        insertAt--;
                    }
                }
            }
            return changed;
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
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