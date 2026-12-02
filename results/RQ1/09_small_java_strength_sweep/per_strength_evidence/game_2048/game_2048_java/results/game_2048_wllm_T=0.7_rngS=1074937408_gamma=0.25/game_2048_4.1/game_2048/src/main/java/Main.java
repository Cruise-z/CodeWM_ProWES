
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

class Main {
    public static void main(String[] args) {
        // Headless entrypoint that constructs a Game and returns immediately
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int WIN_THRESHOLD = 2048;
        private static final int SPAWN_PROBABILITY_OF_FOUR = 10; // 1/10 chance for 4 instead of 2
        private static final long DEFAULT_SEED = 123456789L;
        
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            score = 0;
            spawnEnabled = true;
            rng = new Random(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            int[][] copiedBoard = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, copiedBoard[r], 0, BOARD_SIZE);
            }
            return copiedBoard;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] >= WIN_THRESHOLD) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 ||
                        (r > 0 && board[r][c] == board[r - 1][c]) ||
                        (r < BOARD_SIZE - 1 && board[r][c] == board[r + 1][c]) ||
                        (c > 0 && board[r][c] == board[r][c - 1]) ||
                        (c < BOARD_SIZE - 1 && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            switch (dir) {
                case LEFT:
                    return swipeLeft();
                case RIGHT:
                    return swipeRight();
                case UP:
                    return swipeUp();
                case DOWN:
                    return swipeDown();
                default:
                    throw new IllegalArgumentException("Invalid direction");
            }
        }

        private boolean swipeLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int[] row = new int[BOARD_SIZE];
                System.arraycopy(board[r], 0, row, 0, BOARD_SIZE);
                compress(row);
                merge(row);
                compress(row);
                if (!Arrays.equals(row, board[r])) {
                    System.arraycopy(row, 0, board[r], 0, BOARD_SIZE);
                    moved = true;
                }
            }
            if (moved && spawnEnabled) {
                spawnTile();
            }
            return moved;
        }

        private boolean swipeRight() {
            flipBoardHorizontally();
            boolean moved = swipeLeft();
            flipBoardHorizontally();
            return moved;
        }

        private boolean swipeUp() {
            rotateBoardClockwise(-1);
            boolean moved = swipeLeft();
            rotateBoardClockwise(1);
            return moved;
        }

        private boolean swipeDown() {
            rotateBoardClockwise(1);
            boolean moved = swipeLeft();
            rotateBoardClockwise(-1);
            return moved;
        }

        private void compress(int[] row) {
            for (int r = 0, i = 0; r < BOARD_SIZE; r++) {
                if (row[r] != 0) {
                    if (r != i) {
                        row[i] = row[r];
                        row[r] = 0;
                    }
                    i++;
                }
            }
        }

        private void merge(int[] row) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (row[r] == row[r + 1]) {
                    row[r] += row[r + 1];
                    score += row[r];
                    row[r + 1] = 0;
                    r++; // prevent consecutive merges in a single swipe
                }
            }
        }

        private void spawnTile() {
            List<Integer> emptyIndices = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyIndices.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyIndices.isEmpty()) {
                int idx = emptyIndices.get(rng.nextInt(emptyIndices.size()));
                int value = (rng.nextInt(SPAWN_PROBABILITY_OF_FOUR) == 0) ? 4 : 2;
                board[idx / BOARD_SIZE][idx % BOARD_SIZE] = value;
            }
        }

        private void flipBoardHorizontally() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE / 2; c++) {
                    int temp = board[r][c];
                    board[r][c] = board[r][BOARD_SIZE - 1 - c];
                    board[r][BOARD_SIZE - 1 - c] = temp;
                }
            }
        }

        private void rotateBoardClockwise(int turns) {
            for (; turns < 0; turns++) turns += 4; // handle negative turns by normalizing to 0..3
            for (; turns > 4; turns -= 4); // handle turns > 4 by normalizing to 0..3
            for (int t = 0; t < turns; t++) {
                int[][] rotatedBoard = new int[BOARD_SIZE][BOARD_SIZE];
                for (int r = 0; r < BOARD_SIZE; r++) {
                    for (int c = 0; c < BOARD_SIZE; c++) {
                        rotatedBoard[c][BOARD_SIZE - 1 - r] = board[r][c];
                    }
                }
                System.arraycopy(rotatedBoard, 0, board, 0, board.length);
            }
        }

        public void reset() {
            score = 0;
            spawnEnabled = true;
            for (int r = 0; r < BOARD_SIZE; r++) {
                Arrays.fill(board[r], 0);
            }
            rng.setSeed(DEFAULT_SEED);
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, BOARD_SIZE);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }
    }

    public static enum Direction {
        LEFT,
        RIGHT,
        UP,
        DOWN
    }
}