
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
                    return canMoveInDirection((r, c) -> (r + 1 < BOARD_SIZE), (r, c) -> board[r + 1][c]);
                case DOWN:
                    return canMoveInDirection((r, c) -> (r - 1 >= 0), (r, c) -> board[r - 1][c]);
                case LEFT:
                    return canMoveInDirection((r, c) -> (c + 1 < BOARD_SIZE), (r, c) -> board[r][c + 1]);
                case RIGHT:
                    return canMoveInDirection((r, c) -> (c - 1 >= 0), (r, c) -> board[r][c - 1]);
            }
            return false;
        }

        private boolean canMoveInDirection(CoordinatePredicate nextPredicate, TileValueProvider tileValueProvider) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && nextPredicate.test(r, c) && (board[r][c] == tileValueProvider.apply(r, c) || tileValueProvider.apply(r, c) == 0)) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int writePos = 0;
                Integer lastVal = null;
                for (int r = 0; r < BOARD_SIZE; r++) {
                    if (board[r][c] != 0) {
                        if (lastVal == null) {
                            lastVal = board[r][c];
                        } else if (board[r][c] == lastVal) {
                            board[writePos][c] = lastVal * 2;
                            score += lastVal * 2;
                            writePos++;
                            lastVal = null;
                            moved = true;
                        } else {
                            board[writePos][c] = lastVal;
                            writePos++;
                            lastVal = board[r][c];
                            if (writePos != r) {
                                moved = true;
                            }
                        }
                    }
                }
                if (lastVal != null) {
                    board[writePos][c] = lastVal;
                    writePos++;
                    if (writePos != BOARD_SIZE) {
                        moved = true;
                    }
                }
                while (writePos < BOARD_SIZE) {
                    board[writePos][c] = 0;
                    writePos++;
                }
            }
            return moved;
        }

        private boolean moveDown() {
            boolean moved = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                int writePos = BOARD_SIZE - 1;
                Integer lastVal = null;
                for (int r = BOARD_SIZE - 1; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        if (lastVal == null) {
                            lastVal = board[r][c];
                        } else if (board[r][c] == lastVal) {
                            board[writePos][c] = lastVal * 2;
                            score += lastVal * 2;
                            writePos--;
                            lastVal = null;
                            moved = true;
                        } else {
                            board[writePos][c] = lastVal;
                            writePos--;
                            lastVal = board[r][c];
                            if (writePos != r) {
                                moved = true;
                            }
                        }
                    }
                }
                if (lastVal != null) {
                    board[writePos][c] = lastVal;
                    writePos--;
                    if (writePos != -1) {
                        moved = true;
                    }
                }
                while (writePos >= 0) {
                    board[writePos][c] = 0;
                    writePos--;
                }
            }
            return moved;
        }

        private boolean moveLeft() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int writePos = 0;
                Integer lastVal = null;
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0) {
                        if (lastVal == null) {
                            lastVal = board[r][c];
                        } else if (board[r][c] == lastVal) {
                            board[r][writePos] = lastVal * 2;
                            score += lastVal * 2;
                            writePos++;
                            lastVal = null;
                            moved = true;
                        } else {
                            board[r][writePos] = lastVal;
                            writePos++;
                            lastVal = board[r][c];
                            if (writePos != c) {
                                moved = true;
                            }
                        }
                    }
                }
                if (lastVal != null) {
                    board[r][writePos] = lastVal;
                    writePos++;
                    if (writePos != BOARD_SIZE) {
                        moved = true;
                    }
                }
                while (writePos < BOARD_SIZE) {
                    board[r][writePos] = 0;
                    writePos++;
                }
            }
            return moved;
        }

        private boolean moveRight() {
            boolean moved = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                int writePos = BOARD_SIZE - 1;
                Integer lastVal = null;
                for (int c = BOARD_SIZE - 1; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        if (lastVal == null) {
                            lastVal = board[r][c];
                        } else if (board[r][c] == lastVal) {
                            board[r][writePos] = lastVal * 2;
                            score += lastVal * 2;
                            writePos--;
                            lastVal = null;
                            moved = true;
                        } else {
                            board[r][writePos] = lastVal;
                            writePos--;
                            lastVal = board[r][c];
                            if (writePos != c) {
                                moved = true;
                            }
                        }
                    }
                }
                if (lastVal != null) {
                    board[r][writePos] = lastVal;
                    writePos--;
                    if (writePos != -1) {
                        moved = true;
                    }
                }
                while (writePos >= 0) {
                    board[r][writePos] = 0;
                    writePos--;
                }
            }
            return moved;
        }

        private interface CoordinatePredicate {
            boolean test(int row, int col);
        }

        private interface TileValueProvider {
            int apply(int row, int col);
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}