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
            // Return a deep copy of the board
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (canMerge(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = moveTiles(dir);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean isBoardFull() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int row, int col) {
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            return false;
        }

        private boolean moveTiles(Direction dir) {
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged |= moveUp();
                    break;
                case DOWN:
                    boardChanged |= moveDown();
                    break;
                case LEFT:
                    boardChanged |= moveLeft();
                    break;
                case RIGHT:
                    boardChanged |= moveRight();
                    break;
            }
            return boardChanged;
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                boardChanged |= mergeAndShiftTiles(nonZeroValues, col, true);
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                boardChanged |= mergeAndShiftTiles(nonZeroValues, col, false);
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                boardChanged |= mergeAndShiftTiles(nonZeroValues, row, true);
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                List<Integer> nonZeroValues = new ArrayList<>();
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                boardChanged |= mergeAndShiftTiles(nonZeroValues, row, false);
            }
            return boardChanged;
        }

        private boolean mergeAndShiftTiles(List<Integer> nonZeroValues, int index, boolean isRowBased) {
            if (nonZeroValues.isEmpty()) {
                return false;
            }

            List<Integer> mergedValues = new ArrayList<>();
            for (int i = 0; i < nonZeroValues.size(); i++) {
                if (i < nonZeroValues.size() - 1 && nonZeroValues.get(i).equals(nonZeroValues.get(i + 1))) {
                    mergedValues.add(nonZeroValues.get(i) * 2);
                    score += nonZeroValues.get(i) * 2;
                    i++; // Skip the next tile since it's merged
                } else {
                    mergedValues.add(nonZeroValues.get(i));
                }
            }

            if (!isRowBased) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][index] = 0;
                }
                for (int row = 0; row < mergedValues.size(); row++) {
                    board[row][index] = mergedValues.get(row);
                }
            } else {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    board[index][col] = 0;
                }
                for (int col = 0; col < mergedValues.size(); col++) {
                    board[index][col] = mergedValues.get(col);
                }
            }

            return nonZeroValues.size() != mergedValues.size();
        }

        private void spawnTile() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        emptyCells.add(new int[]{row, col});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] cellToSpawn = emptyCells.get(rng.nextInt(emptyCells.size()));
                board[cellToSpawn[0]][cellToSpawn[1]] = rng.nextInt(10) == 0 ? 4 : 2;
            }
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}