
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
                int idx = emptyCells.get(0);
                int value = (rng.nextInt(SPAWN_VALUE_FOUR_PROBABILITY) == 0) ? 4 : 2;
                board[idx / BOARD_SIZE][idx % BOARD_SIZE] = value;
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
                changed |= processColumnUp(c);
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= processColumnDown(c);
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= processRowLeft(r);
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= processRowRight(r);
            }
            return changed;
        }

        private boolean processColumnUp(int col) {
            boolean changed = false;
            for (int r = 1; r < BOARD_SIZE; r++) {
                int cur = board[r][col];
                if (cur != 0) {
                    for (int target = 0; target < r; target++) {
                        if (board[target][col] == 0) {
                            board[target][col] = cur;
                            board[r][col] = 0;
                            changed = true;
                        } else if (board[target][col] == cur) {
                            board[target][col] += cur;
                            board[r][col] = 0;
                            score += board[target][col];
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean processColumnDown(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                int cur = board[r][col];
                if (cur != 0) {
                    for (int target = BOARD_SIZE - 1; target > r; target--) {
                        if (board[target][col] == 0) {
                            board[target][col] = cur;
                            board[r][col] = 0;
                            changed = true;
                        } else if (board[target][col] == cur) {
                            board[target][col] += cur;
                            board[r][col] = 0;
                            score += board[target][col];
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean processRowLeft(int row) {
            boolean changed = false;
            for (int c = 1; c < BOARD_SIZE; c++) {
                int cur = board[row][c];
                if (cur != 0) {
                    for (int target = 0; target < c; target++) {
                        if (board[row][target] == 0) {
                            board[row][target] = cur;
                            board[row][c] = 0;
                            changed = true;
                        } else if (board[row][target] == cur) {
                            board[row][target] += cur;
                            board[row][c] = 0;
                            score += board[row][target];
                            changed = true;
                            break;
                        } else {
                            break;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean processRowRight(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                int cur = board[row][c];
                if (cur != 0) {
                    for (int target = BOARD_SIZE - 1; target > c; target--) {
                        if (board[row][target] == 0) {
                            board[row][target] = cur;
                            board[row][c] = 0;
                            changed = true;
                        } else if (board[row][target] == cur) {
                            board[row][target] += cur;
                            board[row][c] = 0;
                            score += board[row][target];
                            changed = true;
                            break;
                        } else {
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