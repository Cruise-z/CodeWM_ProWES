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
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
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
            boolean boardChanged = false;
            int[][] tempBoard = deepCopy(board);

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
            this.rng.setSeed(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = deepCopy(board);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCells = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells++;
                    }
                }
            }

            if (emptyCells == 0) {
                return;
            }

            int targetCell = rng.nextInt(emptyCells);
            int currentEmptyCell = 0;

            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (currentEmptyCell == targetCell) {
                            board[i][j] = value;
                            return;
                        }
                        currentEmptyCell++;
                    }
                }
            }
        }

        private boolean canMove(Direction dir) {
            int[][] tempBoard = deepCopy(board);
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
            }
            deepCopy(tempBoard, board);
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = 0;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow++;
                            changed = true;
                        } else {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastRow = BOARD_SIZE - 1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow--;
                            changed = true;
                        } else {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = 0;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol++;
                            changed = true;
                        } else {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastCol = BOARD_SIZE - 1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol--;
                            changed = true;
                        } else {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private int[][] deepCopy(int[][] original) {
            return Arrays.stream(original).map(int[]::clone).toArray(int[][]::new);
        }

        private void deepCopy(int[][] source, int[][] destination) {
            for (int i = 0; i < source.length; i++) {
                System.arraycopy(source[i], 0, destination[i], 0, source[i].length);
            }
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}