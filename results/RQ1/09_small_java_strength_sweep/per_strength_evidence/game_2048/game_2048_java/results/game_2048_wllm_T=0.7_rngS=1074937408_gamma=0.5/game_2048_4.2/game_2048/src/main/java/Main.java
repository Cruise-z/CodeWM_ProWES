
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
                        board[r] = currentRow.clone();
                        moved = true;
                    }
                }
            } else {
                int[][] transposedBoard = transposeBoard(board);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    int[] currentRow = transposedBoard[r].clone();
                    if (moveTiles(currentRow, dir)) {
                        transposedBoard[r] = currentRow.clone();
                        board = transposeBoard(transposedBoard);
                        moved = true;
                    }
                }
            }
            return moved;
        }
        
        private int[][] transposeBoard(int[][] board) {
            int[][] transposed = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    transposed[c][r] = board[r][c];
                }
            }
            return transposed;
        }
        
        private boolean move(Direction dir) {
            if (isWon() || isLost()) {
                return false;
            }
            boolean moved = false;
            if (dir == Direction.LEFT || dir == Direction.RIGHT) {
                moved |= moveRowCol(true, dir);
            } else if (dir == Direction.UP || dir == Direction.DOWN) {
                moved |= moveRowCol(false, dir);
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }
        
        private boolean isBoardFull() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }
        
        private boolean hasAdjacentEqualCells() {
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
        
        private boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }
        
        private boolean isLost() {
            return isBoardFull() && !hasAdjacentEqualCells();
        }
        
        private int[][] getBoard() {
            return deepCopyOfMatrix(board);
        }
        
        private int[][] deepCopyOfMatrix(int[][] matrix) {
            if (matrix == null) return null;
            int[][] copy = new int[matrix.length][matrix[0].length];
            for (int r = 0; r < matrix.length; r++) {
                System.arraycopy(matrix[r], 0, copy[r], 0, matrix[r].length);
            }
            return copy;
        }
        
        private int getScore() {
            return score;
        }
        
        private void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }
        
        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board dimensions must be 4x4.");
            }
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, board[r].length);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }
    
    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}