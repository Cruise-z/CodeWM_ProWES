
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (123456789L).
        // Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Returns a defensive deep copy of the 4x4 board. Zero denotes empty cells.
        public int[][] getBoard() {
            return copyBoard(board);
        }

        // Returns the cumulative score (sum of merged tile values across all moves).
        public int getScore() {
            return score;
        }

        // Returns true if any tile is at least 2048 (win condition).
        public boolean isWon() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
        public boolean isLost() {
            if (hasEmptyCells()) {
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

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
        // Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
        public boolean move(Direction dir) {
            int[][] boardBefore = copyBoard(board);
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
            if (!Arrays.deepEquals(board, boardBefore)) {
                if (spawnEnabled) {
                    spawn();
                }
                return true;
            }
            return false;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major). Sets score to 0 and sets spawnEnabled according to the parameter. Does not spawn a tile upon setting. Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4 || board[1].length != 4 || board[2].length != 4 || board[3].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4.");
            }
            this.board = copyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
            }
            return copy;
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            if (emptyPositions.isEmpty()) {
                return;
            }
            Collections.shuffle(emptyPositions, rng);
            int position = emptyPositions.get(0);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            board[position / 4][position % 4] = value;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                compressColumnUp(c);
                mergeColumnUp(c);
                compressColumnUp(c);
            }
        }

        private void compressColumnUp(int c) {
            for (int r = 0; r < 3; r++) {
                if (board[r][c] == 0) {
                    for (int rr = r + 1; rr < 4; rr++) {
                        if (board[rr][c] != 0) {
                            board[r][c] = board[rr][c];
                            board[rr][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeColumnUp(int c) {
            for (int r = 0; r < 3; r++) {
                if (board[r][c] > 0 && board[r][c] == board[r + 1][c]) {
                    board[r][c] += board[r + 1][c];
                    board[r + 1][c] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                compressColumnDown(c);
                mergeColumnDown(c);
                compressColumnDown(c);
            }
        }

        private void compressColumnDown(int c) {
            for (int r = 3; r > 0; r--) {
                if (board[r][c] == 0) {
                    for (int rr = r - 1; rr >= 0; rr--) {
                        if (board[rr][c] != 0) {
                            board[r][c] = board[rr][c];
                            board[rr][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeColumnDown(int c) {
            for (int r = 3; r > 0; r--) {
                if (board[r][c] > 0 && board[r][c] == board[r - 1][c]) {
                    board[r][c] += board[r - 1][c];
                    board[r - 1][c] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                compressRowLeft(r);
                mergeRowLeft(r);
                compressRowLeft(r);
            }
        }

        private void compressRowLeft(int r) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] == 0) {
                    for (int cc = c + 1; cc < 4; cc++) {
                        if (board[r][cc] != 0) {
                            board[r][c] = board[r][cc];
                            board[r][cc] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeRowLeft(int r) {
            for (int c = 0; c < 3; c++) {
                if (board[r][c] > 0 && board[r][c] == board[r][c + 1]) {
                    board[r][c] += board[r][c + 1];
                    board[r][c + 1] = 0;
                    score += board[r][c];
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                compressRowRight(r);
                mergeRowRight(r);
                compressRowRight(r);
            }
        }

        private void compressRowRight(int r) {
            for (int c = 3; c > 0; c--) {
                if (board[r][c] == 0) {
                    for (int cc = c - 1; cc >= 0; cc--) {
                        if (board[r][cc] != 0) {
                            board[r][c] = board[r][cc];
                            board[r][cc] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeRowRight(int r) {
            for (int c = 3; c > 0; c--) {
                if (board[r][c] > 0 && board[r][c] == board[r][c - 1]) {
                    board[r][c] += board[r][c - 1];
                    board[r][c - 1] = 0;
                    score += board[r][c];
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}