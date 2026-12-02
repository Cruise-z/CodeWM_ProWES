import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {

        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final Random rng = new Random(DEFAULT_SEED);
        private final int[][] board = new int[BOARD_SIZE][BOARD_SIZE];
        private int score;
        private boolean spawnEnabled;

        public Game() {
            reset();
        }

        public int[][] getBoard() {
            // Return a deep copy of the board to prevent mutation outside the class
            int[][] boardCopy = new int[board.length][];
            for (int i = 0; i < board.length; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], board[i].length);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isEmptyCellsAvailable()) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    for (int col = 0; col < BOARD_SIZE; col++) {
                        if (canTileMove(row, col)) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            if (!canMove(dir)) {
                return false;
            }
            performMove(dir);
            score += mergeTiles(dir);
            compressTiles(dir);
            if (spawnEnabled) {
                spawnTile();
            }
            return true;
        }

        public void reset() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                Arrays.fill(board[row], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                System.arraycopy(board[row], 0, this.board[row], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyTiles = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        emptyTiles.add(new int[]{row, col});
                    }
                }
            }
            if (!emptyTiles.isEmpty()) {
                int index = rng.nextInt(emptyTiles.size());
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int[] tile = emptyTiles.get(index);
                board[tile[0]][tile[1]] = value;
            }
        }

        private boolean canMove(Direction dir) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (!isEmpty(row, col)) {
                        if (canTileMove(row, col)) {
                            switch (dir) {
                                case LEFT:
                                    return canMoveLeft(row, col);
                                case RIGHT:
                                    return canMoveRight(row, col);
                                case UP:
                                    return canMoveUp(row, col);
                                case DOWN:
                                    return canMoveDown(row, col);
                                default:
                                    return false;
                            }
                        }
                    }
                }
            }
            return false;
        }

        private void performMove(Direction dir) {
            compressTiles(dir);
            mergeTiles(dir);
            compressTiles(dir);
        }

        private int mergeTiles(Direction dir) {
            int mergedScore = 0;
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE - 1; col++) {
                    if (!isEmpty(row, col)) {
                        switch (dir) {
                            case LEFT:
                                if (!isEmpty(row, col + 1) && board[row][col] == board[row][col + 1]) {
                                    board[row][col] *= 2;
                                    mergedScore += board[row][col];
                                    board[row][col + 1] = 0;
                                }
                                break;
                            case RIGHT:
                                if (!isEmpty(row, col - 1) && board[row][col] == board[row][col - 1]) {
                                    board[row][col] *= 2;
                                    mergedScore += board[row][col];
                                    board[row][col - 1] = 0;
                                }
                                break;
                            case UP:
                                if (!isEmpty(row + 1, col) && board[row][col] == board[row + 1][col]) {
                                    board[row][col] *= 2;
                                    mergedScore += board[row][col];
                                    board[row + 1][col] = 0;
                                }
                                break;
                            case DOWN:
                                if (!isEmpty(row - 1, col) && board[row][col] == board[row - 1][col]) {
                                    board[row][col] *= 2;
                                    mergedScore += board[row][col];
                                    board[row - 1][col] = 0;
                                }
                                break;
                        }
                    }
                }
            }
            return mergedScore;
        }

        private void compressTiles(Direction dir) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastNonZeroIndex = 0; // Index to track next available cell
                switch (dir) {
                    case LEFT:
                        lastNonZeroIndex = 0; // Start from the leftmost column for left move
                        compressRow(row, dir, lastNonZeroIndex);
                        break;
                    case RIGHT:
                        lastNonZeroIndex = BOARD_SIZE - 1; // Start from the rightmost column for right move
                        compressRow(row, dir, lastNonZeroIndex);
                        break;
                    case UP:
                        lastNonZeroIndex = 0; // Start from the topmost row for up move
                        compressColumn(col -> compressRow(row, dir, lastNonZeroIndex++));
                        break;
                    case DOWN:
                        lastNonZeroIndex = BOARD_SIZE - 1; // Start from the bottommost row for down move
                        compressColumn(col -> compressRow(row, dir, lastNonZeroIndex--));
                        break;
                }
            }
        }

        private void compressRow(int row, Direction dir, int lastNonZeroIndex) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int index = (dir == Direction.RIGHT || dir == Direction.DOWN) ? BOARD_SIZE - 1 - col : col;
                if (!isEmpty(row, index) && board[row][index] != 0) {
                    if (board[row][lastNonZeroIndex] == 0 || lastNonZeroIndex == index) {
                        board[row][lastNonZeroIndex] = board[row][index];
                    } else {
                        board[row][lastNonZeroIndex] = board[row][index];
                        lastNonZeroIndex += (dir == Direction.RIGHT || dir == Direction.DOWN) ? -1 : 1;
                        board[row][index] = 0; // Move to last non-zero location and reset current
                    }
                }
            }
            // Clean up trailing zeros after moving
            if (dir == Direction.RIGHT || dir == Direction.DOWN) {
                for (int col = 0; col < lastNonZeroIndex; col++) {
                    board[row][col] = 0; // Clear extra cells to zero
                }
            } else {
                for (int col = BOARD_SIZE - 1; col > lastNonZeroIndex; col--) {
                    board[row][col] = 0; // Clear extra cells to zero
                }
            }
        }

        private void compressColumn(Runnable action) {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastNonZeroRow = 0; // Initialize for the topmost non-zero tile
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (!isEmpty(row, col)) {
                        board[lastNonZeroRow][col] = board[row][col];
                        if (lastNonZeroRow != row) {
                            board[row][col] = 0; // Move to last non-zero location and reset current
                        }
                        lastNonZeroRow += (action.equals(Direction.DOWN)) ? 1 : 0; // Adjust index
                    }
                }
                for (int row = BOARD_SIZE - 1; row >= lastNonZeroRow + (action.equals(Direction.DOWN) ? 0 : 1); row--) {
                    board[row][col] = 0; // Clear extra cells to zero
                }
            }
            if (action.equals(Direction.DOWN)) {
                for (int row = 0; row <= lastNonZeroRow; row++) {
                    board[row][col] = 0; // Clear extra cells to zero
                }
            } else {  // Action equals Up
                for (int row = BOARD_SIZE - 1; row >= lastNonZeroRow + (action.equals(Direction.DOWN) ? 0 : 0); row--) {
                    board[row][col] = 0; // Clear extra cells to zero
                }
            }
            // Perform action to compress row/column accordingly
            action.run(); // Run the compression function for the row/column
        }

        private boolean canMoveUp(int row, int col) {
            if (!isEmpty(row - 1, col)) {
                if (board[row][col] == board[row - 1][col]) return true; // Same value
                if (board[row - 1][col] == 0) return true; // Adjacent cell is zero
            }
            return false;
        }

        private boolean canMoveRight(int row, int col) {
            if (!isEmpty(row, col + 1)) {
                if (board[row][col] == board[row][col + 1]) return true; // Same value
                if (board[row][col + 1] == 0) return true; // Adjacent cell is zero
            }
            return false;
        }

        private boolean canMoveDown(int row, int col) {
            if (!isEmpty(row + 1, col)) {
                if (board[row][col] == board[row + 1][col]) return true; // Same value
                if (board[row + 1][col] == 0) return true; // Adjacent cell is zero
            }
            return false;
        }

        private boolean canMoveLeft(int row, int col) {
            if (!isEmpty(row, col - 1)) {
                if (board[row][col] == board[row][col - 1]) return true; // Same value
                if (board[row][col - 1] == 0) return true; // Adjacent cell is zero
            }
            return false;
        }

        private boolean canTileMove(int row, int col) {
            if (!isEmpty(row, col)) {
                if (!isEmpty(row + 1, col)) {
                    if (board[row][col] == board[row + 1][col] || board[row + 1][col] == 0) return true; // Same value
                }
                if (!isEmpty(row - 1, col)) {
                    if (board[row][col] == board[row - 1][col] || board[row - 1][col] == 0) return true; // Same value
                }
                if (!isEmpty(row, col + 1)) {
                    if (board[row][col] == board[row][col + 1] || board[row][col + 1] == 0) return true; // Same value
                }
                if (!isEmpty(row, col - 1)) {
                    if (board[row][col] == board[row][col - 1] || board[row][col - 1] == 0) return true; // Same value
                }
            }
            return false;
        }

        private boolean isEmpty(int row, int col) {
            if (row < 0 || col < 0 || row >= BOARD_SIZE || col >= BOARD_SIZE) return true; // Check boundaries
            if (board[row][col] == 0) return true; // Check if the cell value is zero
            return false;
        }

        private boolean isEmptyCellsAvailable() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) return true; // Check if the cell value is zero
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}