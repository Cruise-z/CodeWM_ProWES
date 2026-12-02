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
            if (!isFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if ((i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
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

        private boolean isFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private void spawnTile() {
            if (!isFull()) {
                int value = rng.nextInt(10) == 0 ? 4 : 2;
                int index = rng.nextInt(16);
                int count = 0;
                for (int i = 0; i < 4; i++) {
                    for (int j = 0; j < 4; j++) {
                        if (board[i][j] == 0 && count++ == index) {
                            board[i][j] = value;
                            return;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 0;
                int lastValue = board[lastRow][col];
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            lastValue = board[lastRow][col];
                        } else if (lastValue == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastValue = 0;
                            moved = true;
                        } else {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                lastValue = board[lastRow][col];
                                moved = true;
                            } else {
                                lastValue = board[lastRow][col];
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 3;
                int lastValue = board[lastRow][col];
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            lastValue = board[lastRow][col];
                        } else if (lastValue == board[row][col]) {
                            board[lastRow][col] *= 2;
                            board[row][col] = 0;
                            score += board[lastRow][col];
                            lastValue = 0;
                            moved = true;
                        } else {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                lastValue = board[lastRow][col];
                                moved = true;
                            } else {
                                lastValue = board[lastRow][col];
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 0;
                int lastValue = board[row][lastCol];
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            lastValue = board[row][lastCol];
                        } else if (lastValue == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastValue = 0;
                            moved = true;
                        } else {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                lastValue = board[row][lastCol];
                                moved = true;
                            } else {
                                lastValue = board[row][lastCol];
                            }
                        }
                    }
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 3;
                int lastValue = board[row][lastCol];
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (lastValue == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            lastValue = board[row][lastCol];
                        } else if (lastValue == board[row][col]) {
                            board[row][lastCol] *= 2;
                            board[row][col] = 0;
                            score += board[row][lastCol];
                            lastValue = 0;
                            moved = true;
                        } else {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                lastValue = board[row][lastCol];
                                moved = true;
                            } else {
                                lastValue = board[row][lastCol];
                            }
                        }
                    }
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