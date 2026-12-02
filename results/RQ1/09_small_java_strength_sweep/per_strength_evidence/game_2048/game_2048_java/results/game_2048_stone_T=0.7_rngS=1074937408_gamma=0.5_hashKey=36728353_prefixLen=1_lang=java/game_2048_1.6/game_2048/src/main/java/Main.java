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
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int[][] oldBoard = getBoard();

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

            return !Arrays.deepEquals(oldBoard, board);
        }

        public void reset() {
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || Arrays.stream(board).anyMatch(row -> row.length != BOARD_SIZE)) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private boolean canMove() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                    if (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                    if (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        count++;
                    }
                }
            }
            if (count == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(count);
            count = 0;
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 && count++ == spawnIndex) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastRow = -1;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        if (lastRow == -1 || board[lastRow][c] != board[r][c]) {
                            lastRow++;
                            if (lastRow != r) {
                                board[lastRow][c] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                        } else {
                            board[lastRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastRow][c];
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastRow = BOARD_SIZE;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (lastRow == BOARD_SIZE || board[lastRow][c] != board[r][c]) {
                            lastRow--;
                            if (lastRow != r) {
                                board[lastRow][c] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                        } else {
                            board[lastRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[lastRow][c];
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastCol = -1;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        if (lastCol == -1 || board[r][lastCol] != board[r][c]) {
                            lastCol++;
                            if (lastCol != c) {
                                board[r][lastCol] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                        } else {
                            board[r][lastCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastCol];
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastCol = BOARD_SIZE;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (lastCol == BOARD_SIZE || board[r][lastCol] != board[r][c]) {
                            lastCol--;
                            if (lastCol != c) {
                                board[r][lastCol] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                        } else {
                            board[r][lastCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][lastCol];
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}