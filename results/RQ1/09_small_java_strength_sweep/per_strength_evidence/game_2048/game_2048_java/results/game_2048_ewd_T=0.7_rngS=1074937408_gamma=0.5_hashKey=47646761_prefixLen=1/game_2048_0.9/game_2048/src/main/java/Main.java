
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score (sum of merged tile values across all moves).
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048 (win condition).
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
            // Returns true when no moves are possible: no zero cells and no adjacent equal tiles horizontally or vertically.
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return false;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            int[][] originalBoard = getBoard();
            switch (dir) {
                case UP:
                    moveUp();
                    break;
                case DOWN:
                    moveDown();
                    break;
                case LEFT:
                    moveLeft();
                    break;
                case RIGHT:
                    moveRight();
                    break;
            }
            boolean boardChanged = !Arrays.deepEquals(originalBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] mergedColumn = merge(column);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = mergedColumn[row];
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] mergedColumn = merge(column);
                for (int row = 0; row < 4; row++) {
                    board[3 - row][col] = mergedColumn[row];
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                int[] mergedRow = merge(board[row]);
                board[row] = mergedRow;
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                int[] reversedRow = new int[4];
                for (int col = 0; col < 4; col++) {
                    reversedRow[col] = board[row][3 - col];
                }
                int[] mergedRow = merge(reversedRow);
                for (int col = 0; col < 4; col++) {
                    board[row][3 - col] = mergedRow[col];
                }
            }
        }

        private int[] merge(int[] line) {
            int[] mergedLine = new int[4];
            int pos = 0;
            int lastTile = -1;
            for (int tile : line) {
                if (tile != 0) {
                    if (lastTile == -1) {
                        lastTile = tile;
                    } else {
                        if (lastTile == tile) {
                            mergedLine[pos++] = 2 * tile;
                            score += 2 * tile;
                            lastTile = -1;
                        } else {
                            mergedLine[pos++] = lastTile;
                            lastTile = tile;
                        }
                    }
                }
            }
            if (lastTile != -1) {
                mergedLine[pos++] = lastTile;
            }
            return mergedLine;
        }

        private void spawnTile() {
            // Collect empty cells in row-major order.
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
            int spawnIndex = rng.nextInt(emptyCount);
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        count++;
                    }
                }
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
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}