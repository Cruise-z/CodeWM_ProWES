import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            int[][] newBoard = new int[BOARD_SIZE][BOARD_SIZE];

            switch (dir) {
                case UP:
                    for (int col = 0; col < BOARD_SIZE; col++) {
                        int[] column = new int[BOARD_SIZE];
                        for (int row = 0; row < BOARD_SIZE; row++) {
                            column[row] = board[row][col];
                        }
                        int[] mergedColumn = merge(column);
                        for (int row = 0; row < BOARD_SIZE; row++) {
                            newBoard[row][col] = mergedColumn[row];
                        }
                        boardChanged = boardChanged || !Arrays.equals(column, mergedColumn);
                    }
                    break;
                case DOWN:
                    for (int col = 0; col < BOARD_SIZE; col++) {
                        int[] column = new int[BOARD_SIZE];
                        for (int row = 0; row < BOARD_SIZE; row++) {
                            column[row] = board[BOARD_SIZE - 1 - row][col];
                        }
                        int[] mergedColumn = merge(column);
                        for (int row = 0; row < BOARD_SIZE; row++) {
                            newBoard[BOARD_SIZE - 1 - row][col] = mergedColumn[row];
                        }
                        boardChanged = boardChanged || !Arrays.equals(column, mergedColumn);
                    }
                    break;
                case LEFT:
                    for (int row = 0; row < BOARD_SIZE; row++) {
                        int[] mergedRow = merge(board[row]);
                        newBoard[row] = mergedRow;
                        boardChanged = boardChanged || !Arrays.equals(board[row], mergedRow);
                    }
                    break;
                case RIGHT:
                    for (int row = 0; row < BOARD_SIZE; row++) {
                        int[] reversedRow = new int[BOARD_SIZE];
                        for (int col = 0; col < BOARD_SIZE; col++) {
                            reversedRow[col] = board[row][BOARD_SIZE - 1 - col];
                        }
                        int[] mergedRow = merge(reversedRow);
                        for (int col = 0; col < BOARD_SIZE; col++) {
                            newBoard[row][BOARD_SIZE - 1 - col] = mergedRow[col];
                        }
                        boardChanged = boardChanged || !Arrays.equals(reversedRow, mergedRow);
                    }
                    break;
            }

            if (boardChanged) {
                board = newBoard;
                if (spawnEnabled) {
                    spawnTile();
                }
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int currentEmptyIndex = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyIndex == index) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmptyIndex++;
                    }
                }
            }
        }

        private int[] merge(int[] line) {
            // Compresses and merges a line.
            int[] compressed = new int[line.length];
            int compressedIndex = 0;
            for (int cell : line) {
                if (cell != 0) {
                    compressed[compressedIndex++] = cell;
                }
            }

            int[] merged = new int[line.length];
            for (int i = 0; i < compressed.length - 1; i++) {
                if (compressed[i] == compressed[i + 1]) {
                    merged[i] = compressed[i] * 2;
                    score += merged[i];
                    i++; // Skip the next cell as it's merged
                } else {
                    merged[i] = compressed[i];
                }
            }
            if (compressed.length > 0) {
                merged[compressed.length - 1] = compressed[compressed.length - 1];
            }

            return merged;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible.
            int[][] tempBoard = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            Game tempGame = new Game();
            tempGame.board = tempBoard;
            tempGame.spawnEnabled = false;
            return tempGame.move(dir);
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}