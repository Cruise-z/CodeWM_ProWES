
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
           (board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            return copyBoard(board);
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
            return !canMove();
        }

        public boolean move(Direction dir) {
            if (!spawnEnabled && boardUnchangedAfterMove(dir)) {
                return false;
            }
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
            rng.reseed(123456789L);
            score = 0;
            spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            this.board = copyBoard(board);
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int col = 0; col < 4; col++) {
                ArrayList<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 0; row < 4; row++) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                if (moveHelper(nonZeroValues)) {
                    moved = true;
                }
                Arrays.fill(board[col], 0);
                for (int idx = 0; idx < nonZeroValues.size(); idx++) {
                    board[idx][col] = nonZeroValues.get(idx);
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
                ArrayList<Integer> nonZeroValues = new ArrayList<>();
                for (int row = 3; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        nonZeroValues.add(board[row][col]);
                    }
                }
                if (moveHelper(nonZeroValues)) {
                    moved = true;
                }
                Arrays.fill(board[col], 0);
                for (int idx = 0; idx < nonZeroValues.size(); idx++) {
                    board[3 - idx][col] = nonZeroValues.get(idx);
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
                ArrayList<Integer> nonZeroValues = new ArrayList<>(Arrays.asList(board[row]));
                if (moveHelper(nonZeroValues)) {
                    moved = true;
                }
                Arrays.fill(board[row], 0);
                for (int idx = 0; idx < nonZeroValues.size(); idx++) {
                    board[row][idx] = nonZeroValues.get(idx);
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
                ArrayList<Integer> nonZeroValues = new ArrayList<>(Arrays.asList(board[row]));
                Collections.reverse(nonZeroValues);
                if (moveHelper(nonZeroValues)) {
                    moved = true;
                }
                Arrays.fill(board[row], 0);
                for (int idx = 0; idx < nonZeroValues.size(); idx++) {
                    board[row][3 - idx] = nonZeroValues.get(idx);
                }
            }
            if (moved && spawnEnabled) {
                spawn();
            }
            return moved;
        }

        private boolean moveHelper(List<Integer> nonZeroValues) {
            if (nonZeroValues size() <= 1) {
                return false;
            }
            boolean moved = false;
            for (int idx = 0; idx < nonZeroValues.size() - 1; idx++) {
                if (nonZeroValues.get(idx).equals(nonZeroValues.get(idx + 1))) {
                    int sum = nonZeroValues.get(idx) + nonZeroValues.get(idx + 1);
                    nonZeroValues.set(idx, sum);
                    nonZeroValues.remove(idx + 1);
                    score += sum;
                    moved = true;
                }
            }
            return moved;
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

        private boolean canMove() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r + 1 < 4 && board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                    if (c + 1 < 4 && board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean boardUnchangedAfterMove(Direction dir) {
            int[][] tempBoard = copyBoard(board);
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
            boolean result = Arrays.deepEquals(board, tempBoard);
            board = tempBoard;
            return result;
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
            if (!emptyPositions.isEmpty()) {
                int index = rng.nextInt(emptyPositions.size());
                int emptyCell = emptyPositions.get(index);
                int rowIndex = emptyCell / 4;
                int colIndex = emptyCell % 4;
                board[rowIndex][colIndex] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copy[r], 0, 4);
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