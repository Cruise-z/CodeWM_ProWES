
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin entry point that constructs a new Game and returns immediately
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
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMoveInDirection(Direction.UP) || canMoveInDirection(Direction.DOWN) ||
                canMoveInDirection(Direction.LEFT) || canMoveInDirection(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean boardChanged = false;
            int[][] originalBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, originalBoard[r], 0, 4);
            }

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
                spawn();
            }

            return !Arrays.deepEquals(board, originalBoard);
        }

        public void reset() {
            this.board = new int[4][4];
            this.rng.setSeed(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;

            int currentEmpty = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[r][c] = spawnValue;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastRow = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        if (lastRow != -1 && board[lastRow][c] == board[r][c]) {
                            board[lastRow][c] += board[r][c];
                            score += board[lastRow][c];
                            board[r][c] = 0;
                            lastRow--;
                            moved = true;
                        } else {
                            if (r != lastRow + 1) {
                                board[lastRow + 1][c] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                            lastRow++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                int lastRow = -1;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (lastRow != -1 && board[lastRow][c] == board[r][c]) {
                            board[lastRow][c] += board[r][c];
                            score += board[lastRow][c];
                            board[r][c] = 0;
                            lastRow--;
                            moved = true;
                        } else {
                            if (r != lastRow - 1) {
                                board[lastRow - 1][c] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                            lastRow++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        if (lastCol != -1 && board[r][lastCol] == board[r][c]) {
                            board[r][lastCol] += board[r][c];
                            score += board[r][lastCol];
                            board[r][c] = 0;
                            lastCol--;
                            moved = true;
                        } else {
                            if (c != lastCol + 1) {
                                board[r][lastCol + 1] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                            lastCol++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                int lastCol = -1;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (lastCol != -1 && board[r][lastCol] == board[r][c]) {
                            board[r][lastCol] += board[r][c];
                            score += board[r][lastCol];
                            board[r][c] = 0;
                            lastCol--;
                            moved = true;
                        } else {
                            if (c != lastCol - 1) {
                                board[r][lastCol - 1] = board[r][c];
                                board[r][c] = 0;
                                moved = true;
                            }
                            lastCol++;
                        }
                    }
                }
            }
            return moved;
        }

        private boolean canMoveInDirection(Direction dir) {
            int[][] originalBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, originalBoard[r], 0, 4);
            }

            boolean movePossible = move(dir);

            for (int r = 0; r < 4; r++) {
                System.arraycopy(originalBoard[r], 0, board[r], 0, 4);
            }

            return movePossible;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}