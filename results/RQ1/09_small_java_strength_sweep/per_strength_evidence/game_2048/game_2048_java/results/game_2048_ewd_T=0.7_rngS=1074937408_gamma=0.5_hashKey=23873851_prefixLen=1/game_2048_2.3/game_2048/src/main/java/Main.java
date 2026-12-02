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
            if (countEmptyTiles() > 0) {
                return false;
            }
            return !canMove(Direction.UP) && !canMove(Direction.DOWN) && !canMove(Direction.LEFT) && !canMove(Direction.RIGHT);
        }

        public boolean move(Direction dir) {
            int prevScore = score;
            int prevEmptyTiles = countEmptyTiles();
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
            if (prevScore != score || prevEmptyTiles > countEmptyTiles()) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        public void reset() {
            rng.setSeed(DEFAULT_SEED);
            for (int[] row : board) {
                for (int i = 0; i < BOARD_SIZE; i++) {
                    row[i] = 0;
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
            int emptyCells = countEmptyTiles();
            if (emptyCells == 0) {
                return;
            }
            int index = rng.nextInt(emptyCells);
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (count == index) {
                            board[r][c] = (rng.nextInt(10) == 0) ? 4 : 2;
                            return;
                        }
                        count++;
                    }
                }
            }
        }

        private int countEmptyTiles() {
            int count = 0;
            for (int[] row : board) {
                for (int tile : row) {
                    if (tile == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private void moveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        for (int targetRow = 0; targetRow < r; targetRow++) {
                            if (board[targetRow][c] == 0) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                                break;
                            } else if (board[targetRow][c] == board[r][c] && lastMergedRow != targetRow) {
                                board[targetRow][c] += board[r][c];
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                                break;
                            }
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
                        for (int targetRow = BOARD_SIZE - 1; targetRow > r; targetRow--) {
                            if (board[targetRow][c] == 0) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                                break;
                            } else if (board[targetRow][c] == board[r][c] && lastMergedRow != targetRow) {
                                board[targetRow][c] += board[r][c];
                                score += board[targetRow][c];
                                board[r][c] = 0;
                                lastMergedRow = targetRow;
                                break;
                            }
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
                        for (int targetCol = 0; targetCol < c; targetCol++) {
                            if (board[r][targetCol] == 0) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                                break;
                            } else if (board[r][targetCol] == board[r][c] && lastMergedCol != targetCol) {
                                board[r][targetCol] += board[r][c];
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                                break;
                            }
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
                        for (int targetCol = BOARD_SIZE - 1; targetCol > c; targetCol--) {
                            if (board[r][targetCol] == 0) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                                break;
                            } else if (board[r][targetCol] == board[r][c] && lastMergedCol != targetCol) {
                                board[r][targetCol] += board[r][c];
                                score += board[r][targetCol];
                                board[r][c] = 0;
                                lastMergedCol = targetCol;
                                break;
                            }
                        }
                    }
                }
            }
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

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT;
    }
}