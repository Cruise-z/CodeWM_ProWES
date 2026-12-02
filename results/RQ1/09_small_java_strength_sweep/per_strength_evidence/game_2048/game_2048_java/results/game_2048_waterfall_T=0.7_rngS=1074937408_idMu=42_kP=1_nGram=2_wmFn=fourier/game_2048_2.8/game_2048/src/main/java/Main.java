import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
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
            int[][] copiedBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, 4);
            }
            return copiedBoard;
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
            int[][] previousBoard = copyBoard(board);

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

            return !Arrays.deepEquals(previousBoard, board);
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 0;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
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
            for (int col = 0; col < 4; col++) {
                int lastRow = 3;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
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
            for (int row = 0; row < 4; row++) {
                int lastCol = 0;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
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
            for (int row = 0; row < 4; row++) {
                int lastCol = 3;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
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

        private void spawnTile() {
            int countEmptyCells = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        countEmptyCells++;
                    }
                }
            }
            if (countEmptyCells > 0) {
                int spawnIndex = rng.nextInt(countEmptyCells);
                int value = rng.nextInt(10) == 0 ? 4 : 2;
                int currentIndex = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (currentIndex == spawnIndex) {
                                board[r][c] = value;
                                return;
                            }
                            currentIndex++;
                        }
                    }
                }
            }
        }

        private int[][] copyBoard(int[][] original) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        private boolean canMove() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        return true;
                    }
                    if (row > 0 && board[row][col] == board[row - 1][col]) {
                        return true;
                    }
                    if (row < 3 && board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                    if (col > 0 && board[row][col] == board[row][col - 1]) {
                        return true;
                    }
                    if (col < 3 && board[row][col] == board[row][col + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}