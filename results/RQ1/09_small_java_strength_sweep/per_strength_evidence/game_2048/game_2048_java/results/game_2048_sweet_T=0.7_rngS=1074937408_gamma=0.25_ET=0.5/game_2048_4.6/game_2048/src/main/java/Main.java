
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

        private boolean canMoveInDirection(CoordinatePredicate nextPredicate, NextValueProvider nextValueProvider) {
            for (int r = 0; r < BOARD_SIZE; r++) {
                for (int c = 0; c < BOARD_SIZE; c++) {
                    if (board[r][c] != 0 && nextPredicate.test(r, c) && (nextValueProvider.apply(r, c) == 0 || nextValueProvider.apply(r, c) == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideUpColumn(c);
            }
            return changed;
        }

        private boolean slideUpColumn(int col) {
            boolean changed = false;
            for (int r = 1; r < BOARD_SIZE; r++) {
                if (board[r][col] != 0) {
                    for (int targetRow = 0; targetRow < r; targetRow++) {
                        if (board[targetRow][col] == 0 || board[targetRow][col] == board[r][col]) {
                            changed = true;
                            if (board[targetRow][col] == board[r][col]) {
                                board[targetRow][col] += board[r][col];
                                score += board[targetRow][col];
                                board[r][col] = 0;
                                break;
                            } else if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[r][col];
                                board[r][col] = 0;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < BOARD_SIZE; c++) {
                changed |= slideDownColumn(c);
            }
            return changed;
        }

        private boolean slideDownColumn(int col) {
            boolean changed = false;
            for (int r = BOARD_SIZE - 2; r >= 0; r--) {
                if (board[r][col] != 0) {
                    for (int targetRow = BOARD_SIZE - 1; targetRow > r; targetRow--) {
                        if (board[targetRow][col] == 0 || board[targetRow][col] == board[r][col]) {
                            changed = true;
                            if (board[targetRow][col] == board[r][col]) {
                                board[targetRow][col] += board[r][col];
                                score += board[targetRow][col];
                                board[r][col] = 0;
                                break;
                            } else if (board[targetRow][col] == 0) {
                                board[targetRow][col] = board[r][col];
                                board[r][col] = 0;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideLeftRow(r);
            }
            return changed;
        }

        private boolean slideLeftRow(int row) {
            boolean changed = false;
            for (int c = 1; c < BOARD_SIZE; c++) {
                if (board[row][c] != 0) {
                    for (int targetCol = 0; targetCol < c; targetCol++) {
                        if (board[row][targetCol] == 0 || board[row][targetCol] == board[row][c]) {
                            changed = true;
                            if (board[row][targetCol] == board[row][c]) {
                                board[row][targetCol] += board[row][c];
                                score += board[row][targetCol];
                                board[row][c] = 0;
                                break;
                            } else if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][c];
                                board[row][c] = 0;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < BOARD_SIZE; r++) {
                changed |= slideRightRow(r);
            }
            return changed;
        }

        private boolean slideRightRow(int row) {
            boolean changed = false;
            for (int c = BOARD_SIZE - 2; c >= 0; c--) {
                if (board[row][c] != 0) {
                    for (int targetCol = BOARD_SIZE - 1; targetCol > c; targetCol--) {
                        if (board[row][targetCol] == 0 || board[row][targetCol] == board[row][c]) {
                            changed = true;
                            if (board[row][targetCol] == board[row][c]) {
                                board[row][targetCol] += board[row][c];
                                score += board[row][targetCol];
                                board[row][c] = 0;
                                break;
                            } else if (board[row][targetCol] == 0) {
                                board[row][targetCol] = board[row][c];
                                board[row][c] = 0;
                            }
                        }
                    }
                }
            }
            return changed;
        }

        private interface CoordinatePredicate {
            boolean test(int row, int col);
        }

        private interface NextValueProvider {
            int apply(int row, int col);
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}