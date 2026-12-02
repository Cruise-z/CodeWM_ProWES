import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint, constructs a new Game and returns immediately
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
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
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
            if (hasZeroCell()) {
                return false;
            }
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if ((r > 0 && board[r][c] == board[r - 1][c]) ||
                        (r < 3 && board[r][c] == board[r + 1][c]) ||
                        (c > 0 && board[r][c] == board[r][c - 1]) ||
                        (c < 3 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            int[][] prevBoard = copyBoard(board);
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
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private boolean hasZeroCell() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int spawnValue = (rng.nextInt(10) == 0) ? 4 : 2;
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && currentIndex++ == spawnIndex) {
                        board[r][c] = spawnValue;
                        return;
                    }
                }
            }
        }

        private int[][] copyBoard(int[][] board) {
            int[][] copy = new int[4][4];
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
        }

        private void moveUp() {
            for (int c = 0; c < 4; c++) {
                int[] column = extractColumn(c);
                column = compress(column);
                column = merge(column);
                insertColumn(c, column);
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                int[] column = extractColumn(c);
                column = reverse(compress(reverse(column)));
                column = reverse(merge(reverse(column)));
                insertColumn(c, column);
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                board[r] = compress(board[r]);
                board[r] = merge(board[r]);
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                board[r] = reverse(compress(reverse(board[r])));
                board[r] = reverse(merge(reverse(board[r])));
            }
        }

        private int[] extractColumn(int col) {
            int[] column = new int[4];
            for (int r = 0; r < 4; r++) {
                column[r] = board[r][col];
            }
            return column;
        }

        private void insertColumn(int col, int[] column) {
            for (int r = 0; r < 4; r++) {
                board[r][col] = column[r];
            }
        }

        private int[] compress(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    compressed[index++] = value;
                }
            }
            return compressed;
        }

        private int[] merge(int[] line) {
            int[] merged = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (line[i] == 0) {
                    continue;
                }
                if (i < 3 && line[i] == line[i + 1]) {
                    merged[index++] = line[i] * 2;
                    score += line[i] * 2;
                    i++;
                } else {
                    merged[index++] = line[i];
                }
            }
            return merged;
        }

        private int[] reverse(int[] line) {
            int[] reversed = new int[4];
            for (int i = 0; i < 4; i++) {
                reversed[i] = line[3 - i];
            }
            return reversed;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}