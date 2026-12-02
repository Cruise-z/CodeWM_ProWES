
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
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
            }
            return copiedBoard;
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
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
            int finalHash = Arrays.deepHashCode(board);
            if (initialHash != finalHash && spawnEnabled) {
                spawnTile();
            }
            return initialHash != finalHash;
        }

        public void reset() {
            boardClear();
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void boardClear() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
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
            int index = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (index == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = 0;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] > 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] += board[row][col];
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
                    if (board[row][col] > 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] += board[row][col];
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
                    if (board[row][col] > 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] += board[row][col];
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
                    if (board[row][col] > 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] += board[row][col];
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

        private boolean canMove(Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);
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