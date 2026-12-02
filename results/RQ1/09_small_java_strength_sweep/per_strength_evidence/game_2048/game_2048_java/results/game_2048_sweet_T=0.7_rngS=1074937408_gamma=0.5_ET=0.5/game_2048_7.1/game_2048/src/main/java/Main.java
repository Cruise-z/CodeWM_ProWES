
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
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            if (board.length != 4 || board[0].length != 4) {
                throw new IllegalArgumentException("Board must be 4x4");
            }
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

        private boolean canMoveInAnyDirection() {
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    if (i > 0 && board[i][j] == board[i - 1][j]) {
                        return true;
                    }
                    if (i < 3 && board[i][j] == board[i + 1][j]) {
                        return true;
                    }
                    if (j > 0 && board[i][j] == board[i][j - 1]) {
                        return true;
                    }
                    if (j < 3 && board[i][j] == board[i][j + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> columnValues = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        columnValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(columnValues);
                if (!merged.equals(columnValues)) {
                    moved = true;
                }
                Arrays.fill(board[col], 0);
                for (int idx = 0; idx < merged.size(); idx++) {
                    board[idx][col] = merged.get(idx);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> columnValues = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        columnValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(columnValues);
                if (!merged.equals(columnValues)) {
                    moved = true;
                }
                Arrays.fill(board[col], 0);
                for (int idx = 0; idx < merged.size(); idx++) {
                    board[3 - idx][col] = merged.get(idx);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> rowValues = new ArrayList<>();
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] != 0) {
                        rowValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(rowValues);
                if (!merged.equals(rowValues)) {
                    moved = true;
                }
                Arrays.fill(board[row], 0);
                for (int idx = 0; idx < merged.size(); idx++) {
                    board[row][idx] = merged.get(idx);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int row = 0; row < 4; row++) {
                ArrayList<Integer> rowValues = new ArrayList<>();
                for (int col = 3; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        rowValues.add(board[row][col]);
                    }
                }
                ArrayList<Integer> merged = mergeValues(rowValues);
                if (!merged.equals(rowValues)) {
                    moved = true;
                }
                Arrays.fill(board[row], 0);
                for (int idx = 0; idx < merged.size(); idx++) {
                    board[row][3 - idx] = merged.get(idx);
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private ArrayList<Integer> mergeValues(ArrayList<Integer> values) {
            ArrayList<Integer> merged = new ArrayList<>();
            for (int i = 0; i < values.size(); i++) {
                if (i + 1 < values.size() && values.get(i).equals(values.get(i + 1))) {
                    merged.add(values.get(i) * 2);
                    score += values.get(i) * 2;
                    i++; // Skip next tile
                } else {
                    merged.add(values.get(i));
                }
            }
            return merged;
        }

        private void spawnTile() {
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
            Collections.shuffle(emptyPositions, rng);
            int emptyIdx = emptyPositions.get(0);
            int emptyRow = emptyIdx / 4;
            int emptyCol = emptyIdx % 4;
            if (rng.nextInt(10) == 0) {
                board[emptyRow][emptyCol] = 4;
            } else {
                board[emptyRow][emptyCol] = 2;
            }
        }

        private int[][] deepCopyOfMatrix(int[][] matrix) {
            int[][] copy = new int[matrix.length][matrix[0].length];
            for (int r = 0; r < matrix.length; r++) {
                System.arraycopy(matrix[r], 0, copy[r], 0, matrix[r].length);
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