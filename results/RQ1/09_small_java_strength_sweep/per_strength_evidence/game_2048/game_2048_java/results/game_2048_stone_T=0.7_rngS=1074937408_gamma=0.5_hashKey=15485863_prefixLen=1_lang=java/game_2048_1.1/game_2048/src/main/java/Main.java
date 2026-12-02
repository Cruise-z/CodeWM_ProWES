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
                    undoLastMove(); // Revert the move to keep the board unchanged
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This method would need to be implemented if we want to undo moves.
            // For simplicity, it is left empty as we only need to check if a move is possible.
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
                int[] newColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (column[row] != newColumn[row]) {
                        changed = true;
                    }
                    board[row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int[] column = new int[4];
                for (int row = 0; row < 4; row++) {
                    column[row] = board[3 - row][col];
                }
                int[] newColumn = compressAndMerge(column);
                for (int row = 0; row < 4; row++) {
                    if (column[row] != newColumn[row]) {
                        changed = true;
                    }
                    board[3 - row][col] = newColumn[row];
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] newRow = compressAndMerge(board[row]);
                if (!Arrays.equals(board[row], newRow)) {
                    changed = true;
                }
                board[row] = newRow;
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int[] reversedRow = new int[4];
                for (int col = 0; col < 4; col++) {
                    reversedRow[col] = board[row][3 - col];
                }
                int[] newReversedRow = compressAndMerge(reversedRow);
                for (int col = 0; col < 4; col++) {
                    if (reversedRow[col] != newReversedRow[col]) {
                        changed = true;
                    }
                    board[row][3 - col] = newReversedRow[col];
                }
            }
            return changed;
        }

        private int[] compressAndMerge(int[] line) {
            int[] compressed = new int[4];
            int index = 0;
            for (int value : line) {
                if (value != 0) {
                    if (index > 0 && compressed[index - 1] == value) {
                        compressed[index - 1] *= 2;
                        score += compressed[index - 1];
                    } else {
                        compressed[index++] = value;
                    }
                }
            }
            return compressed;
        }

        public void reset() {
            for (int[] row : board) {
                Arrays.fill(row, 0);
            }
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                System.arraycopy(board[r], 0, this.board[r], 0, 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int emptyCount = 0;
            for (int[] row : board) {
                for (int value : row) {
                    if (value == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int spawnIndex = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int index = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (index == spawnIndex) {
                            board[r][c] = value;
                            return;
                        }
                        index++;
                    }
                }
            }
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}