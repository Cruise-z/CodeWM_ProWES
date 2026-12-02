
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
        
        private static final int DEFAULT_SIZE = 4;
        private static final int DEFAULT_SEED = 123456789L;
        
        // Initializes the game board
        public Game() {
            board = new int[DEFAULT_SIZE][DEFAULT_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }
        
        // Gets a defensive deep copy of the board
        public int[][] getBoard() {
            return deepCopyOfMatrix(board);
        }
        
        // Gets the current score of the game
        public int getScore() {
            return score;
        }
        
        // Checks if the game has been won
        public boolean isWon() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        // Checks if the game has been lost
        public boolean isLost() {
            if (isMovePossible()) {
                return false;
            }
            return true;
        }
        
        // Moves the tiles in a particular direction
        public boolean move(Direction dir) {
            int[][] tempBoard = deepCopyOfMatrix(board);
            switch (dir) {
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    rotateClockwise();
                    rotateClockwise();
                    moveLeft();
                    rotateClockwise();
                    rotateClockwise();
                    break;
                case UP:
                    rotateClockwise();
                    moveLeft();
                    rotateClockwise();
                    rotateClockwise();
                    rotateClockwise();
                    break;
                case DOWN:
                    rotateClockwise();
                    rotateClockwise();
                    rotateClockwise();
                    moveLeft();
                    rotateClockwise();
                    break;
            }
            if (!Arrays.deepEquals(board, tempBoard)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }
        
        // Resets the game board
        public void reset() {
            board = new int[DEFAULT_SIZE][DEFAULT_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawnTile();
            }
        }
        
        // Sets up a board for testing purposes
        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != DEFAULT_SIZE || board[0].length != DEFAULT_SIZE) {
                throw new IllegalArgumentException("Invalid board size");
            }
            this.board = deepCopyOfMatrix(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    
        // Helper method to rotate the board clockwise
        private void rotateClockwise() {
            int[][] tempBoard = deepCopyOfMatrix(board);
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    board[r][c] = tempBoard[board.length - c - 1][r];
                }
            }
        }
    
        // Helper method to compress the board towards left for a move
        private boolean moveLine(List<Integer> line) {
            List<Integer> nonZeroValues = new ArrayList<>(line.size());
            for (int num : line) {
                if (num != 0) nonZeroValues.add(num);
            }
            Collections.addAll(nonZeroValues, Collections.nCopies(line.size() - nonZeroValues.size(), 0));
            for (int k = nonZeroValues.size() - 2; k >= 0; k--) {
                if (nonZeroValues.get(k).equals(nonZeroValues.get(k + 1))) {
                    int sum = nonZeroValues.get(k) + nonZeroValues.get(k + 1);
                    nonZeroValues.set(k, sum);
                    score += sum;
                    nonZeroValues.set(k + 1, 0);
                }
            }
            List<Integer> compressedNonZeroValues = new ArrayList<>(line.size());
            for (int num : nonZeroValues) {
                if (num != 0) compressedNonZeroValues.add(num);
            }
            Collections.addAll(compressedNonZeroValues, Collections.nCopies(line.size() - compressedNonZeroValues.size(), 0));
            return !compressedNonZeroValues.equals(line);  
        }
    
        // Helper method to handle a left move
        private boolean moveLeft() {
            List<Integer> nonChangedLines = new ArrayList<>(DEFAULT_SIZE);
            for (int r = 0; r < board.length; r++) {
                if (moveLine(Arrays.asList(board[r]))) {
                    board[r] = nonChangedLines.stream().mapToInt(i -> i.intValue()).toArray();
                    return true;   
                };
            }
            return false;
        }
    
        // Helper method to check for any available moves
        private boolean isMovePossible() {
            for (int r = 0; r < board.length; r++) {
                if (moveLine(Arrays.asList(board[r]))) {
                    return true;   
                };
            }
            rotateClockwise();
            for (int r = 0; r < board.length; r++) {
                if (moveLine(Arrays.asList(board[r]))) {
                    return true;   
                };
            }
            rotateClockwise();
            rotateClockwise();
            for (int r = 0; r < board.length; r++) {
                if (moveLine(Arrays.asList(board[r]))) {
                    return true;   
                };
            }
            rotateClockwise();
            rotateClockwise();
            rotateClockwise();
            return false;
        }
    
        // Helper method to spawn a new tile
        private void spawnTile() {
            List<Integer> freeSpaces = new ArrayList<>(DEFAULT_SIZE * DEFAULT_SIZE);
            for (int r = 0; r < board.length; r++)
                for (int c = 0; c < board[r].length; c++) 
                    if (board[r][c] == 0) freeSpaces.add(r * 4 + c);
            if (!freeSpaces.isEmpty()) {
                Integer posToPlace = freeSpaces.get(rng.nextInt(freeSpaces.size()));
                Integer valToAdd = (rng.nextInt(10) == 0) ? Integer.valueOf(4): Integer.valueOf(2);  
                board[posToPlace/4][posToPlace%4] += valToAdd;
            }
        }
    
        // Helper method to create a deep copy of matrix
        private int[][] deepCopyOfMatrix(int[][] matrix) {
            return Arrays.stream(matrix).map(arr -> arr.clone()).toArray(arr -> new int[matrix.length][]);
        }
    }
    
    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}