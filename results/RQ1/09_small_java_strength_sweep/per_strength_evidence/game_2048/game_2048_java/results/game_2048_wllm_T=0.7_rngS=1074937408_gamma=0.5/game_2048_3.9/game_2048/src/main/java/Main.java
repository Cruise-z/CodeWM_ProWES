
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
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
                int index = rng.nextInt(emptyPositions.size());
                int position = emptyPositions.get(index);
                int row = position / BOARD_SIZE;
                int col = position % BOARD_SIZE;
                board[row][col] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }
        
        private boolean moveTiles(int[] row, Direction dir) {
            if (dir == Direction.LEFT || dir == Direction.UP) {
                return shiftLeft(row);
            } else if (dir == Direction.RIGHT || dir == Direction.DOWN) {
                return shiftRight(row);
            }
            return false;
        }
        
        private boolean shiftLeft(int[] row) {
            boolean moved = false;
            for (int i = 0; i < row.length - 1; i++) {
                if (row[i] == 0) {
                    for (int j = i + 1; j < row.length; j++) {
                        if (row[j] > 0) {
                            row[i] = row[j];
                            row[j] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
                if (i + 1 < row.length && row[i] == row[i + 1]) {
                    row[i] += row[i + 1];
                    score += row[i];
                    row[i + 1] = 0;
                    moved = true;
                }
            }
            return moved;
        }
        
        private boolean shiftRight(int[] row) {
            reverseArray(row);
            boolean moved = shiftLeft(row);
            reverseArray(row);
            return moved;
        }
        
        private void reverseArray(int[] array) {
            for (int i = 0; i < array.length / 2; i++) {
                int temp = array[i];
                array[i] = array[array.length - 1 - i];
                array[array.length - 1 - i] = temp;
            }
        }
        
        private boolean moveRowCol(boolean row, Direction dir) {
            boolean moved = false;
            if (row) {
                for (int r = 0; r < BOARD_SIZE; r++) {
                    int[] currentRow = board[r].clone();
                    if (moveTiles(currentRow, dir)) {
                        board[r] = currentRow;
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
                        board[r][c] = currentCol[r];
                        moved = true;
                    }
                }
            }
            return moved;
        }
    
        private boolean moveTiles(Direction dir) {
            switch (dir) {
                case LEFT:
                    return moveRowCol(true, Direction.LEFT);
                case RIGHT:
                    return moveRowCol(true, Direction.RIGHT);
                case UP:
                    return moveRowCol(false, Direction.UP);
                case DOWN:
                    return moveRowCol(false, Direction.DOWN);
                default:
                    return false;
            }
        }
    
        public int[][] getBoard() {
            return copyDeep(board);
        }
    
        private int[][] copyDeep(int[][] boardToCopy) {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(boardToCopy[r], 0, copiedBoard[r], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }
    
        public int getScore() {
            return score;
        }
    
        private boolean checkForMerge() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }
    
        private boolean checkForEmptyTiles() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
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
    
        public boolean isLost() {
            return !checkForEmptyTiles() && !checkForMerge();
        }
    
        private boolean moveImpl(Direction dir) {
            if (moveTiles(dir)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }
    
        public boolean move(Direction dir) {
            return moveImpl(dir);
        }
    
        private boolean resetImpl() {
            if (board == null) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
            return true;
        }
    
        public void reset() {
            resetImpl();
        }
    
        private boolean setFixtureImpl(int[][] boardToSet, boolean enableSpawn) {
            if (boardToSet == null || boardToSet.length != BOARD_SIZE) {
                return false;
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                if (boardToSet[r].length != BOARD_SIZE) {
                    return false;
                }
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(boardToSet[r], 0, board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enableSpawn;
            return true;
        }
    
        public void setBoardFixture(int[][] boardToSet, boolean enableSpawn) {
            setFixtureImpl(boardToSet, enableSpawn);
        }
    }
    
    public static enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }
}