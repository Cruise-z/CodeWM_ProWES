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
                slideAndMerge(c);
            }
        }

        private void moveDown() {
            for (int c = 0; c < 4; c++) {
                slideAndMerge(11 - c); // reverse order
            }
        }

        private void moveLeft() {
            for (int r = 0; r < 4; r++) {
                slideAndMerge(r);
            }
        }

        private void moveRight() {
            for (int r = 0; r < 4; r++) {
                slideAndMerge(11 - r); // reverse order
            }
        }

        private void slideAndMerge(int i) {
            int[] line;
            int offset;
            int stride;
            int[] result = {0, 0, 0, 0, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE};

            if (i < 4) {
                line = board[i];
                stride = 0;
                offset = -4 * stride - 1;
            } else if (i < 8) {
                line = board[(i % 4)];
                stride = -4;
                offset = -i + stride * -4 + stride - 1;
            } else if (i < 12) {
                line = result;
                stride = -1;
                offset = -4 * stride - 1;
                board[(i % 4)] = line;
            } else {
                line = result;
                stride = -1;
                offset = -i + stride * -4 + stride - 1;
                board[(7 - (i % 4))] = line;
            }

            int lastTileIndex = -2;

            for (int j = 0, k; (k = j + offset) <= 0; j += stride) {
                if (line[-k] == 0) continue;
                if (lastTileIndex != -2 && lastTileIndex != -k && line[lastTileIndex] == line[-k]) {
                    int t = line[-k] * 2;
                    score += t;
                    result[lastTileIndex] = t;
                    result[k] = Integer.MAX_VALUE;
                    lastTileIndex = -2;
                } else {
                    result[k] = line[-k];
                    lastTileIndex = -k;
                }
            }
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            emptyCount = -1;
            for (int r = 0; r < board.length; r++) {
                for (int c = 0; c < board[r].length; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                        if (emptyCount == index) {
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
            for (int r = 0; r < board.length; r++) {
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