
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint
        new Game();
    }

    public static class Game {
        private static final int BOARD_SIZE = 4;
        private static final long DEFAULT_SEED = 123456789L;
        private static final int INITIAL_TILE_COUNT = 2;
        private static final int SPAWN_VAL_PROB = 10; // 1/10 chance for value 4
        
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            init();
            for (int i = 0; i < INITIAL_TILE_COUNT; i++) {
                spawnTile();
            }
        }

        public int[][] getBoard() {
            int[][] boardCopy = new int[BOARD_SIZE][BOARD_SIZE];
            for (int r = 0; r < BOARD_SIZE; r++) {
                System.arraycopy(board[r], 0, boardCopy[r], 0, BOARD_SIZE);
            }
            return boardCopy;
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
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0 || (r + 1 < BOARD_SIZE && board[r][c] == board[r + 1][c]) 
                            || (c + 1 < BOARD_SIZE && board[r][c] == board[r][c + 1])) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean isBoardChanged = false;
            switch (dir) {
                case UP:
                    isBoardChanged = slideUp();
                    break;
                case DOWN:
                    isBoardChanged = slideDown();
                    break;
                case LEFT:
                    isBoardChanged = slideLeft();
                    break;
                case RIGHT:
                    isBoardChanged = slideRight();
                    break;
            }

            if (isBoardChanged && spawnEnabled) {
                spawnTile();
            }

            return isBoardChanged;
        }

        public void reset() {
            init();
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

        private void init() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
        }

        private void spawnTile() {
            List<Integer> emptyCells = new ArrayList<>();
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] == 0) {
                        emptyCells.add(r * BOARD_SIZE + c);
                    }
                }
            }
            if (!emptyCells.isEmpty()) {
                Collections.shuffle(emptyCells, rng);
                int idx = emptyCells.get(0);
                int value = (rng.nextInt(SPAWN_VAL_PROB) == 0) ? 4 : 2;
                board[idx / BOARD_SIZE][idx % BOARD_SIZE] = value;
            }
        }

        private boolean slideUp() {
            boolean isBoardChanged = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnUp(c);
                compressColumnUp(c);
                for (int r = 0; r < BOARD_SIZE - 1; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        board[r][c] += board[r + 1][c];
                        board[r + 1][c] = 0;
                        score += board[r][c];
                        isBoardChanged = true;
                    }
                }
                compressColumnUp(c);
            }
            return isBoardChanged;
        }

        private boolean slideDown() {
            boolean isBoardChanged = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnDown(c);
                compressColumnDown(c);
                for (int r = BOARD_SIZE - 1; r > 0; r--) {
                    if (board[r][c] == board[r - 1][c]) {
                        board[r][c] += board[r - 1][c];
                        board[r - 1][c] = 0;
                        score += board[r][c];
                        isBoardChanged = true;
                    }
                }
                compressColumnDown(c);
            }
            return isBoardChanged;
        }

        private boolean slideLeft() {
            boolean isBoardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowLeft(r);
                compressRowLeft(r);
                for (int c = 0; c < BOARD_SIZE - 1; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        board[r][c] += board[r][c + 1];
                        board[r][c + 1] = 0;
                        score += board[r][c];
                        isBoardChanged = true;
                    }
                }
                compressRowLeft(r);
            }
            return isBoardChanged;
        }

        private boolean slideRight() {
            boolean isBoardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowRight(r);
                compressRowRight(r);
                for (int c = BOARD_SIZE - 1; c > 0; c--) {
                    if (board[r][c] == board[r][c - 1]) {
                        board[r][c] += board[r][c - 1];
                        board[r][c - 1] = 0;
                        score += board[r][c];
                        isBoardChanged = true;
                    }
                }
                compressRowRight(r);
            }
            return isBoardChanged;
        }

        private void compressRowLeft(int row) {
            for (int col = 0; col < BOARD_SIZE - 1; col++) {
                if (board[row][col] == 0) {
                    for (int shiftCol = col + 1; shiftCol < BOARD_SIZE; shiftCol++) {
                        board[row][shiftCol - 1] = board[row][shiftCol];
                        board[row][shiftCol] = 0;
                    }
                }
            }
        }

        private void compressRowRight(int row) {
            for (int col = BOARD_SIZE - 1; col > 0; col--) {
                if (board[row][col] == 0) {
                    for (int shiftCol = col - 1; shiftCol >= 0; shiftCol--) {
                        board[row][shiftCol + 1] = board[row][shiftCol];
                        board[row][shiftCol] = 0;
                    }
                }
            }
        }

        private void compressColumnUp(int col) {
            for (int row = 0; row < BOARD_SIZE - 1; row++) {
                if (board[row][col] == 0) {
                    for (int shiftRow = row + 1; shiftRow < BOARD_SIZE; shiftRow++) {
                        board[shiftRow - 1][col] = board[shiftRow][col];
                        board[shiftRow][col] = 0;
                    }
                }
            }
        }

        private void compressColumnDown(int col) {
            for (int row = BOARD_SIZE - 1; row > 0; row--) {
                if (board[row][col] == 0) {
                    for (int shiftRow = row - 1; shiftRow >= 0; shiftRow--) {
                        board[shiftRow + 1][col] = board[shiftRow][col];
                        board[shiftRow][col] = 0;
                    }
                }
            }
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}