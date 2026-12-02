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
                if (row[i] == 0) {
                    int temp = row[i];
                    row[i] = row[i + 1];
                    row[i + 1] = temp;
                    changed |= (temp != row[i]);
                }
            }
            return changed;
        }

        private int[][] rotate(int[][] board, Direction dir) {
            int[][] rotatedBoard = deepCopy(board);
            if (dir == Direction.UP) {
                rotateClockwise90(rotatedBoard);
            } else if (dir == Direction.DOWN) {
                rotateCounterClockwise90(rotatedBoard);
            } else if (dir == Direction.RIGHT) {
                rotateClockwise90(rotatedBoard);
                rotateClockwise90(rotatedBoard);
            }
            return rotatedBoard;
        }

        private int[][] rotateBack(int[][] board, Direction dir) {
            int[][] rotatedBoard = deepCopy(board);
            if (dir == Direction.UP) {
                rotateCounterClockwise90(rotatedBoard);
            } else if (dir == Direction.DOWN) {
                rotateClockwise90(rotatedBoard);
            } else if (dir == Direction.RIGHT) {
                rotateCounterClockwise90(rotatedBoard);
                rotateCounterClockwise90(rotatedBoard);
            }
            return rotatedBoard;
        }

        private void rotateClockwise90(int[][] board) {
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                for (int j = i; j < BOARD_SIZE - 1 - i; j++) {
                    int temp = board[i][j];
                    board[i][j] = board[BOARD_SIZE - 1 - j][i];
                    board[BOARD_SIZE - 1 - j][i] = board[BOARD_SIZE - 1 - i][BOARD_SIZE - 1 - j];
                    board[BOARD_SIZE - 1 - i][BOARD_SIZE - 1 - j] = board[j][BOARD_SIZE - 1 - i];
                    board[j][BOARD_SIZE - 1 - i] = temp;
                }
            }
        }

        private void rotateCounterClockwise90(int[][] board) {
            for (int i = 0; i < BOARD_SIZE / 2; i++) {
                for (int j = i; j < BOARD_SIZE - 1 - i; j++) {
                    int temp = board[i][j];
                    board[i][j] = board[j][BOARD_SIZE - 1 - i];
                    board[j][BOARD_SIZE - 1 - i] = board[BOARD_SIZE - 1 - i][BOARD_SIZE - 1 - j];
                    board[BOARD_SIZE - 1 - i][BOARD_SIZE - 1 - j] = board[BOARD_SIZE - 1 - j][i];
                    board[BOARD_SIZE - 1 - j][i] = temp;
                }
            }
        }

        private void updateBoard(int[][] board) {
            for (int i = 0; i < BOARD_SIZE; i++) {
                this.board[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
        }

        private void undoMove(Direction dir) {
            if (dir == Direction.UP) {
                rotateCounterClockwise90(board);
            } else if (dir == Direction.DOWN) {
                rotateClockwise90(board);
            } else if (dir == Direction.RIGHT) {
                rotateClockwise90(board);
                rotateClockwise90(board);
            }
            processRows();
            if (dir == Direction.UP) {
                rotateClockwise90(board);
            } else if (dir == Direction.DOWN) {
                rotateCounterClockwise90(board);
            } else if (dir == Direction.RIGHT) {
                rotateCounterClockwise90(board);
                rotateCounterClockwise90(board);
            }
        }

        private void processRows() {
            for (int i = 0; i < BOARD_SIZE; i++) {
                processRow(board[i]);
            }
        }

        private int[][] getEmptyCells() {
            int[][] emptyCells = new int[countEmptyCells()][2];
            int index = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        emptyCells[index++] = new int[]{i, j};
                    }
                }
            }
            return emptyCells;
        }

        private int countEmptyCells() {
            int count = 0;
            for (int i = 0; i < BOARD_SIZE; i++) {
                for (int j = 0; j < BOARD_SIZE; j++) {
                    if (board[i][j] == 0) {
                        count++;
                    }
                }
            }
            return count;
        }

        private static int[][] deepCopy(int[][] board) {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int i = 0; i < BOARD_SIZE; i++) {
                copy[i] = Arrays.copyOf(board[i], BOARD_SIZE);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}