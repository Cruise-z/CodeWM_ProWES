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
                for (int r = 0; r < 4; r++) {
                    for (int c = 0; c < 4; c++) {
                        if (board[r][c] == 0) {
                            if (count == target) {
                                board[r][c] = value;
                                return;
                            }
                            count++;
                        }
                    }
                }
            }
        }

        private int[][] cloneBoard(int[][] original) {
            int[][] cloned = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(original[i], 0, cloned[i], 0, 4);
            }
            return cloned;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                compressColumnUp(c);
                mergeColumnUp(c);
                compressColumnUp(c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                compressColumnDown(c);
                mergeColumnDown(c);
                compressColumnDown(c);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                compressRowLeft(r);
                mergeRowLeft(r);
                compressRowLeft(r);
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                compressRowRight(r);
                mergeRowRight(r);
                compressRowRight(r);
            }
        }

        private void compressColumnUp(int col) {
            for (int i = 0; i < 3; i++) {
                if (board[i][col] == 0) {
                    for (int j = i + 1; j < 4; j++) {
                        if (board[j][col] != 0) {
                            board[i][col] = board[j][col];
                            board[j][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressColumnDown(int col) {
            for (int i = 3; i > 0; i--) {
                if (board[i][col] == 0) {
                    for (int j = i - 1; j >= 0; j--) {
                        if (board[j][col] != 0) {
                            board[i][col] = board[j][col];
                            board[j][col] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowLeft(int row) {
            for (int i = 0; i < 3; i++) {
                if (board[row][i] == 0) {
                    for (int j = i + 1; j < 4; j++) {
                        if (board[row][j] != 0) {
                            board[row][i] = board[row][j];
                            board[row][j] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowRight(int row) {
            for (int i = 3; i > 0; i--) {
                if (board[row][i] == 0) {
                    for (int j = i - 1; j >= 0; j--) {
                        if (board[row][j] != 0) {
                            board[row][i] = board[row][j];
                            board[row][j] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void mergeColumnUp(int col) {
            for (int i = 0; i < 3; i++) {
                if (board[i][col] == board[i + 1][col] && board[i][col] != 0) {
                    board[i][col] += board[i + 1][col];
                    score += board[i][col];
                    board[i + 1][col] = 0;
                }
            }
        }

        private void mergeColumnDown(int col) {
            for (int i = 3; i > 0; i--) {
                if (board[i][col] == board[i - 1][col] && board[i][col] != 0) {
                    board[i][col] += board[i - 1][col];
                    score += board[i][col];
                    board[i - 1][col] = 0;
                }
            }
        }

        private void mergeRowLeft(int row) {
            for (int i = 0; i < 3; i++) {
                if (board[row][i] == board[row][i + 1] && board[row][i] != 0) {
                    board[row][i] += board[row][i + 1];
                    score += board[row][i];
                    board[row][i + 1] = 0;
                }
            }
        }

        private void mergeRowRight(int row) {
            for (int i = 3; i > 0; i--) {
                if (board[row][i] == board[row][i - 1] && board[row][i] != 0) {
                    board[row][i] += board[row][i - 1];
                    score += board[row][i];
                    board[row][i - 1] = 0;
                }
            }
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 0; r < 3; r++) {
                            if (board[r][c] == 0 || board[r][c] == board[r + 1][c]) {
                                return true;
                            }
                        }
                    }
                    break;
                case DOWN:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 3; r > 0; r--) {
                            if (board[r][c] == 0 || board[r][c] == board[r - 1][c]) {
                                return true;
                            }
                        }
                    }
                    break;
                case LEFT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 0; c < 3; c++) {
                            if (board[r][c] == 0 || board[r][c] == board[r][c + 1]) {
                                return true;
                            }
                        }
                    }
                    break;
                case RIGHT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 3; c > 0; c--) {
                            if (board[r][c] == 0 || board[r][c] == board[r][c - 1]) {
                                return true;
                            }
                        }
                    }
                    break;
            }
            return false;
        }
    }

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}