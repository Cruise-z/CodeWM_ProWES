import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(DEFAULT_SEED);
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
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[i][j] = 0;
                }
            }
            this.score = 0;
            this.spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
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
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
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
            int index = rng.nextInt(emptyCells);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (count == index) {
                            board[i][j] = value;
                            return;
                        }
                        count++;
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

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, Direction.UP);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            if (targetRow == lastMergedRow) {
                                board[targetRow][col] /= 2;
                                score += board[targetRow][col];
                                lastMergedRow = -1;
                            } else {
                                lastMergedRow = targetRow;
                            }
                            changed = true;
                        } else if (board[targetRow][col] == board[row][col]) {
                            board[targetRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow][col];
                            lastMergedRow = targetRow;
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
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, Direction.DOWN);
                        if (targetRow != row) {
                            board[targetRow][col] += board[row][col];
                            board[row][col] = 0;
                            if (targetRow == lastMergedRow) {
                                board[targetRow][col] /= 2;
                                score += board[targetRow][col];
                                lastMergedRow = -1;
                            } else {
                                lastMergedRow = targetRow;
                            }
                            changed = true;
                        } else if (board[targetRow][col] == board[row][col]) {
                            board[targetRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow][col];
                            lastMergedRow = targetRow;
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
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetCol(row, col, Direction.LEFT);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            if (targetCol == lastMergedCol) {
                                board[row][targetCol] /= 2;
                                score += board[row][targetCol];
                                lastMergedCol = -1;
                            } else {
                                lastMergedCol = targetCol;
                            }
                            changed = true;
                        } else if (board[row][targetCol] == board[row][col]) {
                            board[row][targetCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol];
                            lastMergedCol = targetCol;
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
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetCol(row, col, Direction.RIGHT);
                        if (targetCol != col) {
                            board[row][targetCol] += board[row][col];
                            board[row][col] = 0;
                            if (targetCol == lastMergedCol) {
                                board[row][targetCol] /= 2;
                                score += board[row][targetCol];
                                lastMergedCol = -1;
                            } else {
                                lastMergedCol = targetCol;
                            }
                            changed = true;
                        } else if (board[row][targetCol] == board[row][col]) {
                            board[row][targetCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol];
                            lastMergedCol = targetCol;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private int findTargetRow(int row, int col, Direction dir) {
            int step = (dir == Direction.UP) ? -1 : 1;
            int targetRow = row + step;
            while (targetRow >= 0 && targetRow < BOARD_SIZE && board[targetRow][col] == 0) {
                targetRow += step;
            }
            if (targetRow < 0 || targetRow >= BOARD_SIZE) {
                return (dir == Direction.UP) ? 0 : BOARD_SIZE - 1;
            }
            if (board[targetRow][col] == board[row][col]) {
                return targetRow;
            } else {
                return targetRow - step;
            }
        }

        private int findTargetCol(int row, int col, Direction dir) {
            int step = (dir == Direction.LEFT) ? -1 : 1;
            int targetCol = col + step;
            while (targetCol >= 0 && targetCol < BOARD_SIZE && board[row][targetCol] == 0) {
                targetCol += step;
            }
            if (targetCol < 0 || targetCol >= BOARD_SIZE) {
                return (dir == Direction.LEFT) ? 0 : BOARD_SIZE - 1;
            }
            if (board[row][targetCol] == board[row][col]) {
                return targetCol;
            } else {
                return targetCol - step;
            }
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}