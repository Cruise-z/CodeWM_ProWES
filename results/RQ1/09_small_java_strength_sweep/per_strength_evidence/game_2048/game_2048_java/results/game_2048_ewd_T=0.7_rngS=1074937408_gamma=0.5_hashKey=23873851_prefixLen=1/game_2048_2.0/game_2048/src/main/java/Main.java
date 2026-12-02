import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        Game game = new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int WIN_TILE_VALUE = 2048;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            rng = new Random(DEFAULT_SEED);
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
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
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile >= WIN_TILE_VALUE) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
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
            boolean boardChanged = !areBoardsEqual(originalBoard, getBoard());
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
        }

        public void reset() {
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[i][j] = 0;
                }
            }
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int[] emptyCells = new int[BOARD_SIZE * BOARD_SIZE];
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[emptyCount++] = i * BOARD_SIZE + j;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int spawnRow = emptyCells[spawnIndex] / BOARD_SIZE;
            int spawnCol = emptyCells[spawnIndex] % BOARD_SIZE;
            board[spawnRow][spawnCol] = spawnValue;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                int[] mergedColumn = mergeTiles(column);
                insertColumn(mergedColumn, col);
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = extractColumn(col);
                reverseArray(column);
                int[] mergedColumn = mergeTiles(column);
                reverseArray(mergedColumn);
                insertColumn(mergedColumn, col);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] mergedRow = mergeTiles(board[row]);
                System.arraycopy(mergedRow, 0, board[row], 0, BOARD_SIZE);
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                reverseArray(board[row]);
                int[] mergedRow = mergeTiles(board[row]);
                reverseArray(mergedRow);
                System.arraycopy(mergedRow, 0, board[row], 0, BOARD_SIZE);
            }
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
            return tempGame.move(dir);
        }

        private int[] extractColumn(int col) {
            int[] column = new int[BOARD_SIZE];
            for (int row = 0; row < BOARD_SIZE; row++) {
                column[row] = board[row][col];
            }
            return column;
        }

        private void insertColumn(int[] column, int col) {
            for (int row = 0; row < BOARD_SIZE; row++) {
                board[row][col] = column[row];
            }
        }

        private void reverseArray(int[] arr) {
            int left = 0;
            int right = arr.length - 1;
            while (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }

        private int[] mergeTiles(int[] tiles) {
            int[] merged = new int[BOARD_SIZE];
            int position = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                if (tiles[i] != 0) {
                    if (i < BOARD_SIZE - 1 && tiles[i] == tiles[i + 1]) {
                        merged[position++] = tiles[i] * 2;
                        score += tiles[i] * 2;
                        i++; // Skip the next tile since it's merged
                    } else {
                        merged[position++] = tiles[i];
                    }
                }
            }
            return merged;
        }

        private boolean areBoardsEqual(int[][] board1, int[][] board2) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board1[i][j] != board2[i][j]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public enum Direction {
            UP, DOWN, LEFT, RIGHT
        }
    }
}