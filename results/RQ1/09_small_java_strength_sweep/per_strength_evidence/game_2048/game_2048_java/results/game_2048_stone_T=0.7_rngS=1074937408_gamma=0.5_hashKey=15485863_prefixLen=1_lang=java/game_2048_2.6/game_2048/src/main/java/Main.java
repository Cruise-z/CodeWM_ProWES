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
            Arrays.stream(board).forEach(row -> Arrays.fill(row, 0));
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
                int lastMergedRow = -1;
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, Direction.UP, lastMergedRow);
                        if (targetRow != r) {
                            changed = true;
                        }
                        if (targetRow == lastMergedRow) {
                            board[targetRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            lastMergedRow = -1;
                        } else {
                            if (targetRow != r) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedRow = -1;
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = findTargetRow(r, c, Direction.DOWN, lastMergedRow);
                        if (targetRow != r) {
                            changed = true;
                        }
                        if (targetRow == lastMergedRow) {
                            board[targetRow][c] *= 2;
                            board[r][c] = 0;
                            score += board[targetRow][c];
                            lastMergedRow = -1;
                        } else {
                            if (targetRow != r) {
                                board[targetRow][c] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedRow = targetRow;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetCol(r, c, Direction.LEFT, lastMergedCol);
                        if (targetCol != c) {
                            changed = true;
                        }
                        if (targetCol == lastMergedCol) {
                            board[r][targetCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            lastMergedCol = -1;
                        } else {
                            if (targetCol != c) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedCol = -1;
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = findTargetCol(r, c, Direction.RIGHT, lastMergedCol);
                        if (targetCol != c) {
                            changed = true;
                        }
                        if (targetCol == lastMergedCol) {
                            board[r][targetCol] *= 2;
                            board[r][c] = 0;
                            score += board[r][targetCol];
                            lastMergedCol = -1;
                        } else {
                            if (targetCol != c) {
                                board[r][targetCol] = board[r][c];
                                board[r][c] = 0;
                            }
                            lastMergedCol = targetCol;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean canMoveUp() {
            for (int c = 0; c < 4; c++) {
                for (int r = 1; r < 4; r++) {
                    if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveDown() {
            for (int c = 0; c < 4; c++) {
                for (int r = 2; r >= 0; r--) {
                    if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveLeft() {
            for (int r = 0; r < 4; r++) {
                for (int c = 1; c < 4; c++) {
                    if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMoveRight() {
            for (int r = 0; r < 4; r++) {
                for (int c = 2; c >= 0; c--) {
                    if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                        return true;
                    }
                }
            }
            return false;
        }

        private int findTargetRow(int r, int c, Direction dir, int lastMergedRow) {
            int targetRow = r;
            switch (dir) {
                case UP:
                    while (targetRow > 0 && (board[targetRow - 1][c] == 0 || board[targetRow - 1][c] == board[targetRow][c])) {
                        targetRow--;
                    }
                    if (targetRow < r && board[targetRow][c] == board[r][c]) {
                        if (targetRow == lastMergedRow) {
                            targetRow++;
                        }
                    }
                    break;
                case DOWN:
                    while (targetRow < 3 && (board[targetRow + 1][c] == 0 || board[targetRow + 1][c] == board[targetRow][c])) {
                        targetRow++;
                    }
                    if (targetRow > r && board[targetRow][c] == board[r][c]) {
                        if (targetRow == lastMergedRow) {
                            targetRow--;
                        }
                    }
                    break;
            }
            return targetRow;
        }

        private int findTargetCol(int r, int c, Direction dir, int lastMergedCol) {
            int targetCol = c;
            switch (dir) {
                case LEFT:
                    while (targetCol > 0 && (board[r][targetCol - 1] == 0 || board[r][targetCol - 1] == board[r][targetCol])) {
                        targetCol--;
                    }
                    if (targetCol < c && board[r][targetCol] == board[r][c]) {
                        if (targetCol == lastMergedCol) {
                            targetCol++;
                        }
                    }
                    break;
                case RIGHT:
                    while (targetCol < 3 && (board[r][targetCol + 1] == 0 || board[r][targetCol + 1] == board[r][targetCol])) {
                        targetCol++;
                    }
                    if (targetCol > c && board[r][targetCol] == board[r][c]) {
                        if (targetCol == lastMergedCol) {
                            targetCol--;
                        }
                    }
                    break;
            }
            return targetCol;
        }
    }

    public static enum Direction {
        UP, DOWN, LEFT, RIGHT
    }
}