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
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (!isEmptySpaceAvailable()) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    for (int col = 0; col < BOARD_SIZE; col++) {
                        if (canCombine(row, col)) {
                            return false;
                        }
                    }
                }
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = moveTiles(dir);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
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
            if (board.length != BOARD_SIZE) throw new IllegalArgumentException("Board must have 4 rows");
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (board[row].length != BOARD_SIZE) throw new IllegalArgumentException("Board must have 4 columns in each row");
            }
            for (int row = 0; row < BOARD_SIZE; row++) {
                System.arraycopy(board[row], 0, this.board[row], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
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
                int index = rng.nextInt(emptyCells.size());
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                int[] position = emptyCells.get(index);
                board[position[0]][position[1]] = value;
            }
        }

        private boolean isEmptySpaceAvailable() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canCombine(int row, int col) {
            if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) return true;
            if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) return true;
            if (col > 0 && board[row][col] == board[row][col - 1]) return true;
            if (row > 0 && board[row][col] == board[row - 1][col]) return true;
            return false;
        }

        private boolean moveTiles(Direction dir) {
            boolean moved = false;
            for (int attempt = 0; attempt < BOARD_SIZE; attempt++) {
                for (int row = 0; row < BOARD_SIZE; row++) {
                    for (int col = 0; col < BOARD_SIZE; col++) {
                        moved = moveSpecificTile(row, col, dir) || moved;
                    }
                }
            }
            return moved;
        }

        private boolean moveSpecificTile(int row, int col, Direction dir) {
            if (board[row][col] == 0) return false;
            int nextRow = row;
            int nextCol = col;
            switch (dir) {
                case LEFT:
                    nextCol = Math.max(nextCol - 1, 0);
                    break;
                case RIGHT:
                    nextCol = Math.min(nextCol + 1, BOARD_SIZE - 1);
                    break;
                case UP:
                    nextRow = Math.max(nextRow - 1, 0);
                    break;
                case DOWN:
                    nextRow = Math.min(nextRow + 1, BOARD_SIZE - 1);
                    break;
            }

            if (nextCol == col && nextRow == row) return false;

            if (board[nextRow][nextCol] == 0 || board[nextRow][nextCol] == board[row][col]) {
                board[nextRow][nextCol] += board[row][col];
                board[row][col] = 0;

                if (nextCol != col || nextRow != row) score += board[nextRow][nextCol];

                if (nextCol != col && board[nextRow][nextCol] == 0) return true; // Move again if we merged and still can go left/right

                if (nextRow != row && board[nextRow][nextCol] == 0) return true; // Move again if we merged and still can go up/down

                if (nextCol != col && nextCol - (nextCol == 0 ? 0 : 1) == 0) return true; // Move again if we are at the edge and we were moving left

                if (nextCol != col && nextCol + (nextCol == (BOARD_SIZE - 1) ? 0 : 1) == (BOARD_SIZE - 1)) return true; // Move again if we are at the edge and we were moving right

                if (nextRow != row && nextRow - (nextRow == 0 ? 0 : 1) == 0) return true; // Move again if we are at the edge and we were moving up

                if (nextRow != row && nextRow + (nextRow == (BOARD_SIZE - 1) ? 0 : 1) == (BOARD_SIZE - 1)) return true; // Move again if we are at the edge and we were moving down
            }

            return true; // We moved or combined, either way, return true
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}