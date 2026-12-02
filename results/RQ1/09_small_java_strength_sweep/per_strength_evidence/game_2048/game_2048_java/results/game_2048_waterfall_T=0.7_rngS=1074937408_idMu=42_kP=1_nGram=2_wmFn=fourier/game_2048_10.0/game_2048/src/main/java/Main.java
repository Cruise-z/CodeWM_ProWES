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
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            int[][] previousBoard = cloneBoard(board);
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
            boolean boardChanged = !Arrays.deepEquals(previousBoard, board);
            if (boardChanged && spawnEnabled) {
                spawnTile();
            }
            return boardChanged;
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
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int lastRow = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (lastRow == -1 || board[lastRow][c] != board[r][c]) {
                            lastRow++;
                            board[lastRow][c] = board[r][c];
                        } else {
                            board[lastRow][c] *= 2;
                            score += board[lastRow][c];
                            board[r][c] = 0;
                        }
                    }
                }
                for (int r = lastRow + 1; r < 4; r++) {
                    board[r][c] = 0;
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                int lastRow = 4;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (lastRow == 4 || board[lastRow][c] != board[r][c]) {
                            lastRow--;
                            board[lastRow][c] = board[r][c];
                        } else {
                            board[lastRow][c] *= 2;
                            score += board[lastRow][c];
                            board[r][c] = 0;
                        }
                    }
                }
                for (int r = lastRow - 1; r >= 0; r--) {
                    board[r][c] = 0;
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                int lastCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (lastCol == -1 || board[r][lastCol] != board[r][c]) {
                            lastCol++;
                            board[r][lastCol] = board[r][c];
                        } else {
                            board[r][lastCol] *= 2;
                            score += board[r][lastCol];
                            board[r][c] = 0;
                        }
                    }
                }
                for (int c = lastCol + 1; c < 4; c++) {
                    board[r][c] = 0;
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                int lastCol = 4;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (lastCol == 4 || board[r][lastCol] != board[r][c]) {
                            lastCol--;
                            board[r][lastCol] = board[r][c];
                        } else {
                            board[r][lastCol] *= 2;
                            score += board[r][lastCol];
                            board[r][c] = 0;
                        }
                    }
                }
                for (int c = lastCol - 1; c >= 0; c--) {
                    board[r][c] = 0;
                }
            }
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
                int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
                countEmptyCells = 0;
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0 && countEmptyCells++ == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                    }
                }
            }
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, copy[i], 0, 4);
            }
            return copy;
        }

        private boolean canMove(Direction dir) {
            int[][] testBoard = cloneBoard(board);
            return move(dir) && !Arrays.deepEquals(testBoard, board);
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}