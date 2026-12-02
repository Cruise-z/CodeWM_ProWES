
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Construct a new Game with default deterministic seed and return immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int DEFAULT_SEED = 123456789L;
        private static final int SPAWN_VALUE_PROBABILITY = 10; // 1/10 chance for value 4

        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            return deepCopyBoard(board);
        }

        public int getScore() {
            return score;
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c])
                            || (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = deepCopyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(column, newColumn);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[r][c] = newColumn[r];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int[] column = new int[BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    column[r] = board[BOARD_SIZE - 1 - r][c];
                }
                int[] newColumn = compressAndMerge(column);
                changed |= !Arrays.equals(column, newColumn);
                for (int r = 0; r < BOARD_SIZE; r++) {
                    board[BOARD_SIZE - 1 - r][c] = newColumn[r];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                System.arraycopy(board[r], 0, row, 0, BOARD_SIZE);
                int[] newRow = compressAndMerge(row);
                changed |= !Arrays.equals(row, newRow);
                System.arraycopy(newRow, 0, board[r], 0, BOARD_SIZE);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                for (int c = 0; c < BOARD_SIZE; c++) {
                    row[c] = board[r][BOARD_SIZE - 1 - c];
                }
                int[] newRow = compressAndMerge(row);
                changed |= !Arrays.equals(row, newRow);
                for (int c = 0; c < BOARD_SIZE; c++) {
                    board[r][BOARD_SIZE - 1 - c] = newRow[c];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] arr) {
            int[] compressed = new int[BOARD_SIZE];
            int index = 0;
            for (int value : arr) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            for (index = 0; index < BOARD_SIZE - 1; index++) {
                if (compressed[index] == compressed[index + 1]) {
                    compressed[index] += compressed[index + 1];
                    compressed[index + 1] = 0;
                    score += compressed[index];
                    index++; // Skip the next cell as it's merged
                }
            }
            return compressed;
        }

        private void spawnTile() {
            int emptyCount = countEmptyTiles();
            if (emptyCount == 0) {
                return;
            }
            int emptyIndex = rng.nextInt(emptyCount);
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (emptyIndex == 0) {
                            board[r][c] = (rng.nextInt(SPAWN_VALUE_PROBABILITY) == 0) ? 4 : 2;
                            return;
                        }
                        emptyIndex--;
                    }
                }
            }
        }

        private int countEmptyTiles() {
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private int[][] deepCopyBoard(int[][] board) {
            int[][] newBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, newBoard[r], 0, BOARD_SIZE);
            }
            return newBoard;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}