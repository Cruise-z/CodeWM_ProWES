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
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            if (canMove()) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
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
            // Resets to initial deterministic state.
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            // Spawns a tile using the deterministic spawn algorithm.
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCells = countEmptyCells();
            if (emptyCells > 0) {
                int targetIndex = rng.nextInt(emptyCells);
                int count = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0) {
                            if (count == targetIndex) {
                                board[i][j] = value;
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }

        private int countEmptyCells() {
            // Counts the number of empty cells in the board.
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

        private boolean canMove() {
            // Checks if any move is possible.
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                    if (i < BOARD_SIZE - 1 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j < BOARD_SIZE - 1 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            // Moves the board up.
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = 1; row < BOARD_SIZE; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, -1);
                        if (targetRow != row) {
                            moved = true;
                            if (targetRow != -1 && board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                                board[targetRow][col] *= 2;
                                score += board[targetRow][col];
                                board[row][col] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                board[targetRow][col] = board[row][col];
                                if (targetRow != row) {
                                    board[row][col] = 0;
                                }
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            // Moves the board down.
            boolean moved = false;
            for (int col = 0; col < BOARD_SIZE; col++) {
                int lastMergedRow = -1;
                for (int row = BOARD_SIZE - 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = findTargetRow(row, col, 1);
                        if (targetRow != row) {
                            moved = true;
                            if (targetRow != -1 && board[targetRow][col] == board[row][col] && targetRow != lastMergedRow) {
                                board[targetRow][col] *= 2;
                                score += board[targetRow][col];
                                board[row][col] = 0;
                                lastMergedRow = targetRow;
                            } else {
                                board[targetRow][col] = board[row][col];
                                if (targetRow != row) {
                                    board[row][col] = 0;
                                }
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            // Moves the board left.
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < BOARD_SIZE; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetCol(row, col, -1);
                        if (targetCol != col) {
                            moved = true;
                            if (targetCol != -1 && board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                                board[row][targetCol] *= 2;
                                score += board[row][targetCol];
                                board[row][col] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                board[row][targetCol] = board[row][col];
                                if (targetCol != col) {
                                    board[row][col] = 0;
                                }
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            // Moves the board right.
            boolean moved = false;
            for (int row = 0; row < BOARD_SIZE; row++) {
                int lastMergedCol = -1;
                for (int col = BOARD_SIZE - 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = findTargetCol(row, col, 1);
                        if (targetCol != col) {
                            moved = true;
                            if (targetCol != -1 && board[row][targetCol] == board[row][col] && targetCol != lastMergedCol) {
                                board[row][targetCol] *= 2;
                                score += board[row][targetCol];
                                board[row][col] = 0;
                                lastMergedCol = targetCol;
                            } else {
                                board[row][targetCol] = board[row][col];
                                if (targetCol != col) {
                                    board[row][col] = 0;
                                }
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private int findTargetRow(int row, int col, int direction) {
            // Finds the target row for a tile when moving.
            for (int r = row + direction; r >= 0 && r < BOARD_SIZE; r += direction) {
                if (board[r][col] == 0) {
                    if (r == BOARD_SIZE - 1 || board[r + direction][col] != 0) {
                        return r;
                    }
                } else if (board[r][col] == board[row][col]) {
                    return r;
                } else {
                    return r - direction;
                }
            }
            return -1;
        }

        private int findTargetCol(int row, int col, int direction) {
            // Finds the target column for a tile when moving.
            for (int c = col + direction; c >= 0 && c < BOARD_SIZE; c += direction) {
                if (board[row][c] == 0) {
                    if (c == BOARD_SIZE - 1 || board[row][c + direction] != 0) {
                        return c;
                    }
                } else if (board[row][c] == board[row][col]) {
                    return c;
                } else {
                    return c - direction;
                }
            }
            return -1;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}