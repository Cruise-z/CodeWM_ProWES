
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
            List<Integer> availableCells = new ArrayList<>(BOARD_SIZE * BOARD_SIZE);
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (this.board[r][c] == 0) {
                        availableCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!availableCells.isEmpty()) {
                Collections.shuffle(availableCells, this.rng);
                int cellIndex = availableCells.get(0);
                this.board[cellIndex / BOARD_SIZE][cellIndex % BOARD_SIZE] = (rng.nextInt(SPAWN_FOUR_PROBABILITY) == 0) ? 4 : 2;
            }
        }

        // Move the tiles upwards following 2048 rules
        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnUp(c);
                mergeColumnUp(c);
                compressColumnUp(c);
            }
        }

        // Move the tiles downwards following 2048 rules
        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnDown(c);
                mergeColumnDown(c);
                compressColumnDown(c);
            }
        }

        // Move the tiles towards the left following 2048 rules
        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowLeft(r);
                mergeRowLeft(r);
                compressRowLeft(r);
            }
        }

        // Move the tiles towards the right following 2048 rules
        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowRight(r);
                mergeRowRight(r);
                compressRowRight(r);
            }
        }

        // Compress column upwards to shift tiles towards the upper boundary
        private void compressColumnUp(int col) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (this.board[r][col] == 0) {
                    for (int rShift = r + 1; rShift < BOARD_SIZE; rShift++) {
                        this.board[rShift - 1][col] = this.board[rShift][col];
                        this.board[rShift][col] = 0;
                    }
                }
            }
        }

        // Merge tiles upwards if they have the same value
        private void mergeColumnUp(int col) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (this.board[r][col] == this.board[r + 1][col]) {
                    this.board[r][col] += this.board[r + 1][col];
                    this.score += this.board[r][col];
                    this.board[r + 1][col] = 0;
                }
            }
        }

        // Compress column downwards to shift tiles towards the lower boundary
        private void compressColumnDown(int col) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (this.board[r][col] == 0) {
                    for (int rShift = r - 1; rShift >= 0; rShift--) {
                        this.board[rShift + 1][col] = this.board[rShift][col];
                        this.board[rShift][col] = 0;
                    }
                }
            }
        }

        // Merge tiles downwards if they have the same value
        private void mergeColumnDown(int col) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (this.board[r][col] == this.board[r - 1][col]) {
                    this.board[r][col] += this.board[r - 1][col];
                    this.score += this.board[r][col];
                    this.board[r - 1][col] = 0;
                }
            }
        }

        // Compress row to shift tiles towards the left boundary
        private void compressRowLeft(int row) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (this.board[row][c] == 0) {
                    for (int cShift = c + 1; cShift < BOARD_SIZE; cShift++) {
                        this.board[row][cShift - 1] = this.board[row][cShift];
                        this.board[row][cShift] = 0;
                    }
                }
            }
        }

        // Merge tiles towards the left if they have the same value
        private void mergeRowLeft(int row) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (this.board[row][c] == this.board[row][c + 1]) {
                    this.board[row][c] += this.board[row][c + 1];
                    this.score += this.board[row][c];
                    this.board[row][c + 1] = 0;
                }
            }
        }

        // Compress row to shift tiles towards the right boundary
        private void compressRowRight(int row) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (this.board[row][c] == 0) {
                    for (int cShift = c - 1; cShift >= 0; cShift--) {
                        this.board[row][cShift + 1] = this.board[row][cShift];
                        this.board[row][cShift] = 0;
                    }
                }
            }
        }

        // Merge tiles towards the right if they have the same value
        private void mergeRowRight(int row) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (this.board[row][c] == this.board[row][c - 1]) {
                    this.board[row][c] += this.board[row][c - 1];
                    this.score += this.board[row][c];
                    this.board[row][c - 1] = 0;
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