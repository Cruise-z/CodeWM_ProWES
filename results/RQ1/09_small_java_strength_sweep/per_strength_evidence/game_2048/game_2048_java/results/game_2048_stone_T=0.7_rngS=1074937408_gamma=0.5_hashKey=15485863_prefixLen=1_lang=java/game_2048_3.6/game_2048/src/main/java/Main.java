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
            for (int r = 0; r < 4; r++) {
                copy[r] = Arrays.copyOf(board[r], 4);
            }
            return copy;
        }

        public int getScore() {
            return score;
        }

        public boolean isWon() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] >= 2048) {
                        return true;
                    }
                }
            }
            return false;
        }

        public boolean isLost() {
            if (hasZeroCell()) {
                return false;
            }
            for (Direction dir : Direction.values()) {
                if (canMove(dir)) {
                    return false;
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
            Arrays.stream(board).forEach(arr -> Arrays.fill(arr, 0));
            score = 0;
            spawnEnabled = true;
            rng.setSeed(123456789L);
            spawn();
            spawn();
        }

        public void setBoardFixture(int[][] board, boolean enablePostMoveSpawn) {
            for (int r = 0; r < 4; r++) {
                this.board[r] = Arrays.copyOf(board[r], 4);
            }
            this.score = 0;
            this.spawnEnabled = enablePostMoveSpawn;
        }

        private void spawn() {
            int value = (rng.nextInt(10) == 0) ? 4 : 2;
            int emptyCount = 0;
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        emptyCount++;
                    }
                }
            }
            if (emptyCount == 0) {
                return;
            }
            int index = rng.nextInt(emptyCount);
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0 && --index < 0) {
                        board[r][c] = value;
                        return;
                    }
                }
            }
        }

        private boolean hasZeroCell() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMove(Direction dir) {
            switch (dir) {
                case UP:
                    return canMoveUp();
                case DOWN:
                    return canMoveDown();
                case LEFT:
                    return canMoveLeft();
                case RIGHT:
                    return canMoveRight();
                default:
                    return false;
            }
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -2; // Initialize to an invalid row number
                int lastTile = 0;
                int emptyRow = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] == 0) {
                        if (emptyRow == -1) {
                            emptyRow = r;
                        }
                    } else {
                        if (emptyRow != -1) {
                            board[emptyRow][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (lastTile == board[emptyRow == -1 ? r : emptyRow] && lastMergedRow != r - 1) {
                            board[emptyRow == -1 ? r : emptyRow][c] *= 2;
                            board[emptyRow == -1 ? r : emptyRow + 1][c] = 0;
                            changed = true;
                            score += board[emptyRow == -1 ? r : emptyRow][c];
                            lastMergedRow = r;
                        } else {
                            emptyRow++;
                            lastTile = board[emptyRow - 1][c];
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = 6; // Initialize to an invalid row number
                int lastTile = 0;
                int emptyRow = -1;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] == 0) {
                        if (emptyRow == -1) {
                            emptyRow = r;
                        }
                    } else {
                        if (emptyRow != -1) {
                            board[emptyRow][c] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (lastTile == board[emptyRow == -1 ? r : emptyRow] && lastMergedRow != r + 1) {
                            board[emptyRow == -1 ? r : emptyRow][c] *= 2;
                            board[emptyRow == -1 ? r : emptyRow - 1][c] = 0;
                            changed = true;
                            score += board[emptyRow == -1 ? r : emptyRow][c];
                            lastMergedRow = r;
                        } else {
                            emptyRow--;
                            lastTile = board[emptyRow == -1 ? r : emptyRow];
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -2; // Initialize to an invalid col number
                int lastTile = 0;
                int emptyCol = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        if (emptyCol == -1) {
                            emptyCol = c;
                        }
                    } else {
                        if (emptyCol != -1) {
                            board[r][emptyCol] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (lastTile == board[r][emptyCol == -1 ? c : emptyCol] && lastMergedCol != c - 1) {
                            board[r][emptyCol == -1 ? c : emptyCol] *= 2;
                            board[r][emptyCol == -1 ? c : emptyCol + 1] = 0;
                            changed = true;
                            score += board[r][emptyCol == -1 ? c : emptyCol][r];
                            lastMergedCol = c;
                        } else {
                            emptyCol++;
                            lastTile = board[r][emptyCol - 1];
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = 6; // Initialize to an invalid col number
                int lastTile = 0;
                int emptyCol = -1;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] == 0) {
                        if (emptyCol == -1) {
                            emptyCol = c;
                        }
                    } else {
                        if (emptyCol != -1) {
                            board[r][emptyCol] = board[r][c];
                            board[r][c] = 0;
                            changed = true;
                        }
                        if (lastTile == board[r][emptyCol == -1 ? c : emptyCol] && lastMergedCol != c + 1) {
                            board[r][emptyCol == -1 ? c : emptyCol] *= 2;
                            board[r][emptyCol == -1 ? c : emptyCol - 1] = 0;
                            changed = true;
                            score += board[r][emptyCol == -1 ? c : emptyCol][r];
                            lastMergedCol = c;
                        } else {
                            emptyCol--;
                            lastTile = board[r][emptyCol == -1 ? c : emptyCol];
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 0; r < 3; r++) {
                    if (board[r][c] == 0 || board[r][c] == board[r + 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 3; r > 0; r--) {
                    if (board[r][c] == 0 || board[r][c] == board[r - 1][c]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 3; c++) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c + 1]) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 3; c > 0; c--) {
                    if (board[r][c] == 0 || board[r][c] == board[r][c - 1]) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}