import java.util.Random;

public class Main {
    private Main() {}

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final double FOUR_SPAWN_PROBABILITY = 0.1;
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
            if (isEmptyCellAvailable()) {
                return false;
            }
            return !canMoveUp() && !canMoveDown() && !canMoveLeft() && !canMoveRight();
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
            int emptyCells = countEmptyCells();

            if (emptyCells == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = rng.nextDouble() < FOUR_SPAWN_PROBABILITY ? 4 : 2;

            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == spawnIndex) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean isEmptyCellAvailable() {
            return countEmptyCells() > 0;
        }

        private boolean moveUp() {
            return moveVertical(false);
        }

        private boolean moveDown() {
            return moveVertical(true);
        }

        private boolean moveVertical(boolean reverse) {
            boolean boardChanged = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int[] column = new int[BOARD_SIZE];
                for (int row = 0; row < BOARD_SIZE; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compressAndMerge(column, reverse);
                boardChanged |= arrayDiffers(column, compressedColumn);
                for (int row = 0; row < BOARD_SIZE; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            return moveHorizontal(false);
        }

        private boolean moveRight() {
            return moveHorizontal(true);
        }

        private boolean moveHorizontal(boolean reverse) {
            boolean boardChanged = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int[] compressedRow = compressAndMerge(board[row], reverse);
                boardChanged |= arrayDiffers(board[row], compressedRow);
                board[row] = compressedRow;
            }
            return boardChanged;
        }

        private boolean arrayDiffers(int[] arr1, int[] arr2) {
            if (arr1.length != arr2.length) {
                return true;
            }
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    return true;
                }
            }
            return false;
        }

        private int[] compressAndMerge(int[] arr, boolean reverse) {
            int[] compressed = new int[BOARD_SIZE];
            int index = reverse ? BOARD_SIZE - 1 : 0;
            int step = reverse ? -1 : 1;

            for (int i = 0; i < BOARD_SIZE; i++) {
                int current = reverse ? arr[BOARD_SIZE - 1 - i] : arr[i];
                if (current != 0) {
                    if (index - step >= 0 && index - step < BOARD_SIZE && compressed[index] == current) {
                        compressed[index] += current;
                        score += compressed[index];
                        index -= step;
                    } else {
                        compressed[index] = current;
                        if (reverse) {
                            index--;
                        } else {
                            index++;
                        }
                    }
                }
            }

            return compressed;
        }

        private boolean canMoveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0 && (board[row - 1][col] == 0 || board[row - 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = 0; row < BOARD_SIZE - 1; row++) {
                    if (board[row][col] != 0 && (board[row + 1][col] == 0 || board[row + 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0 && (board[row][col - 1] == 0 || board[row][col - 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE - 1; col++) {
                    if (board[row][col] != 0 && (board[row][col + 1] == 0 || board[row][col + 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}