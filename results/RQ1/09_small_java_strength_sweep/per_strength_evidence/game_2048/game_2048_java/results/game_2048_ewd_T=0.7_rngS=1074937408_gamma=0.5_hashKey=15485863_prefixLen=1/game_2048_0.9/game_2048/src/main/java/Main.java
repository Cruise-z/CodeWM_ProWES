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
                for (int cell : row) {
                    if (cell >= 2048) {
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
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == board[r][c + 1]) {
                        return false;
                    }
                }
            }
            for (int c = 0; c < 4; c++) {
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == board[r + 1][c]) {
                        return false;
                    }
                }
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
                spawn();
            }
            return changed;
        }

        public void reset() {
            for (int r = 0; r < 4; r++) {
                Arrays.fill(board[r], 0);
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
            int value = rng.nextInt(10) == 0 ? 4 : 2;
            int emptyCount = 0;
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int targetIndex = rng.nextInt(emptyCount);
            int currentIndex = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (currentIndex == targetIndex) {
                            board[r][c] = value;
                            return;
                        }
                        currentIndex++;
                    }
                }
            }
        }

        private boolean hasEmptyCells() {
            for (int[] row : board) {
                for (int cell : row) {
                    if (cell == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = {board[0][c], board[1][c], board[2][c], board[3][c]};
                int[] compressed = compress(column);
                changed |= !Arrays.equals(column, compressed);
                board[0][c] = compressed[0];
                board[1][c] = compressed[1];
                board[2][c] = compressed[2];
                board[3][c] = compressed[3];
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int[] column = {board[3][c], board[2][c], board[1][c], board[0][c]};
                int[] compressed = compress(column);
                changed |= !Arrays.equals(column, compressed);
                board[3][c] = compressed[0];
                board[2][c] = compressed[1];
                board[1][c] = compressed[2];
                board[0][c] = compressed[3];
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = {board[r][0], board[r][1], board[r][2], board[r][3]};
                int[] compressed = compress(row);
                changed |= !Arrays.equals(row, compressed);
                board[r][0] = compressed[0];
                board[r][1] = compressed[1];
                board[r][2] = compressed[2];
                board[r][3] = compressed[3];
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int[] row = {board[r][3], board[r][2], board[r][1], board[r][0]};
                int[] compressed = compress(row);
                changed |= !Arrays.equals(row, compressed);
                board[r][3] = compressed[0];
                board[r][2] = compressed[1];
                board[r][1] = compressed[2];
                board[r][0] = compressed[3];
            }
            return changed;
        }

        private int[] compress(int[] arr) {
            int[] result = new int[4];
            int index = 0;
            for (int i = 0; i < 4; i++) {
                if (arr[i] != 0) {
                    if (index > 0 && result[index - 1] == arr[i]) {
                        result[index - 1] *= 2;
                        score += result[index - 1];
                    } else {
                        result[index++] = arr[i];
                    }
                }
            }
            return result;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}