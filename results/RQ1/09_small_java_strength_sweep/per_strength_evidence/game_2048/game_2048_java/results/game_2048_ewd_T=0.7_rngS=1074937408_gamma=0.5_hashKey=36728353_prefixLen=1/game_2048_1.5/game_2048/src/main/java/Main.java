import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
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
            int[][] boardCopy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, boardCopy[i], 0, 4);
            }
            return boardCopy;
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
            if (hasEmptyCell()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if ((i < 3 && board[i][j] == board[i + 1][j]) || (j < 3 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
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
            for (int i = 0; i < 4; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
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

        private boolean hasEmptyCell() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawnTile() {
            if (!hasEmptyCell()) {
                return;
            }
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int index = rng.nextInt(countEmptyCells());
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0 && --index < 0) {
                        board[i][j] = value;
                        return;
                    }
                }
            }
        }

        private int countEmptyCells() {
            int count = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 0;
                int lastValue = 0;
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    if (lastValue == 0) {
                        lastValue = board[row][col];
                    } else {
                        if (lastValue == board[row][col]) {
                            board[lastRow][col] = 2 * lastValue;
                            score += 2 * lastValue;
                            board[row][col] = 0;
                            lastValue = 0;
                            moved = true;
                        } else {
                            board[lastRow + 1][col] = board[row][col];
                            if (lastRow + 1 != row) {
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastRow++;
                            lastValue = board[lastRow][col];
                        }
                    }
                }
                if (lastValue != 0 && lastRow < 3 && board[lastRow + 1][col] == 0) {
                    board[lastRow + 1][col] = lastValue;
                    board[lastRow][col] = 0;
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 3;
                int lastValue = 0;
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    if (lastValue == 0) {
                        lastValue = board[row][col];
                    } else {
                        if (lastValue == board[row][col]) {
                            board[lastRow][col] = 2 * lastValue;
                            score += 2 * lastValue;
                            board[row][col] = 0;
                            lastValue = 0;
                            moved = true;
                        } else {
                            board[lastRow - 1][col] = board[row][col];
                            if (lastRow - 1 != row) {
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastRow--;
                            lastValue = board[lastRow][col];
                        }
                    }
                }
                if (lastValue != 0 && lastRow > 0 && board[lastRow - 1][col] == 0) {
                    board[lastRow - 1][col] = lastValue;
                    board[lastRow][col] = 0;
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 0;
                int lastValue = 0;
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    if (lastValue == 0) {
                        lastValue = board[row][col];
                    } else {
                        if (lastValue == board[row][col]) {
                            board[row][lastCol] = 2 * lastValue;
                            score += 2 * lastValue;
                            board[row][col] = 0;
                            lastValue = 0;
                            moved = true;
                        } else {
                            board[row][lastCol + 1] = board[row][col];
                            if (lastCol + 1 != col) {
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastCol++;
                            lastValue = board[row][lastCol];
                        }
                    }
                }
                if (lastValue != 0 && lastCol < 3 && board[row][lastCol + 1] == 0) {
                    board[row][lastCol + 1] = lastValue;
                    board[row][lastCol] = 0;
                    moved = true;
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 3;
                int lastValue = 0;
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] == 0) {
                        continue;
                    }
                    if (lastValue == 0) {
                        lastValue = board[row][col];
                    } else {
                        if (lastValue == board[row][col]) {
                            board[row][lastCol] = 2 * lastValue;
                            score += 2 * lastValue;
                            board[row][col] = 0;
                            lastValue = 0;
                            moved = true;
                        } else {
                            board[row][lastCol - 1] = board[row][col];
                            if (lastCol - 1 != col) {
                                board[row][col] = 0;
                                moved = true;
                            }
                            lastCol--;
                            lastValue = board[row][lastCol];
                        }
                    }
                }
                if (lastValue != 0 && lastCol > 0 && board[row][lastCol - 1] == 0) {
                    board[row][lastCol - 1] = lastValue;
                    board[row][lastCol] = 0;
                    moved = true;
                }
            }
            return moved;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}