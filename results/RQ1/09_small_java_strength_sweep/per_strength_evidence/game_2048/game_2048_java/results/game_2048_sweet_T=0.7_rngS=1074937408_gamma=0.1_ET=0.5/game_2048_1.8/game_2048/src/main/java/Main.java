
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            // Returns a defensive deep copy of the 4x4 board.
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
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
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            // Applies a move in the given direction with 2048 rules.
            int[][] previousBoard = deepCopyBoard();
            boolean moved = false;

            switch (dir) {
                case UP:
                    moved = moveUp();
                    break;
                case DOWN:
                    moved = moveDown();
                    break;
                case LEFT:
                    moved = moveLeft();
                    break;
                case RIGHT:
                    moved = moveRight();
                    break;
            }

            if (moved && spawnEnabled) {
                spawnTile();
            }

            return !Arrays.deepEquals(previousBoard, board);
        }

        public void reset() {
            // Resets to initial deterministic state.
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            // Replaces all 16 cells of the board from the provided 4x4 array (row-major).
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            // Spawns exactly one new tile deterministically.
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

            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastRow == -1 || board[lastRow][col] != board[row][col]) {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                        } else {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            moved = true;
                            lastRow++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 4;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRow == 4 || board[lastRow][col] != board[row][col]) {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                        } else {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            moved = true;
                            lastRow--;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = -1;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (lastCol == -1 || board[row][lastCol] != board[row][col]) {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                        } else {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            moved = true;
                            lastCol++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 4;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastCol == 4 || board[row][lastCol] != board[row][col]) {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                moved = true;
                            }
                        } else {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            moved = true;
                            lastCol--;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] tempBoard = deepCopyBoard();
            Game tempGame = new Game();
            tempGame.board = tempBoard;
            tempGame.spawnEnabled = false;

            return tempGame.move(dir);
        }

        private int[][] deepCopyBoard() {
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}