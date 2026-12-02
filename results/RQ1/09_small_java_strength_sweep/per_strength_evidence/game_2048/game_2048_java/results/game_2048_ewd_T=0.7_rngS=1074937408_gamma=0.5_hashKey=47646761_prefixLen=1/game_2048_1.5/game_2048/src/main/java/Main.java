
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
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
                    if (tile >= 2048) {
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
            int[][] originalBoard = deepCopy(board);
            boolean changed = false;

            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }

            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        private boolean canMove(Direction dir) {
            int[][] testBoard = deepCopy(board);
            Game testGame = new Game();
            testGame.board = testBoard;
            testGame.spawnEnabled = false;
            return testGame.move(dir);
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRowWithTile = -1;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (lastRowWithTile == -1 || board[lastRowWithTile][col] != board[row][col]) {
                            lastRowWithTile++;
                        }
                        if (lastRowWithTile != row) {
                            board[lastRowWithTile][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                        if (lastRowWithTile > 0 && board[lastRowWithTile][col] == board[lastRowWithTile - 1][col]) {
                            board[lastRowWithTile - 1][col] *= 2;
                            score += board[lastRowWithTile - 1][col];
                            board[lastRowWithTile][col] = 0;
                            lastRowWithTile--;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRowWithTile = BOARD_SIZE;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRowWithTile == BOARD_SIZE || board[lastRowWithTile][col] != board[row][col]) {
                            lastRowWithTile--;
                        }
                        if (lastRowWithTile != row) {
                            board[lastRowWithTile][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                        if (lastRowWithTile < BOARD_SIZE - 1 && board[lastRowWithTile][col] == board[lastRowWithTile + 1][col]) {
                            board[lastRowWithTile + 1][col] *= 2;
                            score += board[lastRowWithTile + 1][col];
                            board[lastRowWithTile][col] = 0;
                            lastRowWithTile++;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastColWithTile = -1;
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (lastColWithTile == -1 || board[row][lastColWithTile] != board[row][col]) {
                            lastColWithTile++;
                        }
                        if (lastColWithTile != col) {
                            board[row][lastColWithTile] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                        if (lastColWithTile > 0 && board[row][lastColWithTile] == board[row][lastColWithTile - 1]) {
                            board[row][lastColWithTile - 1] *= 2;
                            score += board[row][lastColWithTile - 1];
                            board[row][lastColWithTile] = 0;
                            lastColWithTile--;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastColWithTile = BOARD_SIZE;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastColWithTile == BOARD_SIZE || board[row][lastColWithTile] != board[row][col]) {
                            lastColWithTile--;
                        }
                        if (lastColWithTile != col) {
                            board[row][lastColWithTile] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                        if (lastColWithTile < BOARD_SIZE - 1 && board[row][lastColWithTile] == board[row][lastColWithTile + 1]) {
                            board[row][lastColWithTile + 1] *= 2;
                            score += board[row][lastColWithTile + 1];
                            board[row][lastColWithTile] = 0;
                            lastColWithTile++;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private void spawnTile() {
            int emptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int targetCellIndex = rng.nextInt(emptyCells);
            int value = rng.nextInt(10) == 0 ? 4 : 2;

            int counter = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (counter == targetCellIndex) {
                            board[r][c] = value;
                            return;
                        }
                        counter++;
                    }
                }
            }
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}