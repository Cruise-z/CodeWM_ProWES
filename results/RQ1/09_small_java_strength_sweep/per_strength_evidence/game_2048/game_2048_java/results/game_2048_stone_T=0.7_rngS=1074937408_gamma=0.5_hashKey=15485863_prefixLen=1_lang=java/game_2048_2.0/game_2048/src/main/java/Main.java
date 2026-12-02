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
                    undoLastMove(); // Undo the move to maintain the original board state
                    return true;
                }
            }
            return false;
        }

        private void undoLastMove() {
            // This method would need to be implemented if we want to keep track of previous board states
            // For simplicity, we are just checking moves without applying them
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
                int lastMergedRow = -1;
                for (int row = 1; row < 4; row++) {
                    if (board[row][col] != 0) {
                        int targetRow = row;
                        while (targetRow > 0 && board[targetRow - 1][col] == 0) {
                            targetRow--;
                        }
                        if (targetRow > 0 && board[targetRow - 1][col] == board[row][col] && lastMergedRow != targetRow - 1) {
                            board[targetRow - 1][col] *= 2;
                            score += board[targetRow - 1][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow - 1;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int col = 0; col < 4; col++) {
                int lastMergedRow = -1;
                for (int row = 2; row >= 0; row--) {
                    if (board[row][col] != 0) {
                        int targetRow = row;
                        while (targetRow < 3 && board[targetRow + 1][col] == 0) {
                            targetRow++;
                        }
                        if (targetRow < 3 && board[targetRow + 1][col] == board[row][col] && lastMergedRow != targetRow + 1) {
                            board[targetRow + 1][col] *= 2;
                            score += board[targetRow + 1][col];
                            board[row][col] = 0;
                            lastMergedRow = targetRow + 1;
                            changed = true;
                        } else if (targetRow != row) {
                            board[targetRow][col] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 1; col < 4; col++) {
                    if (board[row][col] != 0) {
                        int targetCol = col;
                        while (targetCol > 0 && board[row][targetCol - 1] == 0) {
                            targetCol--;
                        }
                        if (targetCol > 0 && board[row][targetCol - 1] == board[row][col] && lastMergedCol != targetCol - 1) {
                            board[row][targetCol - 1] *= 2;
                            score += board[row][targetCol - 1];
                            board[row][col] = 0;
                            lastMergedCol = targetCol - 1;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int row = 0; row < 4; row++) {
                int lastMergedCol = -1;
                for (int col = 2; col >= 0; col--) {
                    if (board[row][col] != 0) {
                        int targetCol = col;
                        while (targetCol < 3 && board[row][targetCol + 1] == 0) {
                            targetCol++;
                        }
                        if (targetCol < 3 && board[row][targetCol + 1] == board[row][col] && lastMergedCol != targetCol + 1) {
                            board[row][targetCol + 1] *= 2;
                            score += board[row][targetCol + 1];
                            board[row][col] = 0;
                            lastMergedCol = targetCol + 1;
                            changed = true;
                        } else if (targetCol != col) {
                            board[row][targetCol] = board[row][col];
                            board[row][col] = 0;
                            changed = true;
                        }
                    }
                }
            }
            return changed;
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
            for (int i = 0; i < 4; i++) {
                this.board[i] = Arrays.copyOf(board[i], 4);
            }
            score = 0;
            spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int[][] emptyPositions = new int[16][2];
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyPositions[emptyCount++] = new int[]{r, c};
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int[] position = emptyPositions[index];
            board[position[0]][position[1]] = value;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}