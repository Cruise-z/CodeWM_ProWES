import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int BOARD_SIZE = 4;
        private int[][] board;
        private int score;
        private boolean spawnEnabled;
        private Random rng;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                boardCopy[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            return boardCopy;
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            // Returns true when no moves are possible.
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            boolean boardChanged = false;
            int[][] originalBoard = getBoard();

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

            return !Arrays.deepEquals(board, originalBoard);
        }

        public void reset() {
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array.
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns a new tile using the deterministic spawn algorithm.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount > 0) {
                int spawnIndex = rng.nextInt(emptyCount);
                int index = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0 && index++ == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        for (int i = 0; i < row; i++) {
                            if (board[i][col] == 0) {
                                board[i][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                                break;
                            } else if (board[i][col] == board[row][col] && i != lastMergedRow) {
                                board[i][col] *= 2;
                                board[row][col] = 0;
                                score += board[i][col];
                                lastMergedRow = i;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        for (int i = BOARD_SIZE - 1; i > row; i--) {
                            if (board[i][col] == 0) {
                                board[i][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                                break;
                            } else if (board[i][col] == board[row][col] && i != lastMergedRow) {
                                board[i][col] *= 2;
                                board[row][col] = 0;
                                score += board[i][col];
                                lastMergedRow = i;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        for (int i = 0; i < col; i++) {
                            if (board[row][i] == 0) {
                                board[row][i] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                                break;
                            } else if (board[row][i] == board[row][col] && i != lastMergedCol) {
                                board[row][i] *= 2;
                                board[row][col] = 0;
                                score += board[row][i];
                                lastMergedCol = i;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        for (int i = BOARD_SIZE - 1; i > col; i--) {
                            if (board[row][i] == 0) {
                                board[row][i] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                                break;
                            } else if (board[row][i] == board[row][col] && i != lastMergedCol) {
                                board[row][i] *= 2;
                                board[row][col] = 0;
                                score += board[row][i];
                                lastMergedCol = i;
                                moved = true;
                                break;
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMove(Direction dir) {
            // Checks if a move in the given direction is possible.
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
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0 && (board[row - 1][col] == 0 || board[row - 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < BOARD_SIZE; col++) {
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0 && (board[row + 1][col] == 0 || board[row + 1][col] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0 && (board[row][col - 1] == 0 || board[row][col - 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0 && (board[row][col + 1] == 0 || board[row][col + 1] == board[row][col])) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}