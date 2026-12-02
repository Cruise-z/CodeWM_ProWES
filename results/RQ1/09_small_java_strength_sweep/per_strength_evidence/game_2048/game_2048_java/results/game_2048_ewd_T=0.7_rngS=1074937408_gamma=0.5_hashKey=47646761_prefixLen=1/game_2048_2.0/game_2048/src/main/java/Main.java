
import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private final Random rng;
        private final int[][] board;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
            spawnTile();
            spawnTile();
        }

        public int[][] getBoard() {
            int[][] copy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                copy[r] = Arrays.copyOf(board[r], BOARD_SIZE);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (canMove(Direction.UP) || canMove(Direction.DOWN) || canMove(Direction.LEFT) || canMove(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            int[][] originalBoard = deepCopy(board);

            compress(dir);
            int mergedScore = merge(dir);
            compress(dir);

            if (!Arrays.deepEquals(originalBoard, board)) {
                changed = true;
                score += mergedScore;
                if (spawnEnabled) {
                    spawnTile();
                }
            }
            return changed;
        }

        public void reset() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(DEFAULT_SEED);
            spawnTile();
            spawnTile();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawnTile() {
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;

            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }

            if (emptyCount == 0) {
                return;
            }

            int spawnIndex = rng.nextInt(emptyCount);
            int currentEmpty = 0;

            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        if (currentEmpty == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentEmpty++;
                    }
                }
            }
        }

        private void compress(Direction dir) {
            int stepR = dir == Direction.DOWN ? -1 : (dir == Direction.UP ? 1 : 0);
            int stepC = dir == Direction.RIGHT ? -1 : (dir == Direction.LEFT ? 1 : 0);
            int startR = dir == Direction.DOWN ? BOARD_SIZE - 1 : (dir == Direction.UP ? 0 : (stepR == 0 ? 0 : (stepR == 1 ? BOARD_SIZE - 1 : 0)));
            int startC = dir == Direction.RIGHT ? BOARD_SIZE - 1 : (dir == Direction.LEFT ? 0 : (stepC == 0 ? 0 : (stepC == 1 ? BOARD_SIZE - 1 : 0)));

            for (int r = startR; 0 <= r && r < BOARD_SIZE; r += stepR) {
                for (int c = startC; 0 <= c && c < BOARD_SIZE; c += stepC) {
                    int targetR = r;
                    int targetC = c;

                    while (isValidPosition(targetR + stepR, targetC + stepC) && board[targetR + stepR][targetC + stepC] == 0) {
                        targetR += stepR;
                        targetC += stepC;
                    }

                    board[targetR][targetC] = board[r][c];
                    board[r][c] = 0;
                }
            }
        }

        private int merge(Direction dir) {
            int stepR = dir == Direction.DOWN ? -1 : (dir == Direction.UP ? 1 : 0);
            int stepC = dir == Direction.RIGHT ? -1 : (dir == Direction.LEFT ? 1 : 0);
            int startR = dir == Direction.DOWN ? BOARD_SIZE - 1 : (dir == Direction.UP ? 0 : (stepR == 0 ? 0 : (stepR == 1 ? BOARD_SIZE - 1 : 0)));
            int startC = dir == Direction.RIGHT ? BOARD_SIZE - 1 : (dir == Direction.LEFT ? 0 : (stepC == 0 ? 0 : (stepC == 1 ? BOARD_SIZE - 1 : 0)));

            int mergedScore = 0;

            for (int r = startR; 0 <= r && r < BOARD_SIZE; r += stepR) {
                for (int c = startC; 0 <= c && c < BOARD_SIZE; c += stepC) {
                    int nextR = r + stepR;
                    int nextC = c + stepC;

                    if (isValidPosition(nextR, nextC) && board[nextR][nextC] == board[r][c]) {
                        board[r][c] += board[nextR][nextC];
                        board[nextR][nextC] = 0;
                        mergedScore += board[r][c];
                    }
                }
            }

            return mergedScore;
        }

        private boolean canMove(Direction dir) {
            int stepR = dir == Direction.DOWN ? -1 : (dir == Direction.UP ? 1 : 0);
            int stepC = dir == Direction.RIGHT ? -1 : (dir == Direction.LEFT ? 1 : 0);
            int startR = dir == Direction.DOWN ? BOARD_SIZE - 1 : (dir == Direction.UP ? 0 : (stepR == 0 ? 0 : (stepR == 1 ? BOARD_SIZE - 1 : 0)));
            int startC = dir == Direction.RIGHT ? BOARD_SIZE - 1 : (dir == Direction.LEFT ? 0 : (stepC == 0 ? 0 : (stepC == 1 ? BOARD_SIZE - 1 : 0)));

            for (int r = startR; 0 <= r && r < BOARD_SIZE; r += stepR) {
                for (int c = startC; 0 <= c && c < BOARD_SIZE; c += stepC) {
                    int targetR = r + stepR;
                    int targetC = c + stepC;

                    if (isValidPosition(targetR, targetC) && (board[r][c] == 0 || board[r][c] == board[targetR][targetC])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean isValidPosition(int r, int c) {
            return r >= 0 && r < BOARD_SIZE && c >= 0 && c < BOARD_SIZE;
        }

        private int[][] deepCopy(int[][] original) {
            int[][] copy = new int[original.length][];
            for (int i = 0; i < original.length; i++) {
                copy[i] = Arrays.copyOf(original[i], original[i].length);
            }
            return copy;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}