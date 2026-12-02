import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private final long DEFAULT_SEED = 123456789L;
        private final int SPAWN_PROBABILITY_DENOMINATOR = 10;
        private final int SPAWN_VALUE_4_PROBABILITY = 1;

        private int[][] board;
        private Random rng;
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
            int[][] originalBoard = getBoard();
            int originalScore = score;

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

            score = originalScore;
            return false;
        }

        public void reset() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng.setSeed(DEFAULT_SEED);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(SPAWN_PROBABILITY_DENOMINATOR) < SPAWN_VALUE_4_PROBABILITY ? 4 : 2;
            int emptyCellsCount = countEmptyCells();

            if (emptyCellsCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);
            int currentEmptyCell = 0;

            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmptyCell == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmptyCell++;
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean boardChanged(int[][] originalBoard) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != originalBoard[r][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowUp(c, r, lastMergedRow);
                        if (board[targetRow][c] == board[r][c] && targetRow != r - 1 && lastMergedRow != targetRow) {
                            board[targetRow][c] *= 2;
                            score += board[targetRow][c];
                            board[r][c] = 0;
                            lastMergedRow = targetRow;
                        } else if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRowDown(c, r, lastMergedRow);
                        if (board[targetRow][c] == board[r][c] && targetRow != r + 1 && lastMergedRow != targetRow) {
                            board[targetRow][c] *= 2;
                            score += board[targetRow][c];
                            board[r][c] = 0;
                            lastMergedRow = targetRow;
                        } else if (targetRow != r) {
                            board[targetRow][c] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumnLeft(r, c, lastMergedCol);
                        if (board[r][targetCol] == board[r][c] && targetCol != c - 1 && lastMergedCol != targetCol) {
                            board[r][targetCol] *= 2;
                            score += board[r][targetCol];
                            board[r][c] = 0;
                            lastMergedCol = targetCol;
                        } else if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetColumnRight(r, c, lastMergedCol);
                        if (board[r][targetCol] == board[r][c] && targetCol != c + 1 && lastMergedCol != targetCol) {
                            board[r][targetCol] *= 2;
                            score += board[r][targetCol];
                            board[r][c] = 0;
                            lastMergedCol = targetCol;
                        } else if (targetCol != c) {
                            board[r][targetCol] = board[r][c];
                            board[r][c] = 0;
                        }
                    }
                }
            }
        }

        private int findTargetRowUp(int col, int row, int lastMergedRow) {
            for (int r = 0; r < row; r++) {
                if (board[r][col] != 0 && board[r][col] != board[row][col]) {
                    return r - 1;
                }
            }
            return 0;
        }

        private int findTargetRowDown(int col, int row, int lastMergedRow) {
            for (int r = BOARD_SIZE - 1; r > row; r--) {
                if (board[r][col] != 0 && board[r][col] != board[row][col]) {
                    return r + 1;
                }
            }
            return BOARD_SIZE - 1;
        }

        private int findTargetColumnLeft(int row, int col, int lastMergedCol) {
            for (int c = 0; c < col; c++) {
                if (board[row][c] != 0 && board[row][c] != board[row][col]) {
                    return c - 1;
                }
            }
            return 0;
        }

        private int findTargetColumnRight(int row, int col, int lastMergedCol) {
            for (int c = BOARD_SIZE - 1; c > col; c--) {
                if (board[row][c] != 0 && board[row][c] != board[row][col]) {
                    return c + 1;
                }
            }
            return BOARD_SIZE - 1;
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}