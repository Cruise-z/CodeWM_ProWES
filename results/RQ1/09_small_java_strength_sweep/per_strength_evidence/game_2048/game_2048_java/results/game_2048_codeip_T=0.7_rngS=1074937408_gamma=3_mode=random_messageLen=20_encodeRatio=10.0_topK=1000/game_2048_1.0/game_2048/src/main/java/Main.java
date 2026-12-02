
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint: Constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], 4);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            // Returns true when no moves are possible
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction
            boolean boardChanged = false;
            int[][] oldBoard = getBoard();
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
            return !Arrays.deepEquals(oldBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a new tile in an empty cell
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compress(column);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != compressedColumn[row]) {
                        changed = true;
                    }
                    board[row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] reversedColumn = reverse(column);
                int[] compressedColumn = compress(reversedColumn);
                int[] newColumn = reverse(compressedColumn);
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != newColumn[row]) {
                        changed = true;
                    }
                    board[row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressedRow = compress(board[row]);
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != compressedRow[col]) {
                        changed = true;
                    }
                    board[row][col] = compressedRow[col];
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] reversedRow = reverse(board[row]);
                int[] compressedRow = compress(reversedRow);
                int[] newRow = reverse(compressedRow);
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != newRow[col]) {
                        changed = true;
                    }
                    board[row][col] = newRow[col];
                }
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[4];
            int pos = 0;
            for (int i = 0; i < 4; i++) {
                if (arr[i] != 0) {
                    if (pos > 0 && result[pos - 1] == arr[i]) {
                        result[pos - 1] *= 2;
                        score += result[pos - 1];
                    } else {
                        result[pos++] = arr[i];
                    }
                }
            }
            return result;
        }

        private int[] reverse(int[] arr) {
            int[] result = new int[4];
            for (int i = 0; i < 4; i++) {
                result[i] = arr[3 - i];
            }
            return result;
        }

        private boolean canMove() {
            // Checks if there are any possible moves
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}