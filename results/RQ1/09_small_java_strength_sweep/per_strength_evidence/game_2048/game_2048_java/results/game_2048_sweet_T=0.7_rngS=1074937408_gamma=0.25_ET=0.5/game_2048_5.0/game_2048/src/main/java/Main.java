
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
                isBoardChanged |= mergeColumnUp(c);
                compressColumnUp(c);
            }
            return isBoardChanged;
        }

        private boolean slideDown() {
            boolean isBoardChanged = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                compressColumnDown(c);
                isBoardChanged |= mergeColumnDown(c);
                compressColumnDown(c);
            }
            return isBoardChanged;
        }

        private boolean slideLeft() {
            boolean isBoardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowLeft(r);
                isBoardChanged |= mergeRowLeft(r);
                compressRowLeft(r);
            }
            return isBoardChanged;
        }

        private boolean slideRight() {
            boolean isBoardChanged = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                compressRowRight(r);
                isBoardChanged |= mergeRowRight(r);
                compressRowRight(r);
            }
            return isBoardChanged;
        }

        private void compressColumnUp(int c) {
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == 0) {
                    for (int r1 = r + 1; r1 < BOARD_SIZE; r1++) {
                        if (board[r1][c] != 0) {
                            board[r][c] = board[r1][c];
                            board[r1][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressColumnDown(int c) {
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == 0) {
                    for (int r1 = r - 1; r1 >= 0; r1--) {
                        if (board[r1][c] != 0) {
                            board[r][c] = board[r1][c];
                            board[r1][c] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowLeft(int r) {
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[r][c] == 0) {
                    for (int c1 = c + 1; c1 < BOARD_SIZE; c1++) {
                        if (board[r][c1] != 0) {
                            board[r][c] = board[r][c1];
                            board[r][c1] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private void compressRowRight(int r) {
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[r][c] == 0) {
                    for (int c1 = c - 1; c1 >= 0; c1--) {
                        if (board[r][c1] != 0) {
                            board[r][c] = board[r][c1];
                            board[r][c1] = 0;
                            break;
                        }
                    }
                }
            }
        }

        private boolean mergeColumnUp(int c) {
            boolean isBoardChanged = false;
            for (int r = 0; r < BOARD_SIZE - 1; r++) {
                if (board[r][c] == board[r + 1][c] && board[r][c] != 0) {
                    board[r][c] += board[r + 1][c];
                    board[r + 1][c] = 0;
                    score += board[r][c];
                    isBoardChanged = true;
                }
            }
            return isBoardChanged;
        }

        private boolean mergeColumnDown(int c) {
            boolean isBoardChanged = false;
            for (int r = BOARD_SIZE - 1; r > 0; r--) {
                if (board[r][c] == board[r - 1][c] && board[r][c] != 0) {
                    board[r][c] += board[r - 1][c];
                    board[r - 1][c] = 0;
                    score += board[r][c];
                    isBoardChanged = true;
                }
            }
            return isBoardChanged;
        }

        private boolean mergeRowLeft(int r) {
            boolean isBoardChanged = false;
            for (int c = 0; c < BOARD_SIZE - 1; c++) {
                if (board[r][c] == board[r][c + 1] && board[r][c] != 0) {
                    board[r][c] += board[r][c + 1];
                    board[r][c + 1] = 0;
                    score += board[r][c];
                    isBoardChanged = true;
                }
            }
            return isBoardChanged;
        }

        private boolean mergeRowRight(int r) {
            boolean isBoardChanged = false;
            for (int c = BOARD_SIZE - 1; c > 0; c--) {
                if (board[r][c] == board[r][c - 1] && board[r][c] != 0) {
                    board[r][c] += board[r][c - 1];
                    board[r][c - 1] = 0;
                    score += board[r][c];
                    isBoardChanged = true;
                }
            }
            return isBoardChanged;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}