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
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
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
            if (canMove()) {
                return false;
            }
            return true;
        }

        private boolean canMove() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0 ||
                        (i > 0 && board[i][j] == board[i - 1][j]) ||
                        (i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j > 0 && board[i][j] == board[i][j - 1]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean move(Direction dir) {
            int[][] prevBoard = copyBoard(board);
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
            boolean changed = !Arrays.deepEquals(prevBoard, board);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private int[][] copyBoard(int[][] original) {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(original[i], 4);
            }
            return copy;
        }

        private void moveUp() {
            for (int j = 0; j < 4; j++) {
                int[] column = {board[0][j], board[1][j], board[2][j], board[3][j]};
                slideAndMerge(column);
                board[0][j] = column[0];
                board[1][j] = column[1];
                board[2][j] = column[2];
                board[3][j] = column[3];
            }
        }

        private void moveDown() {
            for (int j = 0; j < 4; j++) {
                int[] column = {board[3][j], board[2][j], board[1][j], board[0][j]};
                slideAndMerge(column);
                board[3][j] = column[0];
                board[2][j] = column[1];
                board[1][j] = column[2];
                board[0][j] = column[3];
            }
        }

        private void moveLeft() {
            for (int i = 0; i < 4; i++) {
                slideAndMerge(board[i]);
            }
        }

        private void moveRight() {
            for (int i = 0; i < 4; i++) {
                int[] row = {board[i][3], board[i][2], board[i][1], board[i][0]};
                slideAndMerge(row);
                board[i][3] = row[0];
                board[i][2] = row[1];
                board[i][1] = row[2];
                board[i][0] = row[3];
            }
        }

        private void slideAndMerge(int[] line) {
            int[] nonZero = new int[4];
            int index = 0;
            for (int num : line) {
                if (num != 0) {
                    nonZero[index++] = num;
                }
            }
            for (int i = 0; i < 3; i++) {
                if (nonZero[i] == nonZero[i + 1]) {
                    nonZero[i] *= 2;
                    score += nonZero[i];
                    nonZero[i + 1] = 0;
                }
            }
            index = 0;
            for (int i = 0; i < 4; i++) {
                if (nonZero[i] != 0) {
                    line[index++] = nonZero[i];
                }
            }
            for (; index < 4; index++) {
                line[index] = 0;
            }
        }

        private void spawn() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        if (currentIndex == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        currentIndex++;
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
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}