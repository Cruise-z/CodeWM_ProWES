import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private int[][] board;
        private int score;
        private boolean spawnEnabled;
        private Random rng;

        public Game() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawnTwoTiles();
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
                    if ((i > 0 && board[i][j] == board[i - 1][j]) ||
                        (i < 3 && board[i][j] == board[i + 1][j]) ||
                        (j > 0 && board[i][j] == board[i][j - 1]) ||
                        (j < 3 && board[i][j] == board[i][j + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean hasChanged = false;
            switch (dir) {
                case UP:
                    hasChanged = moveUp();
                    break;
                case DOWN:
                    hasChanged = moveDown();
                    break;
                case LEFT:
                    hasChanged = moveLeft();
                    break;
                case RIGHT:
                    hasChanged = moveRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (hasChanged && spawnEnabled) {
                spawnOneTile();
            }
            return hasChanged;
        }

        public void reset() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTwoTiles();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Invalid board size");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTwoTiles() {
            spawnOneTile();
            spawnOneTile();
        }

        private void spawnOneTile() {
            List<int[]> emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                int[] cell = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[cell[0]][cell[1]] = value;
            }
        }

        private List<int[]> getEmptyCells() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            Collections.shuffle(emptyCells, rng);
            return emptyCells;
        }

        private boolean moveUp() {
            boolean hasChanged = false;
            for (int c = 0; c < 4; c++) {
                int[] column = getColumn(c);
                int[] mergedColumn = mergeColumn(column);
                if (!isSame(column, mergedColumn)) {
                    hasChanged = true;
                }
                setColumn(c, mergedColumn);
            }
            return hasChanged;
        }

        private boolean moveDown() {
            rotateBoardClockwise();
            rotateBoardClockwise();
            boolean hasChanged = moveUp();
            rotateBoardClockwise();
            rotateBoardClockwise();
            return hasChanged;
        }

        private boolean moveLeft() {
            rotateBoardClockwise();
            rotateBoardClockwise();
            rotateBoardClockwise();
            boolean hasChanged = moveUp();
            rotateBoardClockwise();
            return hasChanged;
        }

        private boolean moveRight() {
            rotateBoardClockwise();
            boolean hasChanged = moveUp();
            rotateBoardClockwise();
            rotateBoardClockwise();
            rotateBoardClockwise();
            return hasChanged;
        }

        private int[] mergeColumn(int[] column) {
            int[] mergedColumn = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (column[i] != 0) {
                    if (index > 0 && mergedColumn[index - 1] == column[i]) {
                        mergedColumn[index - 1] *= 2;
                        score += mergedColumn[index - 1];
                    } else {
                        mergedColumn[index] = column[i];
                        index++;
                    }
                }
            }
            return mergedColumn;
        }

        private void setColumn(int col, int[] column) {
            for (int i = 0; i < 4; i++) {
                board[i][col] = column[i];
            }
        }

        private int[] getColumn(int col) {
            int[] column = new int[4];
            for (int i = 0; i < 4; i++) {
                column[i] = board[i][col];
            }
            return column;
        }

        private void rotateBoardClockwise() {
            int[][] rotated = new int[4][4];
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    rotated[j][3 - i] = board[i][j];
                }
            }
            board = rotated;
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

        private boolean isSame(int[] arr1, int[] arr2) {
            if (arr1.length != arr2.length) {
                return false;
            }
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    return false;
                }
            }
            return true;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}