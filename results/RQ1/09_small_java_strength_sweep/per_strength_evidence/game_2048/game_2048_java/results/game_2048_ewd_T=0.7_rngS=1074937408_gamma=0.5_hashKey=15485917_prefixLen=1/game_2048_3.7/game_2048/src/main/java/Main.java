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
            boolean hasMoved = false;
            switch (dir) {
                case UP:
                    hasMoved = moveUp();
                    break;
                case DOWN:
                    hasMoved = moveDown();
                    break;
                case LEFT:
                    hasMoved = moveLeft();
                    break;
                case RIGHT:
                    hasMoved = moveRight();
                    break;
                default:
                    throw new IllegalArgumentException("Unknown direction");
            }
            if (hasMoved && spawnEnabled) {
                spawnOneTile();
            }
            return hasMoved;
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

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> values = getRowValues(c);
                List<Integer> newValues = slideAndMerge(values);
                moved |= !values.equals(newValues);
                setRowValues(c, newValues);
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < 4; c++) {
                List<Integer> values = getRowValuesReverse(c);
                List<Integer> newValues = slideAndMerge(values);
                Collections.reverse(newValues);
                moved |= !values.equals(newValues);
                setRowValuesReverse(c, newValues);
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> values = getColumnValues(r);
                List<Integer> newValues = slideAndMerge(values);
                moved |= !values.equals(newValues);
                setColumnValues(r, newValues);
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < 4; r++) {
                List<Integer> values = getColumnValuesReverse(r);
                List<Integer> newValues = slideAndMerge(values);
                Collections.reverse(newValues);
                moved |= !values.equals(newValues);
                setColumnValuesReverse(r, newValues);
            }
            return moved;
        }

        private List<Integer> slideAndMerge(List<Integer> values) {
            values = removeZeros(values);
            values = mergeEqualTiles(values);
            values = padWithZeros(values);
            return values;
        }

        private List<Integer> removeZeros(List<Integer> values) {
            List<Integer> nonZeroValues = new ArrayList<>();
            for (Integer value : values) {
                if (value != 0) {
                    nonZeroValues.add(value);
                }
            }
            return nonZeroValues;
        }

        private List<Integer> mergeEqualTiles(List<Integer> values) {
            if (values.size() <= 1) {
                return values;
            }
            List<Integer> mergedValues = new ArrayList<>();
            for (int i = 0; i < values.size(); i++) {
                int value = values.get(i);
                if (i < values.size() - 1 && values.get(i).equals(values.get(i + 1))) {
                    value += value;
                    score += value;
                    i++;
                }
                mergedValues.add(value);
            }
            return mergedValues;
        }

        private List<Integer> padWithZeros(List<Integer> values) {
            List<Integer> paddedValues = new ArrayList<>(values);
            while (paddedValues.size() < 4) {
                paddedValues.add(0);
            }
            return paddedValues;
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

        private List<int[]> getEmptyCells() {
            List<int[]> emptyCells = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (board[i][j] == 0) {
                        emptyCells.add(new int[]{i, j});
                    }
                }
            }
            return emptyCells;
        }

        private List<Integer> getRowValues(int col) {
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < 4; i++) {
                values.add(board[i][col]);
            }
            return values;
        }

        private void setRowValues(int col, List<Integer> values) {
            for (int i = 0; i < 4; i++) {
                board[i][col] = values.get(i);
            }
        }

        private void setRowValuesReverse(int col, List<Integer> values) {
            Collections.reverse(values);
            setRowValues(col, values);
        }

        private List<Integer> getRowValuesReverse(int col) {
            List<Integer> values = getRowValues(col);
            Collections.reverse(values);
            return values;
        }

        private List<Integer> getColumnValues(int row) {
            List<Integer> values = new ArrayList<>();
            Collections.addAll(values, board[row]);
            return values;
        }

        private void setColumnValues(int row, List<Integer> values) {
            Collections.toArray(board[row], values.toArray(new Integer[0]));
        }

        private void setColumnValuesReverse(int row, List<Integer> values) {
            Collections.reverse(values);
            setColumnValues(row, values);
        }

        private List<Integer> getColumnValuesReverse(int row) {
            List<Integer> values = getColumnValues(row);
            Collections.reverse(values);
            return values;
        }

    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}