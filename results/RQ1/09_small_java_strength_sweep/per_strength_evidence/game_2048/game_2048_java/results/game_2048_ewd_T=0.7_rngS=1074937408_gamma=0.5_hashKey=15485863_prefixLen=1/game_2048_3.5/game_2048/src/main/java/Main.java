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
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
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

        private int[][] copyBoard() {
            int[][] copyBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copyBoard[i] = Arrays.copyOf(board[i], 4);
            }
            return copyBoard;
        }

        private void moveUp() {
            for (int col = 0; col < 4; col++) {
                int[] line = extractColumn(col);
                slideAndCombine(line);
                insertColumn(col, line);
            }
        }

        private int[] extractColumn(int col) {
            int[] line = new int[4];
            for (int row = 0; row < 4; row++) {
                line[row] = board[row][col];
            }
            return line;
        }

        private void slideAndCombine(int[] line) {
            int[] nonZero = Arrays.stream(line)
                                  .filter(value -> value != 0)
                                  .toArray();
            for (int i = 0; i < nonZero.length - 1; i++) {
                if (nonZero[i] == nonZero[i + 1]) {
                    nonZero[i] *= 2;
                    score += nonZero[i];
                    nonZero[i + 1] = 0;
                }
            }
            int[] combinedLine = shiftLeft(nonZero);
            for (int i = 0; i < 4; i++) {
                line[i] = (i < combinedLine.length) ? combinedLine[i] : 0;
            }
        }

        private int[] shiftLeft(int[] nonZero) {
            int[] shifted = new int[4];
            int index = 0;
            for (int value : nonZero) {
                if (value != 0) {
                    shifted[index++] = value;
                }
            }
            return shifted;
        }

        private void insertColumn(int col, int[] line) {
            for (int row = 0; row < 4; row++) {
                board[row][col] = line[row];
            }
        }

        private void moveDown() {
            for (int col = 0; col < 4; col++) {
                int[] line = extractColumn(col);
                flipArray(line);
                slideAndCombine(line);
                flipArray(line);
                insertColumn(col, line);
            }
        }

        private void flipArray(int[] array) {
            for (int i = 0; i < array.length / 2; i++) {
                int temp = array[i];
                array[i] = array[array.length - 1 - i];
                array[array.length - 1 - i] = temp;
            }
        }

        private void moveLeft() {
            for (int row = 0; row < 4; row++) {
                slideAndCombine(board[row]);
            }
        }

        private void moveRight() {
            for (int row = 0; row < 4; row++) {
                flipArray(board[row]);
                slideAndCombine(board[row]);
                flipArray(board[row]);
            }
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int[][] emptyPositions = getEmptyCells();
            int index = rng.nextInt(emptyPositions.length);
            board[emptyPositions[index][0]][emptyPositions[index][1]] = value;
        }

        private int[][] getEmptyCells() {
            int[][] emptyPositions = new int[16][2];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions[emptyCount++] = new int[]{r, c};
                    }
                }
            }
            return Arrays.copyOf(emptyPositions, emptyCount);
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