
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game and returns immediately without reading input or exiting the JVM.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;
        private static final int DEFAULT_SEED = 123456789L;
        private static final int BOARD_SIZE = 4;
        
        public Game() {
            // Initializes a 4x4 board of zeros, score 0, spawnEnabled true. Seeds PRNG with a fixed default seed (DEFAULT_SEED).
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }
        
        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return deepCopyBoard(board);
        }
        
        private int[][] deepCopyBoard(int[][] board) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copy[r] = board[r].clone();
            }
            return copy;
        }
        
        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }
        
        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean isLost() {
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (hasEmptyCells()) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                }
            }
            return true;
        }
        
        private boolean hasEmptyCells() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean moved = compressBoard(dir);
            if (moved) {
                score += mergeTiles(dir);
                compressBoard(dir);
                if (spawnEnabled) {
                    spawn();
                }
            }
            return moved;
        }
        
        private boolean compressBoard(Direction dir) {
            switch (dir) {
                case UP:
                    return compressUp();
                case DOWN:
                    return compressDown();
                case LEFT:
                    return compressLeft();
                case RIGHT:
                    return compressRight();
                default:
                    return false;
            }
        }
        
        private boolean mergeTiles(Direction dir) {
            switch (dir) {
                case UP:
                    return mergeUp();
                case DOWN:
                    return mergeDown();
                case LEFT:
                    return mergeLeft();
                case RIGHT:
                    return mergeRight();
                default:
                    return 0;
            }
        }
        
        private boolean compressUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    int i = r;
                    while (i + 1 < BOARD_SIZE && board[i + 1][c] == 0) {
                        swapTiles(i, i + 1, c);
                        i++;
                        moved = true;
                    }
                }
            }
            return moved;
        }
        
        private boolean compressDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    int i = r;
                    while (i > 0 && board[i - 1][c] == 0) {
                        swapTiles(i - 1, i, c);
                        i--;
                        moved = true;
                    }
                }
            }
            return moved;
        }
        
        private boolean compressLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    int i = c;
                    while (i + 1 < BOARD_SIZE && board[r][i + 1] == 0) {
                        swapTiles(r, i + 1, i);
                        i++;
                        moved = true;
                    }
                }
            }
            return moved;
        }
        
        private boolean compressRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    int i = c;
                    while (i > 0 && board[r][i - 1] == 0) {
                        swapTiles(r, i - 1, i);
                        i--;
                        moved = true;
                    }
                }
            }
            return moved;
        }
        
        private int mergeUp() {
            int addedScore = 0;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] != 0 && board[r][c] == board[r + 1][c]) {
                        board[r][c] += board[r + 1][c];
                        board[r + 1][c] = 0;
                        addedScore += board[r][c];
                        r++;
                    }
                }
            }
            return addedScore;
        }
        
        private int mergeDown() {
            int addedScore = 0;
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    if (board[r][c] != 0 && board[r][c] == board[r - 1][c]) {
                        board[r][c] += board[r - 1][c];
                        board[r - 1][c] = 0;
                        addedScore += board[r][c];
                        r--;
                    }
                }
            }
            return addedScore;
        }
        
        private int mergeLeft() {
            int addedScore = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] != 0 && board[r][c] == board[r][c + 1]) {
                        board[r][c] += board[r][c + 1];
                        board[r][c + 1] = 0;
                        addedScore += board[r][c];
                        c++;
                    }
                }
            }
            return addedScore;
        }
        
        private int mergeRight() {
            int addedScore = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    if (board[r][c] != 0 && board[r][c] == board[r][c - 1]) {
                        board[r][c] += board[r][c - 1];
                        board[r][c - 1] = 0;
                        addedScore += board[r][c];
                        c--;
                    }
                }
            }
            return addedScore;
        }
        
        private void swapTiles(int row1, int row2, int col) {
            int temp = board[row1][col];
            board[row1][col] = board[row2][col];
            board[row2][col] = temp;
        }
        
        private void swapTiles(int row, int col1, int col2) {
            int temp = board[row][col1];
            board[row][col1] = board[row][col2];
            board[row][col2] = temp;
        }
        
        private void spawn() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyPositions.isEmpty()) {
                Collections.shuffle(emptyPositions, rng);
                int index = emptyPositions.get(0);
                int row = index / BOARD_SIZE;
                int col = index % BOARD_SIZE;
                board[row][col] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }
        
        public void reset() {
            // Resets to initial deterministic state: clears board, sets score 0, spawnEnabled true, re-seeds PRNG to the default seed.
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }
        
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }
    
    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}