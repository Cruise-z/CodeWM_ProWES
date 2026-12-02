
import java.util.Arrays;
import java.util.Random;

public class Main {

    public enum Direction {
        UP, DOWN, LEFT, RIGHT
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, copiedBoard[i], 0, BOARD_SIZE);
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
            int initialHash = board.hashCode();
            compress(dir);
            if (initialHash != board.hashCode()) {
                if (spawnEnabled) {
                    spawnTile();
                }
                return true;
            }
            return false;
        }

        public void reset() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                Arrays.fill(board[i], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int emptyCount = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int current = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        if (current == spawnIndex) {
                            board[i][j] = value;
                            return;
                        }
                        current++;
                    }
                }
            }
        }

        private void compress(Direction dir) {
            int steps = 0;
            if (dir == Direction.UP || dir == Direction.DOWN) {
                steps = BOARD_SIZE;
            }
            for (int i = 0; i < steps; i++) {
                int[] line = extractLine(board, i, dir);
                int[] merged = merge(line);
                updateBoard(board, merged, i, dir);
            }
        }

        private int[] extractLine(int[][] board, int index, Direction dir) {
            int[] line = new int[BOARD_SIZE];
            switch (dir) {
                case UP:
                case DOWN:
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        line[i] = board[i][index];
                    }
                    break;
                case LEFT:
                case RIGHT:
                    line = board[index].clone();
                    break;
            }
            return line;
        }

        private void updateBoard(int[][] board, int[] merged, int index, Direction dir) {
            switch (dir) {
                case UP:
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        board[i][index] = merged[i];
                    }
                    break;
                case DOWN:
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        board[BOARD_SIZE - i - 1][index] = merged[BOARD_SIZE - i - 1];
                    }
                    break;
                case LEFT:
                    board[index] = merged;
                    break;
                case RIGHT:
                    for (int i = 0; i < BOARD_SIZE; i++) {
                        board[index][BOARD_SIZE - i - 1] = merged[BOARD_SIZE - i - 1];
                    }
                    break;
            }
        }

        private int[] reverse(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[array.length - i - 1] = array[i];
            }
            return reversed;
        }

        private int[] merge(int[] line) {
            if (line == null) {
                return new int[0];
            }
            int[] merged = new int[line.length];
            int j = 0;
            for (int i = 0; i < line.length; i++) {
                if (line[i] > 0) {
                    if ((i + 1 < line.length) && (line[i] == line[i + 1])) {
                        merged[j++] = line[i] * 2;
                        score += line[i] * 2;
                        i++; // Skip the next tile since we just merged it
                    } else {
                        merged[j++] = line[i];
                    }
                }
            }
            return merged;
        }

        private boolean canMove(Direction dir) {
            int[][] original = getBoard();
            compress(dir);
            int[][] afterMove = getBoard();
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (original[i][j] != afterMove[i][j]) {
                        setBoardFixture(original, spawnEnabled); // Reset to original state
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static void main(String[] args) {
        new Game();
    }
}