
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Thin entrypoint that constructs a new Game and returns immediately
        new Game();
    }

    public static class Game {
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public int[][] getBoard() {
            // Return a defensive deep copy of the board
            int[][] copiedBoard = new int[4][4];
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, 4);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return false;
                    }
                }
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (r > 0 && board[r][c] == board[r - 1][c]) {
                        return false;
                    }
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                    if (c > 0 && board[r][c] == board[r][c - 1]) {
                        return false;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int originalScore = score;
            boolean boardChanged = false;

            switch (dir) {
                case UP:
                    boardChanged = moveUp();
                    break;
                case DOWN:
                    boardChanged = moveDown();
                    break;
                case LEFT:
                    boardChanged = moveLeft();
                    break;
                case RIGHT:
                    boardChanged = moveRight();
                    break;
            }

            if (originalScore != score || boardChanged) {
                if (spawnEnabled) {
                    spawn();
                }
            }

            return boardChanged;
        }

        public void reset() {
            board = new int[4][4];
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            for (int i = 0; i < 2; i++) {
                spawn();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCellsCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCellsCount++;
                    }
                }
            }

            if (emptyCellsCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCellsCount);
            int spawnedValue = rng.nextInt(10) == 0 ? 4 : 2;

            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (spawnIndex-- == 0) {
                            board[r][c] = spawnedValue;
                            return;
                        }
                    }
                }
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                System.arraycopy(board[0], c, column, 0, 4);

                compress(column);

                boolean merged = merge(column);

                System.arraycopy(column, 0, board[0], c, 4);

                if (!Arrays.equals(column, new int[]{board[0][c], board[1][c], board[2][c], board[3][c]})) {
                    changed = true;
                }

                if (merged) {
                    compress(column);
                    System.arraycopy(column, 0, board[0], c, 4);
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = new int[4];
                System.arraycopy(board[0], c, column, 0, 4);

                invertArray(column);

                compress(column);

                boolean merged = merge(column);

                System.arraycopy(column, 0, board[0], c, 4);

                if (!Arrays.equals(column, new int[]{board[0][c], board[1][c], board[2][c], board[3][c]})) {
                    changed = true;
                }

                if (merged) {
                    compress(column);
                    System.arraycopy(column, 0, board[0], c, 4);
                }

                invertArray(board[0]);
                invertArray(board[1]);
                invertArray(board[2]);
                invertArray(board[3]);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                System.arraycopy(board[r], 0, row, 0, 4);

                compress(row);

                boolean merged = merge(row);

                System.arraycopy(row, 0, board[r], 0, 4);

                if (!Arrays.equals(row, new int[]{board[r][0], board[r][1], board[r][2], board[r][3]})) {
                    changed = true;
                }

                if (merged) {
                    compress(row);
                    System.arraycopy(row, 0, board[r], 0, 4);
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = new int[4];
                System.arraycopy(board[r], 0, row, 0, 4);

                invertArray(row);

                compress(row);

                boolean merged = merge(row);

                System.arraycopy(row, 0, board[r], 0, 4);

                if (!Arrays.equals(row, new int[]{board[r][0], board[r][1], board[r][2], board[r][3]})) {
                    changed = true;
                }

                if (merged) {
                    compress(row);
                    System.arraycopy(row, 0, board[r], 0, 4);
                }

                invertArray(board[r]);
            }
            return changed;
        }

        private void compress(int[] arr) {
            int lastNonZero = 0;
            for (int i = 1; i < 4; i++) {
                if (arr[i] != 0) {
                    if (arr[lastNonZero] == 0) {
                        arr[lastNonZero] = arr[i];
                        arr[i] = 0;
                    } else {
                        lastNonZero++;
                        if (lastNonZero != i) {
                            arr[lastNonZero] = arr[i];
                            arr[i] = 0;
                        }
                    }
                }
            }
        }

        private boolean merge(int[] arr) {
            boolean merged = false;
            for (int i = 0; i < 3; i++) {
                if (arr[i] == arr[i + 1] && arr[i] != 0) {
                    arr[i] += arr[i + 1];
                    score += arr[i];
                    arr[i + 1] = 0;
                    merged = true;
                }
            }
            return merged;
        }

        private void invertArray(int[] arr) {
            for (int i = 0; i < arr.length / 2; i++) {
                int temp = arr[i];
                arr[i] = arr[arr.length - 1 - i];
                arr[arr.length - 1 - i] = temp;
            }
        }

        private boolean canMove() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                    if (r > 0 && board[r][c] == board[r - 1][c]) {
                        return true;
                    }
                    if (r < 3 && board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                    if (c > 0 && board[r][c] == board[r][c - 1]) {
                        return true;
                    }
                    if (c < 3 && board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}