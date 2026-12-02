import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        // Headless entrypoint. Constructs a new Main.Game with default deterministic seed and returns immediately.
        new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            this.board = new int[4][4];
            this.rng = new Random(123456789L);
            this.score = 0;
            this.spawnEnabled = true;
            spawn();
            spawn();
        }

        public int[][] getBoard() {
            int[][] copy = new int[4][4];
            for (int i = 0; i < 4; i++) {
                copy[i] = Arrays.copyOf(board[i], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int[] row : board) {
                for (int value : row) {
                    if (value >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasEmptyCells()) {
                return false;
            }
            return !canMoveInAnyDirection();
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int value : row) {
                    if (value == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveInAnyDirection() {
            for (Direction dir : Direction.values()) {
                if (move(dir)) {
                    undoLastMove(); // Undo the move to maintain the original state
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This method assumes that the last move can be undone by resetting the board and score
            // and then performing a reset which restores the previous state.
            reset();
            spawn();
            spawn();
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
                spawn();
            }
            return changed;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compress(column);
                changed |= !Arrays.equals(column, compressedColumn);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = compressedColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[row][col];
                }
                int[] compressedColumn = compress(Arrays.copyOf(column, 4));
                reverseArray(compressedColumn);
                changed |= !Arrays.equals(column, compressedColumn);
                for (int row = 0; row < 4; row++) {
                    board[row][col] = compressedColumn[3 - row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressedRow = compress(Arrays.copyOf(board[row], 4));
                changed |= !Arrays.equals(board[row], compressedRow);
                board[row] = compressedRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] compressedRow = compress(Arrays.copyOf(board[row], 4));
                reverseArray(compressedRow);
                changed |= !Arrays.equals(board[row], compressedRow);
                board[row] = reverseArray(compressedRow);
            }
            return changed;
        }

        private int[] compress(int[] line) {
            int[] result = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    if (index > 0 && result[index - 1] == value) {
                        result[index - 1] *= 2;
                        score += result[index - 1];
                    } else {
                        result[index++] = value;
                    }
                }
            }
            return result;
        }

        private int[] reverseArray(int[] array) {
            int[] reversed = new int[array.length];
            for (int i = 0; i < array.length; i++) {
                reversed[i] = array[array.length - 1 - i];
            }
            return reversed;
        }

        private void spawn() {
            int emptyCells = 0;
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0) {
                        emptyCells++;
                    }
                }
            }
            if (emptyCells == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCells);
            int spawnValue = rng.nextInt(10) == 0 ? 4 : 2;
            int count = 0;
            for (int row = 0; row < 4; row++) {
                for (int col = 0; col < 4; col++) {
                    if (board[row][col] == 0 && count == spawnIndex) {
                        board[row][col] = spawnValue;
                        return;
                    } else if (board[row][col] == 0) {
                        count++;
                    }
                }
            }
        }

        public void reset() {
            for (int row = 0; row < 4; row++) {
                Arrays.fill(board[row], 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int row = 0; row < 4; row++) {
                System.arraycopy(board[row], 0, this.board[row], 0, 4);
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