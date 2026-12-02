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
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copyBoard = new int[4][4];
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, copyBoard[i], 0, 4);
            }
            return copyBoard;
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
            if (!isBoardFull()) {
                return false;
            }
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (canMergeWithNeighbor(i, j)) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean moved = false;
            switch (dir) {
                case UP:
                    moved = slideUp();
                    break;
                case DOWN:
                    moved = slideDown();
                    break;
                case LEFT:
                    moved = slideLeft();
                    break;
                case RIGHT:
                    moved = slideRight();
                    break;
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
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
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
            for (int i = 0; i < 4; i++) {
                System.arraycopy(board[i], 0, this.board[i], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            List<int[]> emptyCells = getEmptyCells();
            if (!emptyCells.isEmpty()) {
                int[] position = emptyCells.get(rng.nextInt(emptyCells.size()));
                int value = (rng.nextInt(10) == 0) ? 4 : 2;
                board[position[0]][position[1]] = value;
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
            return emptyCells;
        }

        private boolean slideUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = getColumn(col);
                int[] compressedColumn = compress(column);
                int[] mergedColumn = merge(compressedColumn);
                moved |= !equalArrays(column, mergedColumn);
                setColumn(col, mergedColumn);
            }
            return moved;
        }

        private boolean slideDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                int[] column = getColumn(col);
                int[] reversedColumn = reverseArray(column);
                int[] compressedColumn = compress(reversedColumn);
                int[] mergedColumn = merge(compressedColumn);
                reversedColumn = reverseArray(mergedColumn);
                moved |= !equalArrays(column, reversedColumn);
                setColumn(col, reversedColumn);
            }
            return moved;
        }

        private boolean slideLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = board[row];
                int[] compressedRow = compress(rowArray);
                int[] mergedRow = merge(compressedRow);
                moved |= !equalArrays(rowArray, mergedRow);
                board[row] = mergedRow;
            }
            return moved;
        }

        private boolean slideRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                int[] rowArray = board[row];
                int[] reversedRow = reverseArray(rowArray);
                int[] compressedRow = compress(reversedRow);
                int[] mergedRow = merge(compressedRow);
                reversedRow = reverseArray(mergedRow);
                moved |= !equalArrays(rowArray, reversedRow);
                board[row] = reversedRow;
            }
            return moved;
        }

        private int[] compress(int[] arr) {
            int[] compressed = new int[arr.length];
            int index = 0;
            for (int num : arr) {
                if (num != 0) {
                    compressed[index++] = num;
                }
            }
            return compressed;
        }

        private int[] merge(int[] arr) {
            int[] merged = new int[arr.length];
            int index = 0;
            while (index < arr.length - 1) {
                if (arr[index] == arr[index + 1] && arr[index] != 0) {
                    merged[index] = arr[index] * 2;
                    score += merged[index];
                    index += 2;
                } else {
                    merged[index] = arr[index];
                    index++;
                }
            }
            if (index == arr.length - 1) {
                merged[index] = arr[index];
            }
            return merged;
        }

        private int[] reverseArray(int[] arr) {
            int[] reversed = new int[arr.length];
            for (int i = 0; i < arr.length; i++) {
                reversed[i] = arr[arr.length - 1 - i];
            }
            return reversed;
        }

        private int[] getColumn(int col) {
            int[] column = new int[4];
            for (int row = 0; row < 4; row++) {
                column[row] = board[row][col];
            }
            return column;
        }

        private void setColumn(int col, int[] column) {
            for (int row = 0; row < 4; row++) {
                board[row][col] = column[row];
            }
        }

        private boolean isBoardFull() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMergeWithNeighbor(int row, int col) {
            if (row < 3 && board[row][col] == board[row + 1][col]) {
                return true;
            }
            if (col < 3 && board[row][col] == board[row][col + 1]) {
                return true;
            }
            if (row > 0 && board[row][col] == board[row - 1][col]) {
                return true;
            }
            if (col > 0 && board[row][col] == board[row][col - 1]) {
                return true;
            }
            return false;
        }

        private boolean equalArrays(int[] arr1, int[] arr2) {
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