import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
        Game game = new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copyBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copyBoard[i] = Arrays.copyOf(board[i], 4);
            }
            return copyBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasZeroCells()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i < 3 && board[i][j] == board[i + 1][j]) return false;
                    if (j < 3 && board[i][j] == board[i][j + 1]) return false;
                }
            }
            return true;
        }

        private boolean hasZeroCells() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean move(Direction dir) {
            int[][] oldBoard = copyBoard();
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
            boolean changed = !Arrays.deepEquals(board, oldBoard);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                shiftColumn(col);
                mergeColumn(col);
                shiftColumn(col);
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                shiftColumnReverse(col);
                mergeColumnReverse(col);
                shiftColumnReverse(col);
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                shiftRow(row);
                mergeRow(row);
                shiftRow(row);
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                shiftRowReverse(row);
                mergeRowReverse(row);
                shiftRowReverse(row);
            }
        }

        private void shiftColumn(int col) {
            for (int row = 0; row < 3; row++) {
                if (board[row][col] == 0) {
                    int temp = row;
                    while (temp + 1 < 4 && board[temp + 1][col] == 0) {
                        temp++;
                    }
                    if (temp + 1 < 4) {
                        int swap = board[row][col];
                        board[row][col] = board[temp + 1][col];
                        board[temp + 1][col] = swap;
                    }
                }
            }
        }

        private void shiftColumnReverse(int col) {
            for (int row = 3; row > 0; row--) {
                if (board[row][col] == 0) {
                    int temp = row;
                    while (temp - 1 >= 0 && board[temp - 1][col] == 0) {
                        temp--;
                    }
                    if (temp - 1 >= 0) {
                        int swap = board[row][col];
                        board[row][col] = board[temp - 1][col];
                        board[temp - 1][col] = swap;
                    }
                }
            }
        }

        private void shiftRow(int row) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == 0) {
                    int temp = col;
                    while (temp + 1 < 4 && board[row][temp + 1] == 0) {
                        temp++;
                    }
                    if (temp + 1 < 4) {
                        int swap = board[row][col];
                        board[row][col] = board[row][temp + 1];
                        board[row][temp + 1] = swap;
                    }
                }
            }
        }

        private void shiftRowReverse(int row) {
            for (int col = 3; col > 0; col--) {
                if (board[row][col] == 0) {
                    int temp = col;
                    while (temp - 1 >= 0 && board[row][temp - 1] == 0) {
                        temp--;
                    }
                    if (temp - 1 >= 0) {
                        int swap = board[row][col];
                        board[row][col] = board[row][temp - 1];
                        board[row][temp - 1] = swap;
                    }
                }
            }
        }

        private void mergeColumn(int col) {
            for (int row = 0; row < 3; row++) {
                if (board[row][col] == board[row + 1][col]) {
                    board[row][col] += board[row + 1][col];
                    score += board[row][col];
                    board[row + 1][col] = 0;
                }
            }
        }

        private void mergeColumnReverse(int col) {
            for (int row = 3; row > 0; row--) {
                if (board[row][col] == board[row - 1][col]) {
                    board[row][col] += board[row - 1][col];
                    score += board[row][col];
                    board[row - 1][col] = 0;
                }
            }
        }

        private void mergeRow(int row) {
            for (int col = 0; col < 3; col++) {
                if (board[row][col] == board[row][col + 1]) {
                    board[row][col] += board[row][col + 1];
                    score += board[row][col];
                    board[row][col + 1] = 0;
                }
            }
        }

        private void mergeRowReverse(int row) {
            for (int col = 3; col > 0; col--) {
                if (board[row][col] == board[row][col - 1]) {
                    board[row][col] += board[row][col - 1];
                    score += board[row][col];
                    board[row][col - 1] = 0;
                }
            }
        }

        private int[][] copyBoard() {
            int[][] copyBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copyBoard[i] = Arrays.copyOf(board[i], 4);
            }
            return copyBoard;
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
            int valueToSpawn = (rng.nextInt(10) == 0) ? 4 : 2;

            int currentIndex = -1;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        currentIndex++;
                        if (currentIndex == spawnIndex) {
                            board[r][c] = valueToSpawn;
                            return;
                        }
                    }
                }
            }
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}