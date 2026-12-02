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
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            this.board = new int[4][4];
            this.score = 0;
            this.spawnEnabled = true;
            this.rng.setSeed(123456789L);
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

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            if (count > 0) {
                int target = rng.nextInt(count);
                count = 0;
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        if (board[i][j] == 0) {
                            if (count == target) {
                                board[i][j] = value;
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastRow != -1 && board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastRow = -1;
                            changed = true;
                        } else {
                            if (lastRow + 1 != row) {
                                board[lastRow + 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastRow++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = -1;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastRow != -1 && board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastRow = -1;
                            changed = true;
                        } else {
                            if (lastRow - 1 != row) {
                                board[lastRow - 1][col] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastRow--;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = -1;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (lastCol != -1 && board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastCol = -1;
                            changed = true;
                        } else {
                            if (lastCol + 1 != col) {
                                board[row][lastCol + 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastCol++;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = -1;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastCol != -1 && board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastCol = -1;
                            changed = true;
                        } else {
                            if (lastCol - 1 != col) {
                                board[row][lastCol - 1] = board[row][col];
                                board[row][col] = 0;
                                changed = true;
                            }
                            lastCol--;
                        }
                    }
                }
            }
            return changed;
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
            for (int col = 0; col < 4; col++) {
                for (int row = 0; row < 3; row++) {
                    if (board[row][col] == 0 || board[row][col] == board[row + 1][col]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int col = 0; col < 4; col++) {
                for (int row = 3; row > 0; row--) {
                    if (board[row][col] == 0 || board[row][col] == board[row - 1][col]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 3; col++) {
                    if (board[row][col] == 0 || board[row][col] == board[row][col + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int row = 0; row < 4; row++) {
                for (int col = 3; col > 0; col--) {
                    if (board[row][col] == 0 || board[row][col] == board[row][col - 1]) {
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