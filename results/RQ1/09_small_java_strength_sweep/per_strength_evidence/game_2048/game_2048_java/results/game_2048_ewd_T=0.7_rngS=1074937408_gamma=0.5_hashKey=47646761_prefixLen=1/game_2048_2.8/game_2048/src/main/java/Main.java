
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
        private final Random rng;
        private final int[][] board;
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
                }
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE - 1; j++) {
                    if (board[i][j] == board[i][j + 1] || board[j][i] == board[j + 1][i]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int initialHash = Arrays.deepHashCode(board);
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
            int finalHash = Arrays.deepHashCode(board);
            if (initialHash != finalHash && spawnEnabled) {
                spawnTile();
            }
            return initialHash != finalHash;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = 0;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow++;
                        } else {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                            }
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = BOARD_SIZE - 1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow--;
                        } else {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                            }
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = 0;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol++;
                        } else {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                            }
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = BOARD_SIZE - 1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol--;
                        } else {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                            }
                        }
                    }
                }
            }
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
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == targetIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            int[][] testBoard = getBoard();
            Game testGame = new Game();
            testGame.setBoardFixture(testBoard, false);
            return testGame.move(dir);
        }

        public void reset() {
            boardClear();
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        private void boardClear() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }
}