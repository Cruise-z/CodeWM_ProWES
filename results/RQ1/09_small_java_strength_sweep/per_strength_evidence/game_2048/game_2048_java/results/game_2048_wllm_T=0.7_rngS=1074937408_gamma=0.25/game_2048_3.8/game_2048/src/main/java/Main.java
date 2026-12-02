
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int WIN_THRESHOLD = 2048;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int SPAWN_FOUR_PROBABILITY = 10; // 1/10 chance for a 4 instead of 2

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        // Initializes a 4x4 board of zeros, score 0, spawnEnabled true.
        // Seeds PRNG with a fixed default seed (DEFAULT_SEED).
        // Spawns exactly two tiles via the deterministic spawn algorithm.
        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        // Returns a defensive deep copy of the 4x4 board.
        // Zero denotes empty cells.
        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(this.board[r], 0, copiedBoard[r], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }

        // Returns the cumulative score (sum of merged tile values across all moves).
        public int getScore() {
            return this.score;
        }

        // Returns true if any tile is at least 2048 (win condition).
        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] >= WIN_THRESHOLD) {
                        return true;
                    }
                }
            }
            return false;
        }

        // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
        public boolean isLost() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] == 0 ||
                            (r > 0 && this.board[r][c] == this.board[r - 1][c]) ||
                            (r < BOARD_SIZE - 1 && this.board[r][c] == this.board[r + 1][c]) ||
                            (c > 0 && this.board[r][c] == this.board[r][c - 1]) ||
                            (c < BOARD_SIZE - 1 && this.board[r][c] == this.board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        // Applies a move in the given direction with 2048 rules: compress toward dir, one merge per tile per move, and score increases by sum of merged values in this move.
        // Returns true if the board changed. After a change and if spawnEnabled is true, spawns exactly one new tile deterministically. A no-op move does not spawn.
        public boolean move(Direction dir) {
            int oldScore = this.score;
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
            boolean boardChanged = (this.score != oldScore);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed, and spawns exactly two tiles deterministically.
        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
        // Sets score to 0 and sets spawnEnabled according to the parameter.
        // Does not spawn a tile upon setting. Defensive copy taken from input.
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        // Determines the number and location of the tiles spawned
        private void spawnTile() {
            List<Integer> availableCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] == 0) {
                        availableCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!availableCells.isEmpty()) {
                int idx = rng.nextInt(availableCells.size());
                int location = availableCells.get(idx);
                this.board[location / BOARD_SIZE][location % BOARD_SIZE] = (rng.nextInt(SPAWN_FOUR_PROBABILITY) == 0) ? 4 : 2;
            }
        }

        // Performs the upward movement of the tiles and scoring on board
        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressUp(c);
                mergeUp(c);
                compressUp(c);
            }
        }

        // Performs the downward movement of the tiles and scoring on board
        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressDown(c);
                mergeDown(c);
                compressDown(c);
            }
        }

        // Performs the rightward movement of the tiles and scoring on board
        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRight(r);
                mergeRight(r);
                compressRight(r);
            }
        }

        // Performs the rightward movement of the tiles and scoring on board
        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressLeft(r);
                mergeLeft(r);
                compressLeft(r);
            }
        }

        // Compress tiles upward within column 'c'
        private void compressUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                while (r + 1 < BOARD_SIZE && this.board[r][c] == 0) {
                    this.board[r][c] = this.board[r + 1][c];
                    this.board[r + 1][c] = 0;
                    r++;
                }
            }
        }

        // Merge tiles upward within column 'c'
        private void mergeUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (this.board[r][c] != 0 && this.board[r][c] == this.board[r + 1][c]) {
                    this.board[r][c] += this.board[r + 1][c];
                    this.score += this.board[r][c];
                    this.board[r + 1][c] = 0;
                }
            }
        }

        // Compress tiles downward within column 'c'
        private void compressDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                while (r - 1 >= 0 && this.board[r][c] == 0) {
                    this.board[r][c] = this.board[r - 1][c];
                    this.board[r - 1][c] = 0;
                    r--;
                }
            }
        }

        // Merge tiles downward within column 'c'
        private void mergeDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (this.board[r][c] != 0 && this.board[r][c] == this.board[r - 1][c]) {
                    this.board[r][c] += this.board[r - 1][c];
                    this.score += this.board[r][c];
                    this.board[r - 1][c] = 0;
                }
            }
        }

        // Compress tiles right within column 'r'
        private void compressRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                while (c - 1 >= 0 && this.board[r][c] == 0) {
                    this.board[r][c] = this.board[r][c - 1];
                    this.board[r][c - 1] = 0;
                    c--;
                }
            }
        }

        // Merge tiles right within column 'r'
        private void mergeRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (this.board[r][c] != 0 && this.board[r][c] == this.board[r][c - 1]) {
                    this.board[r][c] += this.board[r][c - 1];
                    this.score += this.board[r][c];
                    this.board[r][c - 1] = 0;
                }
            }
        }

        // Compress tiles left within column 'r'
        private void compressLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                while (c + 1 < BOARD_SIZE && this.board[r][c] == 0) {
                    this.board[r][c] = this.board[r][c + 1];
                    this.board[r][c + 1] = 0;
                    c++;
                }
            }
        }

        // Merge tiles left within column 'r'
        private void mergeLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (this.board[r][c] != 0 && this.board[r][c] == this.board[r][c + 1]) {
                    this.board[r][c] += this.board[r][c + 1];
                    this.score += this.board[r][c];
                    this.board[r][c + 1] = 0;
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