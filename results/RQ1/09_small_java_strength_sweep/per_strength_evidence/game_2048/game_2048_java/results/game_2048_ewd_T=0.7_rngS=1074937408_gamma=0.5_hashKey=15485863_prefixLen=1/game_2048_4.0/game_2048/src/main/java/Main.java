import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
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
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[board.length][];
            for (int r = 0; r < board.length; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], board[r].length);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] == 0 || canMerge(r, c)) {
                        return false;
                    }
                }
            }
            return true;
        }

        private boolean canMerge(int r, int c) {
            int value = board[r][c];
            if (r > 0 && board[r - 1][c] == value) {
                return true;
            }
            if (r < 3 && board[r + 1][c] == value) {
                return true;
            }
            if (c > 0 && board[r][c - 1] == value) {
                return true;
            }
            if (c < 3 && board[r][c + 1] == value) {
                return true;
            }
            return false;
        }

        public boolean move(Direction dir) {
            int[][] prevBoard = copyBoard();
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
            boolean changed = !Arrays.deepEquals(prevBoard, board);
            if (changed && spawnEnabled) {
                spawn();
            }
            return changed;
        }

        private int[][] copyBoard() {
            int[][] copiedBoard = new int[board.length][];
            for (int r = 0; r < board.length; r++) {
                copiedBoard[r] = Arrays.copyOf(board[r], board[r].length);
            }
            return copiedBoard;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = -2;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int val = board[r][c];
                        int pos = r;
                        while (pos > 0 && board[pos - 1][c] == 0) {
                            board[pos][c] = 0;
                            board[--pos][c] = val;
                        }
                        if (pos > 0 && lastMergedPos != pos - 1 && board[pos][c] == board[pos - 1][c]) {
                            board[--pos][c] *= 2;
                            board[pos + 1][c] = 0;
                            score += board[pos][c];
                            lastMergedPos = pos;
                        }
                    }
                }
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = -2;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int val = board[r][c];
                        int pos = r;
                        while (pos < 3 && board[pos + 1][c] == 0) {
                            board[pos][c] = 0;
                            board[++pos][c] = val;
                        }
                        if (pos < 3 && lastMergedPos != pos + 1 && board[pos][c] == board[pos + 1][c]) {
                            board[++pos][c] *= 2;
                            board[pos - 1][c] = 0;
                            score += board[pos][c];
                            lastMergedPos = pos;
                        }
                    }
                }
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = -2;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int val = board[r][c];
                        int pos = c;
                        while (pos > 0 && board[r][pos - 1] == 0) {
                            board[r][pos] = 0;
                            board[r][--pos] = val;
                        }
                        if (pos > 0 && lastMergedPos != pos - 1 && board[r][pos] == board[r][pos - 1]) {
                            board[r][--pos] *= 2;
                            board[r][pos + 1] = 0;
                            score += board[r][pos];
                            lastMergedPos = pos;
                        }
                    }
                }
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = -2;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int val = board[r][c];
                        int pos = c;
                        while (pos < 3 && board[r][pos + 1] == 0) {
                            board[r][pos] = 0;
                            board[r][++pos] = val;
                        }
                        if (pos < 3 && lastMergedPos != pos + 1 && board[r][pos] == board[r][pos + 1]) {
                            board[r][++pos] *= 2;
                            board[r][pos - 1] = 0;
                            score += board[r][pos];
                            lastMergedPos = pos;
                        }
                    }
                }
            }
        }

        private void spawn() {
            int emptyCells = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int cellPlaced = -1;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        cellPlaced++;
                        if (cellPlaced == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                    }
                }
            }
        }

        public void reset() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], board[r].length);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}