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
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            return Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
        }

        public int getScore() {
            // Returns the cumulative score.
            return score;
        }

        public boolean isWon() {
            // Returns true if any tile is at least 2048.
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
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            this.board = Arrays.stream(board).map(int[]::clone).toArray(int[][]::new);
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Deterministic spawn algorithm.
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount > 0) {
                int index = rng.nextInt(emptyCount);
                int currentEmpty = 0;
                for (int i = 0; i < BOARD_SIZE; i++) {
                    for (int j = 0; j < BOARD_SIZE; j++) {
                        if (board[i][j] == 0) {
                            if (currentEmpty == index) {
                                board[i][j] = value;
                                return;
                            }
                            currentEmpty++;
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
                        int currentValue = board[row][col];
                        int targetRow = row;
                        while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                            targetRow--;
                        }
                        if (targetRow > 0 && board[targetRow - 1][col] == currentValue && lastMergedRow != targetRow - 1) {
                            board[targetRow - 1][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow - 1][col];
                            lastMergedRow = targetRow - 1;
                            moved = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = currentValue;
                            board[row][col] = 0;
                            moved = true;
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
                        int currentValue = board[row][col];
                        int targetRow = row;
                        while (targetRow < BOARD_SIZE - 1 && board[targetRow + 1][col] == 0) {
                            targetRow++;
                        }
                        if (targetRow < BOARD_SIZE - 1 && board[targetRow + 1][col] == currentValue && lastMergedRow != targetRow + 1) {
                            board[targetRow + 1][col] *= 2;
                            board[row][col] = 0;
                            score += board[targetRow + 1][col];
                            lastMergedRow = targetRow + 1;
                            moved = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = currentValue;
                            board[row][col] = 0;
                            moved = true;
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
                        int currentValue = board[row][col];
                        int targetCol = col;
                        while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                            targetCol--;
                        }
                        if (targetCol > 0 && board[row][targetCol - 1] == currentValue && lastMergedCol != targetCol - 1) {
                            board[row][targetCol - 1] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol - 1];
                            lastMergedCol = targetCol - 1;
                            moved = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = currentValue;
                            board[row][col] = 0;
                            moved = true;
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
                        int currentValue = board[row][col];
                        int targetCol = col;
                        while (targetCol < BOARD_SIZE - 1 && board[row][targetCol + 1] == 0) {
                            targetCol++;
                        }
                        if (targetCol < BOARD_SIZE - 1 && board[row][targetCol + 1] == currentValue && lastMergedCol != targetCol + 1) {
                            board[row][targetCol + 1] *= 2;
                            board[row][col] = 0;
                            score += board[row][targetCol + 1];
                            lastMergedCol = targetCol + 1;
                            moved = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = currentValue;
                            board[row][col] = 0;
                            moved = true;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMove() {
            // Checks if any move is possible.
            for (int row = 0; row < BOARD_SIZE; row++) {
                for (int col = 0; col < BOARD_SIZE; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                    if (row < BOARD_SIZE - 1 && board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                    if (col < BOARD_SIZE - 1 && board[row][col] == board[row][col + 1]) {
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