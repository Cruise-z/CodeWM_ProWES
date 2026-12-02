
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
        private static final int SPAWN_VALUE_FOUR_PROBABILITY = 10; // 1/10 chance for 4
        
        private int[][] board;
        private Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng = new Random(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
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
            if (isMovePossible(Direction.UP) || isMovePossible(Direction.DOWN) ||
                isMovePossible(Direction.LEFT) || isMovePossible(Direction.RIGHT)) {
                return false;
            }
            return true;
        }

        public boolean move(Direction dir) {
            boolean changed = false;
            switch (dir) {
                case UP:
                    changed = moveUp();
                    break;
                case DOWN:
                    changed = moveDown();
                    break;
                case LEFT:
                    changed = moveLeft();
                    break;
                case RIGHT:
                    changed = moveRight();
                    break;
            }
            if (changed && spawnEnabled) {
                spawnTile();
            }
            return changed;
        }

        public void reset() {
            board = new int[BOARD_SIZE][BOARD_SIZE];
            rng.setSeed(DEFAULT_SEED);
            score = 0;
            spawnEnabled = true;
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
                int index = emptyCells.get(0);
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                board[index / BOARD_SIZE][index % BOARD_SIZE] = value;
            }
        }

        private boolean isMovePossible(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        for (int tr = 0; tr < r; tr++) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                tr--;
                                continue;
                            } else if (board[tr][c] == board[r][c]) {
                                if (lastMergedRow != tr) {
                                    board[tr][c] += board[r][c];
                                    board[r][c] = 0;
                                    score += board[tr][c];
                                    lastMergedRow = tr;
                                    changed = true;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int lastMergedRow = -1;
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        for (int tr = BOARD_SIZE - 1; tr > r; tr--) {
                            if (board[tr][c] == 0) {
                                board[tr][c] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                tr++;
                                continue;
                            } else if (board[tr][c] == board[r][c]) {
                                if (lastMergedRow != tr) {
                                    board[tr][c] += board[r][c];
                                    board[r][c] = 0;
                                    score += board[tr][c];
                                    lastMergedRow = tr;
                                    changed = true;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        for (int tc = 0; tc < c; tc++) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                tc--;
                                continue;
                            } else if (board[r][tc] == board[r][c]) {
                                if (lastMergedCol != tc) {
                                    board[r][tc] += board[r][c];
                                    board[r][c] = 0;
                                    score += board[r][tc];
                                    lastMergedCol = tc;
                                    changed = true;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int lastMergedCol = -1;
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        for (int tc = BOARD_SIZE - 1; tc > c; tc--) {
                            if (board[r][tc] == 0) {
                                board[r][tc] = board[r][c];
                                board[r][c] = 0;
                                changed = true;
                                tc++;
                                continue;
                            } else if (board[r][tc] == board[r][c]) {
                                if (lastMergedCol != tc) {
                                    board[r][tc] += board[r][c];
                                    board[r][c] = 0;
                                    score += board[r][tc];
                                    lastMergedCol = tc;
                                    changed = true;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = 1; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < BOARD_SIZE; c++) {
                for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 1; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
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