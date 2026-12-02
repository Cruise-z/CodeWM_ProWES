
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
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
                for (int cell : row) {
                    if (cell >= 2048) {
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return false;
                    }
                    if ((i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) ||
                        (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            int[][] prevBoard = deepCopy(board);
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
            return !Arrays.deepEquals(prevBoard, board);
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int spawnIndex = rng.nextInt(emptyCount);
                int current = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0) {
                            if (current == spawnIndex) {
                                board[i][j] = value;
                                return;
                            }
                            current++;
                        }
                    }
                }
            }
        }

        private void reset() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        private void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMove(Direction dir) {
            int[][] prevBoard = deepCopy(board);
            boolean result = move(dir);
            System.arraycopy(prevBoard, 0, board, 0, BOARD_SIZE);
            return result;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRowWithTile = -1;
                for (int row = 0; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (lastRowWithTile == -1 || board[lastRowWithTile][col] != board[row][col]) {
                            lastRowWithTile++;
                            if (lastRowWithTile != row) {
                                board[lastRowWithTile][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastRowWithTile][col] *= 2;
                            score += board[lastRowWithTile][col];
                            board[row][col] = 0;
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
                int lastRowWithTile = -1;
                for (int row = BOARD_SIZE - 1; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRowWithTile == -1 || board[lastRowWithTile][col] != board[row][col]) {
                            lastRowWithTile--;
                            if (lastRowWithTile != row) {
                                board[lastRowWithTile][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[lastRowWithTile][col] *= 2;
                            score += board[lastRowWithTile][col];
                            board[row][col] = 0;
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
                            if (lastColWithTile != col) {
                                board[row][lastColWithTile] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[row][lastColWithTile] *= 2;
                            score += board[row][lastColWithTile];
                            board[row][col] = 0;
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
                int lastColWithTile = -1;
                for (int col = BOARD_SIZE - 1; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastColWithTile == -1 || board[row][lastColWithTile] != board[row][col]) {
                            lastColWithTile--;
                            if (lastColWithTile != col) {
                                board[row][lastColWithTile] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        } else {
                            board[row][lastColWithTile] *= 2;
                            score += board[row][lastColWithTile];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }
    }
}