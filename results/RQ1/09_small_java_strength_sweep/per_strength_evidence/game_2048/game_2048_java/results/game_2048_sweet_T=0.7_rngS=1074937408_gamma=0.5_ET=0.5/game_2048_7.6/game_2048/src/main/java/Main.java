
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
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
           (board = new int[4][4]);
            score = 0;
            spawnEnabled = true;
            rng = new Random(123456789L);
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            return deepCopyOfMatrix(board);
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canHorizontalShiftBoard() && !canVerticalShiftBoard();
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return shiftBoard(new Shifter(this::transpose));
                case DOWN:
                    return shiftBoard(new Shifter(this::transpose).after(this::invertBoard).after(this::transpose));
                case LEFT:
                    return shiftBoard(new Shifter());
                case RIGHT:
                    return shiftBoard(new Shifter(this::invertBoard).after(this::transpose).after(this::transpose).after(this::invertBoard));
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        public void reset() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = deepCopyOfMatrix(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int num : row) {
                    if (num == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canHorizontalShiftBoard() {
            for (int[] row : board) {
                if (isPossibleLeftShift(row)) {
                    return true;
                }
            }
            return false;
        }

        private boolean canVerticalShiftBoard() {
            for (int col = 0; col < 4; col++) {
                if (isPossibleLeftShift(columnToArray(col))) {
                    return true;
                }
            }
            return false;
        }

        private boolean isPossibleLeftShift(int[] row) {
            for (int i = 0; i < 3; i++) {
                if (row[i] > 0 && row[i] == row[i + 1]) {
                    return true;
                }

                if (row[i] == 0 && row[i + 1] > 0) {
                    return true;
                }
            }
            return false;
        }

        private boolean shiftBoard(Shifter shifter) {
            if (!shifter.shiftMatrix(board)) {
                return false;
            }
            if (spawnEnabled) {
                spawnTile();
            }
            return true;
        }

        private int[] columnToArray(int colNumber) {
            int[] array = new int[4];
            for (int r = 0; r < 4; r++) {
                array[r] = board[r][colNumber];
            }
            return array;
        }

        private int[][] transpose(final int[][] matrix) {
            for (int r = 0; r < matrix.length; r++) {
                for (int c = r; c < matrix.length; c++) {
                    int entry = matrix[r][c];
                    matrix[r][c] = matrix[c][r];
                    matrix[c][r] = entry;
                }
            }
            return matrix;
        }

        private int[][] invertBoard(final int[][] matrix) {
            for (int r = 0; r < matrix.length; r++) {
                flipArray(matrix[r]);
            }
            return matrix;
        }

        private void flipArray(int[] arr) {
            for (int left = 0, right = arr.length - 1; left < right; left++, right--) {
                int entry = arr[left];
                arr[left] = arr[right];
                arr[right] = entry;
            }
        }

        private boolean shiftLeft(int[] row) {
            List<Integer> newRow = new ArrayList<>();
            for (int num : row) {
                if (num == 0) continue;
                if (!newRow.isEmpty() && newRow.get(newRow.size() - 1).equals(num)) {
                    int lastEntry = newRow.remove(newRow.size() - 1);
                    newRow.add(lastEntry * 2);
                    score += lastEntry * 2;
                } else {
                    newRow.add(num);
                }
            }
            Collections.fill(newRow, 0);
            for (int idx = 0; idx < row.length; idx++) {
                row[idx] = newRow.get(idx);
            }
            return newRow.stream().anyMatch(x -> x != 0);
        }

        private int[][] deepCopyOfMatrix(int[][] matrix) {
            return Arrays.stream(matrix).map(arr -> arr.clone()).toArray(int[][]::new);
        }

        private void spawnTile() {
            List<Pair<Integer, Integer>> emptyPositions = new ArrayList<>();
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(new Pair<>(r, c));
                    }
                }
            }
            if (emptyPositions.isEmpty()) {
                return;
            }

            Pair<Integer, Integer> selectedPosition = emptyPositions.get(rng.nextInt(emptyPositions.size()));
            if (rng.nextInt(10) == 0) {
                board[selectedPosition.getKey()][selectedPosition.getValue()] = 4;
            } else {
                board[selectedPosition.getKey()][selectedPosition.getValue()] = 2;
            }
        }
    }

    public static class Direction {
        public static final Direction UP = new Direction("UP");
        public static final Direction DOWN = new Direction("DOWN");
        public static final Direction LEFT = new Direction("LEFT");
        public static final Direction RIGHT = new Direction("RIGHT");

        private final String name;

        private Direction(String name) {
            this.name = name;
        }

        @Override
        public String toString() {
            return name;
        }
    }

    private static class Shifter {
        private final List<TransformFunction> transforms;
        private TransformFunction shiftOperation;

        private Shifter(TransformFunction... initialFunctions) {
            shiftOperation = Main.Game::shiftLeft;
            transforms = new ArrayList<>(Arrays.asList(initialFunctions));
        }

        private Shifter after(TransformFunction function) {
            transforms.add(function);
            return this;
        }

        private boolean shiftMatrix(int[][] matrix) {
            for (TransformFunction transform : transforms) {
                transform.transform(matrix);
            }
            boolean isBoardChanged = shiftOperation.shift(matrix);
            Collections.reverse(transforms);
            for (TransformFunction transform : transforms) {
                transform.transform(matrix);
            }
            return isBoardChanged;
        }
    }

    interface TransformFunction {
        abstract void transform(int[][] matrix);
    }

    static class Pair<K, V> {
        private final K key;
        private final V value;

        private Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        private K getKey() {
            return key;
        }

        private V getValue() {
            return value;
        }
    }
}