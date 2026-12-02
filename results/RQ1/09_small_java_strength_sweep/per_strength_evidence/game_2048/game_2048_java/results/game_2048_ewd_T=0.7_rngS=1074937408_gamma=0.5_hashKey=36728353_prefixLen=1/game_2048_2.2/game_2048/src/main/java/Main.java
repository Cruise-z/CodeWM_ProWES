import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

## src/main/java/Main.java
public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (!isFull()) {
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
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a tile in an empty cell with a value of 2 or 4.
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                int[] pos = emptyCells.get(rng.nextInt(emptyCells.size()));
                board[pos[0]][pos[1]] = rng.nextInt(10) == 0 ? 4 : 2;
            }
        }

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int i, int j) {
            // Check if the current tile can merge with a neighbor.
            if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) return true;
            if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) return true;
            if (j > 0 && board[i][j] == board[i][j - 1]) return true;
            if (i > 0 && board[i][j] == board[i - 1][j]) return true;
            return false;
        }

        private boolean moveLine(int[] line) {
            boolean moved = false;
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (line[i] == 0) {
                    for (int j = i + 1; j < BOARD_SIZE; j++) {
                        if (line[j] != 0) {
                            line[i] = line[j];
                            line[j] = 0;
                            moved = true;
                            break;
                        }
                    }
                }
                if (i < BOARD_SIZE - 1 && line[i] == line[i + 1]) {
                    line[i] *= 2;
                    score += line[i];
                    line[i + 1] = 0;
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (moveLine(column)) {
                    for (int row = 0; row < BOARD_SIZE; row++) {
                        board[row][col] = column[row];
                    }
                    boardChanged = true;
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                if (moveLine(reverseArray(column))) {
                    for (int row = 0; row < BOARD_SIZE; row++) {
                        board[row][col] = column[BOARD_SIZE - 1 - row];
                    }
                    boardChanged = true;
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (moveLine(board[row])) {
                    boardChanged = true;
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                if (moveLine(reverseArray(board[row]))) {
                    board[row] = reverseArray(board[row]);
                    boardChanged = true;
                }
            }
            return boardChanged;
        }

        private int[] reverseArray(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[i] = array[array.length - 1 - i];
            }
            return reversed;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}