
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Game with default deterministic seed and returns immediately.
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
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            return deepCopyBoard(board);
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
            return !canMoveInAnyDirection();
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case UP:
                    return moveUp();
                case DOWN:
                    return moveDown();
                case LEFT:
                    return moveLeft();
                case RIGHT:
                    return moveRight();
                default:
                    return false;
            }
        }

        public void reset() {
            board = new int[4][4];
            rng.setSeed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = deepCopyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> column = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        column.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(column);
                if (!Arrays.equals(toArray(merged), column.toArray(new Integer[0]))) {
                    moved = true;
                }
                column = new ArrayList<>(Collections.nCopies(4 - merged.size(), 0));
                column.addAll(merged);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = column.get(row);
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> column = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        column.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(column);
                if (!Arrays.equals(toArray(merged), column.toArray(new Integer[0]))) {
                    moved = true;
                }
                column = new ArrayList<>(Collections.nCopies(4 - merged.size(), 0));
                column.addAll(0, merged);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = column.get(3 - row);
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> line = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        line.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(line);
                if (!Arrays.equals(toArray(merged), line.toArray(new Integer[0]))) {
                    moved = true;
                }
                line = new ArrayList<>(Collections.nCopies(4 - merged.size(), 0));
                line.addAll(merged);
                for (int col = 0; col < 4; col++) {
                    board[row][col] = line.get(col);
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> line = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        line.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(line);
                if (!Arrays.equals(toArray(merged), line.toArray(new Integer[0]))) {
                    moved = true;
                }
                line = new ArrayList<>(Collections.nCopies(4 - merged.size(), 0));
                line.addAll(0, merged);
                for (int col = 0; col < 4; col++) {
                    board[row][col] = line.get(3 - col);
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private ArrayList<Integer> mergeValues(List<Integer> numbers) {
            ArrayList<Integer> merged = new ArrayList<>();
            for (int i = 0; i < numbers.size(); i++) {
                if (i + 1 < numbers.size() && numbers.get(i).equals(numbers.get(i + 1))) {
                    merged.add(numbers.get(i) * 2);
                    score += numbers.get(i) * 2;
                    i++;
                } else {
                    merged.add(numbers.get(i));
                }
            }
            return merged;
        }

        private int[][] deepCopyBoard(int[][] board) {
            int[][] copy = new int[board.length][board[0].length];
            for (int r = 0; r < board.length; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, board[r].length);
            }
            return copy;
        }

        private int[] toArray(List<Integer> list) {
            int[] array = new int[list.size()];
            for (int i = 0; i < list.size(); i++) {
                array[i] = list.get(i);
            }
            return array;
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

        private boolean canMoveInAnyDirection() {
            return couldMove(board) || couldMove(transpose(board));
        }

        private boolean couldMove(int[][] grid) {
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[r].length - 1; c++) {
                    if (grid[r][c] == grid[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private int[][] transpose(int[][] grid) {
            int[][] transposed = new int[grid[0].length][grid.length];
            for (int r = 0; r < grid.length; r++) {
                for (int c = 0; c < grid[r].length; c++) {
                    transposed[c][r] = grid[r][c];
                }
            }
            return transposed;
        }

        private void spawn() {
            List<Integer> emptyPositions = new ArrayList<>();
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions.add(r * 4 + c);
                    }
                }
            }
            if (emptyPositions.isEmpty()) {
                return;
            }
            int index = rng.nextInt(emptyPositions.size());
            int location = emptyPositions.get(index);
            int num = (rng.nextInt(10) == 0) ? 4 : 2;
            board[location / 4][location % 4] = num;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}