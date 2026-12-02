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
            int[][] previousBoard = deepCopy(board);
            boolean moved = false;

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && spawnEnabled) {
                spawn();
            }

            return !Arrays.deepEquals(previousBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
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
            int spawnIndex = rng.nextInt(emptyCount);
            int currentEmpty = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            if (targetRow == lastMergedRow - 1) {
                                lastMergedRow = targetRow;
                            } else {
                                lastMergedRow = targetRow - 1;
                            }
                            score += board[targetRow][c];
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(r, c, lastMergedRow);
                        if (targetRow != r) {
                            board[targetRow][c] += board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            if (targetRow == lastMergedRow + 1) {
                                lastMergedRow = targetRow;
                            } else {
                                lastMergedRow = targetRow + 1;
                            }
                            score += board[targetRow][c];
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColLeft(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            if (targetCol == lastMergedCol - 1) {
                                lastMergedCol = targetCol;
                            } else {
                                lastMergedCol = targetCol - 1;
                            }
                            score += board[r][targetCol];
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColRight(r, c, lastMergedCol);
                        if (targetCol != c) {
                            board[r][targetCol] += board[r][c];
                            board[r][c] = 0;
                            moved = true;
                            if (targetCol == lastMergedCol + 1) {
                                lastMergedCol = targetCol;
                            } else {
                                lastMergedCol = targetCol + 1;
                            }
                            score += board[r][targetCol];
                        }
                    }
                }
            }
            return moved;
        }

        private int findTargetRowUp(int row, int col, int lastMergedRow) {
            for (int r = row - 1; r >= 0; r--) {
                if (board[r][col] == 0) {
                    continue;
                }
                if (board[r][col] == board[row][col] && r != lastMergedRow) {
                    return r;
                }
                break;
            }
            return row - 1;
        }

        private int findTargetRowDown(int row, int col, int lastMergedRow) {
            for (int r = row + 1; r < 4; r++) {
                if (board[r][col] == 0) {
                    continue;
                }
                if (board[r][col] == board[row][col] && r != lastMergedRow) {
                    return r;
                }
                break;
            }
            return row + 1;
        }

        private int findTargetColLeft(int row, int col, int lastMergedCol) {
            for (int c = col - 1; c >= 0; c--) {
                if (board[row][c] == 0) {
                    continue;
                }
                if (board[row][c] == board[row][col] && c != lastMergedCol) {
                    return c;
                }
                break;
            }
            return col - 1;
        }

        private int findTargetColRight(int row, int col, int lastMergedCol) {
            for (int c = col + 1; c < 4; c++) {
                if (board[row][c] == 0) {
                    continue;
                }
                if (board[row][c] == board[row][col] && c != lastMergedCol) {
                    return c;
                }
                break;
            }
            return col + 1;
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

        private int[][] deepCopy(int[][] array) {
            int[][] copy = new int[array.length][];
            for (int i = 0; i < array.length; i++) {
                copy[i] = Arrays.copyOf(array[i], array[i].length);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}