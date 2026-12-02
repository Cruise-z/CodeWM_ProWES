
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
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
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return copyBoard(board);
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
            // Applies a move in the given direction with 2048 rules.
            int[][] beforeMove = copyBoard(board);
            switch (dir) {
                case UP:
                    for (int c = 0; c < 4; c++) {
                        mergeColumnUp(c);
                    }
                    break;
                case DOWN:
                    for (int c = 0; c < 4; c++) {
                        mergeColumnDown(c);
                    }
                    break;
                case LEFT:
                    for (int r = 0; r < 4; r++) {
                        mergeRowLeft(r);
                    }
                    break;
                case RIGHT:
                    for (int r = 0; r < 4; r++) {
                        mergeRowRight(r);
                    }
                    break;
            }
            boolean moved = !Arrays.deepEquals(beforeMove, board);
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter.
            this.board = copyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void spawn() {
            if (isFull()) {
                return;
            }
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * 4 + c);
                    }
                }
            }
            Collections.shuffle(emptyCells, rng);
            int index = emptyCells.get(0);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[index / 4][index % 4] = value;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
        }

        private void mergeColumnUp(int col) {
            compressColumnUp(col);
            for (int r = 0; r < 3; r++) {
                if (board[r][col] == board[r + 1][col]) {
                    board[r][col] += board[r + 1][col];
                    score += board[r][col];
                    board[r + 1][col] = 0;
                    compressColumnUp(col);
                }
            }
        }

        private void mergeColumnDown(int col) {
            compressColumnDown(col);
            for (int r = 3; r > 0; r--) {
                if (board[r][col] == board[r - 1][col]) {
                    board[r][col] += board[r - 1][col];
                    score += board[r][col];
                    board[r - 1][col] = 0;
                    compressColumnDown(col);
                }
            }
        }

        private void mergeRowLeft(int row) {
            compressRowLeft(row);
            for (int c = 0; c < 3; c++) {
                if (board[row][c] == board[row][c + 1]) {
                    board[row][c] += board[row][c + 1];
                    score += board[row][c];
                    board[row][c + 1] = 0;
                    compressRowLeft(row);
                }
            }
        }

        private void mergeRowRight(int row) {
            compressRowRight(row);
            for (int c = 3; c > 0; c--) {
                if (board[row][c] == board[row][c - 1]) {
                    board[row][c] += board[row][c - 1];
                    score += board[row][c];
                    board[row][c - 1] = 0;
                    compressRowRight(row);
                }
            }
        }

        private void compressColumnUp(int col) {
            for (int r = 0; r < 3; r++) {
                if (board[r][col] == 0) {
                    for (int r2 = r + 1; r2 < 4; r2++) {
                        if (board[r2][col] != 0) {
                            board[r][col] = board[r2][col];
                            board[r2][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressColumnDown(int col) {
            for (int r = 3; r > 0; r--) {
                if (board[r][col] == 0) {
                    for (int r2 = r - 1; r2 >= 0; r2--) {
                        if (board[r2][col] != 0) {
                            board[r][col] = board[r2][col];
                            board[r2][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowLeft(int row) {
            for (int c = 0; c < 3; c++) {
                if (board[row][c] == 0) {
                    for (int c2 = c + 1; c2 < 4; c2++) {
                        if (board[row][c2] != 0) {
                            board[row][c] = board[row][c2];
                            board[row][c2] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowRight(int row) {
            for (int c = 3; c > 0; c--) {
                if (board[row][c] == 0) {
                    for (int c2 = c - 1; c2 >= 0; c2--) {
                        if (board[row][c2] != 0) {
                            board[row][c] = board[row][c2];
                            board[row][c2] = 0;
                            break;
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