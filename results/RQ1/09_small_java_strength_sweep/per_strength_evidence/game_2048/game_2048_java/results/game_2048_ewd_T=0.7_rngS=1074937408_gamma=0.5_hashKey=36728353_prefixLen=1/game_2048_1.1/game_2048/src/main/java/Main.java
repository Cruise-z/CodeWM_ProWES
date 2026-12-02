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

        private boolean moveUp() {
            boolean boardChanged = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 0;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow++;
                            boardChanged = true;
                        } else {
                            lastRow++;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveDown() {
            boolean boardChanged = false;
            for (int col = 0; col < 4; col++) {
                int lastRow = 3;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        if (board[lastRow][col] == 0) {
                            board[lastRow][col] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[lastRow][col] == board[row][col]) {
                            board[lastRow][col] *= 2;
                            score += board[lastRow][col];
                            board[row][col] = 0;
                            lastRow--;
                            boardChanged = true;
                        } else {
                            lastRow--;
                            if (lastRow != row) {
                                board[lastRow][col] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveLeft() {
            boolean boardChanged = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 0;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol++;
                            boardChanged = true;
                        } else {
                            lastCol++;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private boolean moveRight() {
            boolean boardChanged = false;
            for (int row = 0; row < 4; row++) {
                int lastCol = 3;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        if (board[row][lastCol] == 0) {
                            board[row][lastCol] = board[row][col];
                            board[row][col] = 0;
                            boardChanged = true;
                        } else if (board[row][lastCol] == board[row][col]) {
                            board[row][lastCol] *= 2;
                            score += board[row][lastCol];
                            board[row][col] = 0;
                            lastCol--;
                            boardChanged = true;
                        } else {
                            lastCol--;
                            if (lastCol != col) {
                                board[row][lastCol] = board[row][col];
                                board[row][col] = 0;
                                boardChanged = true;
                            }
                        }
                    }
                }
            }
            return boardChanged;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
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
            int target = rng.nextInt(emptyCount);
            int currentEmpty = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentEmpty == target) {
                            board[i][j] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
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
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}