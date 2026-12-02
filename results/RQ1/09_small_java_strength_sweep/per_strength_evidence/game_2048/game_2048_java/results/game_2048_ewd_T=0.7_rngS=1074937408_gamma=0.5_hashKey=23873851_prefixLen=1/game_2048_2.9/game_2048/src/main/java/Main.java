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

        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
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
            if (countEmptyTiles() > 0) {
                return false;
            }
            return !canMove(Main.Direction.UP) && !canMove(Main.Direction.DOWN)
                    && !canMove(Main.Direction.LEFT) && !canMove(Main.Direction.RIGHT);
        }

        public boolean move(Main.Direction dir) {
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

            if (boardChanged(originalBoard)) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be a 4x4 matrix.");
            }

            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }

            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int emptyCells = countEmptyTiles();
            if (emptyCells == 0) {
                return;
            }

            int index = rng.nextInt(emptyCells);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;

            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = spawnValue;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private int countEmptyTiles() {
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

        private boolean boardChanged(int[][] originalBoard) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] != originalBoard[i][j]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void moveUp() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        for (int newRow = 0; newRow < row; newRow++) {
                            if (board[newRow][col] == 0) {
                                board[newRow][col] = board[row][col];
                                board[row][col] = 0;
                                lastMergedRow = -1;
                                break;
                            } else if (board[newRow][col] == board[row][col] && newRow != lastMergedRow) {
                                board[newRow][col] *= 2;
                                score += board[newRow][col];
                                board[row][col] = 0;
                                lastMergedRow = newRow;
                                break;
                            }
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        for (int newRow = BOARD_SIZE - 1; newRow > row; newRow--) {
                            if (board[newRow][col] == 0) {
                                board[newRow][col] = board[row][col];
                                board[row][col] = 0;
                                lastMergedRow = -1;
                                break;
                            } else if (board[newRow][col] == board[row][col] && newRow != lastMergedRow) {
                                board[newRow][col] *= 2;
                                score += board[newRow][col];
                                board[row][col] = 0;
                                lastMergedRow = newRow;
                                break;
                            }
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        for (int newCol = 0; newCol < col; newCol++) {
                            if (board[row][newCol] == 0) {
                                board[row][newCol] = board[row][col];
                                board[row][col] = 0;
                                lastMergedCol = -1;
                                break;
                            } else if (board[row][newCol] == board[row][col] && newCol != lastMergedCol) {
                                board[row][newCol] *= 2;
                                score += board[row][newCol];
                                board[row][col] = 0;
                                lastMergedCol = newCol;
                                break;
                            }
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        for (int newCol = BOARD_SIZE - 1; newCol > col; newCol--) {
                            if (board[row][newCol] == 0) {
                                board[row][newCol] = board[row][col];
                                board[row][col] = 0;
                                lastMergedCol = -1;
                                break;
                            } else if (board[row][newCol] == board[row][col] && newCol != lastMergedCol) {
                                board[row][newCol] *= 2;
                                score += board[row][newCol];
                                board[row][col] = 0;
                                lastMergedCol = newCol;
                                break;
                            }
                        }
                    }
                }
            }
        }

        private boolean canMove(Main.Direction dir) {
            int[][] tempBoard = getBoard();
            Game tempGame = new Game();
            tempGame.setBoardFixture(tempBoard, false);

            return tempGame.move(dir);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}