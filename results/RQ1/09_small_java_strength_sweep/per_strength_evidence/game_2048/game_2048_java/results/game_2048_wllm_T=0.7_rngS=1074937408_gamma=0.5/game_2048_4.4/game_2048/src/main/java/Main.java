
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game and returns immediately without input or exit JVM.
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
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }
        
        private void spawnTile() {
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
                int pos = emptyPositions.get(0);
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[pos / BOARD_SIZE][pos % BOARD_SIZE] = value;
            }
        }
        
        public int[][] getBoard() {
            return copyBoard(this.board);
        }
        
        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copy[r] = board[r].clone();
            }
            return copy;
        }
        
        public int getScore() {
            return this.score;
        }
        
        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        private boolean isMovePossible() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        public boolean isLost() {
            return !isMovePossible();
        }
        
        private boolean moveTiles(int[] row, Direction dir) {
            List<Integer> nonZeroValues = new ArrayList<>();
            for (int num : row) {
                if (num != 0) {
                    nonZeroValues.add(num);
                }
            }
            
            if (dir == Direction.LEFT) {
                mergeAndSlideLeft(nonZeroValues);
            } else if (dir == Direction.RIGHT) {
                mergeAndSlideRight(nonZeroValues);
            }
            
            if (nonZeroValues.size() < BOARD_SIZE) {
                while (nonZeroValues.size() < BOARD_SIZE) {
                    if (dir == Direction.LEFT) {
                        nonZeroValues.add(0);
                    } else if (dir == Direction.RIGHT) {
                        nonZeroValues.add(0, 0);
                    }
                }
            }
            
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (row[i] != nonZeroValues.get(i)) {
                    return true;    // Indicate board has changed
                }
            }
            return false;
        }
        
        private void mergeAndSlideLeft(List<Integer> nonZeroValues) {
            for (int i = 0; i < nonZeroValues.size() - 1; i++) {
                if (Objects.equals(nonZeroValues.get(i), nonZeroValues.get(i + 1))) {
                    int sum = nonZeroValues.get(i) + nonZeroValues.get(i + 1);
                    nonZeroValues.set(i, sum);
                    score += sum;    // Accumulate score on merging
                    nonZeroValues.remove(i + 1);   // Merge current pair and remove next
                }
            }
        }
        
        private void mergeAndSlideRight(List<Integer> nonZeroValues) {
            for (int i = nonZeroValues.size() - 2; i >= 0; i--) {
                if (Objects.equals(nonZeroValues.get(i), nonZeroValues.get(i + 1))) {
                    int sum = nonZeroValues.get(i) + nonZeroValues.get(i + 1);
                    nonZeroValues.set(i + 1, sum);
                    score += sum;    // Accumulate score on merging
                    nonZeroValues.remove(i);   // Merge current pair and remove previous
                }
            }
        }
        
        private boolean moveRowCol(boolean row, Direction dir) {
            boolean moved = false;
            if (row) {
                for (int r = 0; r < BOARD_SIZE; r++) {
                    int[] currentRow = board[r].clone();
                    if (moveTiles(currentRow, dir)) {
                        board[r] = currentRow.clone();
                        moved = true;
                    }
                }
            } else {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    int[] currentCol = new int[BOARD_SIZE];
                    for (int r = 0; r < BOARD_SIZE; r++) {
                        currentCol[r] = board[r][c];
                    }
                    if (moveTiles(currentCol, dir)) {
                        for (int r = 0; r < BOARD_SIZE; r++) {
                            board[r][c] = currentCol[r];
                        }
                        moved = true;
                    }
                }
            }
            return moved;
        }
    
        private boolean move(Direction dir) {
            switch (dir) {
                case LEFT:
                    return processMove(moveRowCol(true, Direction.LEFT));
                case RIGHT:
                    return processMove(moveRowCol(true, Direction.RIGHT));
                case UP:
                    return processMove(moveRowCol(false, Direction.UP));
                case DOWN:
                    return processMove(moveRowCol(false, Direction.DOWN));
                default:
                    return false;
            }
        }
    
        private boolean processMove(boolean moved) {
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }
    
        private void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            rng.setSeed(DEFAULT_SEED);
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }
    
        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board dimensions must match the game board size of 4x4.");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                this.board[r] = board[r].clone();
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
            // No spawn on setting fixture
        }
    }
    
    public static enum Direction { UP, DOWN, LEFT, RIGHT }
}