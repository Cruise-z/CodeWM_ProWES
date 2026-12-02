import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.rng = new Random(DEFAULT_SEED);
            this.board = new int[BOARD_SIZE][BOARD_SIZE];
            this.score = 0;
            this.spawnEnabled = true;
            spawnTwoTiles();
        }

        public int[][] getBoard() {
            return deepCopy(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            return !canMove();
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            int[][] rotatedBoard = rotate(board, dir);
            for (int i = 0; i < BOARD_SIZE; i++) {
                changed |= processRow(rotatedBoard[i]);
            }
            rotatedBoard = rotateBack(rotatedBoard, dir);
            if (changed && spawnEnabled) {
                spawnTile();
            }
            updateBoard(rotatedBoard);
            return changed;
        }

        public void reset() {
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != BOARD_SIZE || board[0].length != BOARD_SIZE) {
                throw new IllegalArgumentException("Invalid board dimensions");
            }
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnTile();
            spawnTile();
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int[][] emptyCells = getEmptyCells();
            if (emptyCells.length > 0) {
                int[] pos = emptyCells[rng.nextInt(emptyCells.length)];
                board[pos[0]][pos[1]] = value;
            }
        }

        private boolean canMove() {
            for (Direction dir : Direction.values()) {
                if (move(dir)) {
                    undoMove(dir);
                    return true;
                }
            }
            return false;
        }

        private boolean processRow(int[] row) {
            boolean changed = false;
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == row[i + 1] && row[i] != 0) {
                    row[i] *= 2;
                    score += row[i];
                    row[i + 1] = 0;
                    changed = true;
                }
            }
            for (int i = 0; i < BOARD_SIZE - 1; i++) {
                if (row[i] == 0 && row[i + 1] != 0) {
                    row[i] = row[i + 1];
                    row[i + 1] = 0;
                    changed |= processRow(row);
                }
            }
            return changed;
        }

        private int[][] rotate(int[][] board, Direction dir) {
            int[][] rotatedBoard = deepCopy(board);
            if (dir == Direction.DOWN || dir == Direction.RIGHT) {
                reverseRows(rotatedBoard);
            }
            if (dir == Direction.UP || dir == Direction.DOWN) {
                rotatedBoard = transpose(rotatedBoard);
            }
            return rotatedBoard;
        }

        private int[][] rotateBack(int[][] rotatedBoard, Direction dir) {
            if (dir == Direction.UP || dir == Direction.DOWN) {
                rotatedBoard = transpose(rotatedBoard);
            }
            if (dir == Direction.DOWN || dir == Direction.RIGHT) {
                reverseRows(rotatedBoard);
            }
            return rotatedBoard;
        }

        private void reverseRows(int[][] board) {
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    int temp = board[i][j];
                    board[i][j] = board[BOARD_SIZE - 1 - i][j];
                    board[BOARD_SIZE - 1 - i][j] = temp;
                }
            }
        }

        private int[][] transpose(int[][] board) {
            int[][] transposed = deepCopy(board);
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = i + 1; j < BOARD_SIZE; j++) {
                    int temp = transposed[i][j];
                    transposed[i][j] = transposed[j][i];
                    transposed[j][i] = temp;
                }
            }
            return transposed;
        }

        private void updateBoard(int[][] updatedBoard) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(updatedBoard[i], BOARD_SIZE);
            }
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[countEmptyCells()][2];
            for (int i = 0, index = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[index++] = new int[]{i, j};
                    }
                }
            }
            return emptyCells;
        }

        private int countEmptyCells() {
            return (int) Arrays.stream(board)
                              .flatMapToInt(Arrays::stream)
                              .filter(tile -> tile == 0)
                              .count();
        }

        private boolean[][] createBoardSnapshot() {
            boolean[][] snapshot = new boolean[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    snapshot[i][j] = board[i][j] > 0;
                }
            }
            return snapshot;
        }

        private void restoreBoardSnapshot(boolean[][] snapshot) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    board[i][j] = snapshot[i][j] ? board[i][j] : 0;
                }
            }
        }

        private void undoMove(Direction dir) {
            boolean[][] snapshot = createBoardSnapshot();
            move(opposite(dir));
            restoreBoardSnapshot(snapshot);
        }

        private Direction opposite(Direction dir) {
            if (dir == Direction.UP) return Direction.DOWN;
            if (dir == Direction.DOWN) return Direction.UP;
            if (dir == Direction.LEFT) return Direction.RIGHT;
            return Direction.LEFT;
        }

        private static int[][] deepCopy(int[][] array) {
            int[][] copy = new int[array.length][array[0].length];
            for (int i = 0; i < array.length; i++) {
                copy[i] = array[i].clone();
            }
            return copy;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}