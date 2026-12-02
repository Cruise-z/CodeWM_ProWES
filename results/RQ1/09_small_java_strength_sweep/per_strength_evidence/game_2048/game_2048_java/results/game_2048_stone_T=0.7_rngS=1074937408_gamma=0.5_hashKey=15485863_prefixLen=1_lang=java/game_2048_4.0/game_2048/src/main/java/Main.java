import java.util.Arrays;
import java.util.Random;

public class Main {

    public static void main(String[] args) {
        Game game = new Game();
    }

    public static class Game {
        private final int[][] board;
        private final Random rng;
        private int score;
        private boolean spawnEnabled;

        public Game() {
            board = new int[4][4];
            rng = new Random(123456789L);
            score = 0;
            spawnEnabled = true;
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
            if (hasZeroTile() || canMerge(Direction.UP) || canMerge(Direction.DOWN) || canMerge(Direction.LEFT) || canMerge(Direction.RIGHT)) {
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
                this.board[r] = Arrays.copyOf(board[r], 4);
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
            if (emptyCount > 0) {
                int[] pos = emptyPositions[rng.nextInt(emptyCount)];
                board[pos[0]][pos[1]] = (rng.nextInt(10) == 0) ? 4 : 2;
            }
        }

        private boolean hasZeroTile() {
            for (int r = 0; r < 4; r++) {
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] == 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private boolean canMerge(Direction dir) {
            switch (dir) {
                case UP:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 0; r < 3; r++) {
                            if (board[r][c] != 0 && (board[r + 1][c] == 0 || board[r + 1][c] == board[r][c])) {
                                return true;
                            }
                        }
                    }
                    break;
                case DOWN:
                    for (int c = 0; c < 4; c++) {
                        for (int r = 3; r > 0; r--) {
                            if (board[r][c] != 0 && (board[r - 1][c] == 0 || board[r - 1][c] == board[r][c])) {
                                return true;
                            }
                        }
                    }
                    break;
                case LEFT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 0; c < 3; c++) {
                            if (board[r][c] != 0 && (board[r][c + 1] == 0 || board[r][c + 1] == board[r][c])) {
                                return true;
                            }
                        }
                    }
                    break;
                case RIGHT:
                    for (int r = 0; r < 4; r++) {
                        for (int c = 3; c > 0; c--) {
                            if (board[r][c] != 0 && (board[r][c - 1] == 0 || board[r][c - 1] == board[r][c])) {
                                return true;
                            }
                        }
                    }
                    break;
            }
            return false;
        }

        private boolean moveUp() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = -1;
                for (int r = 0; r < 4; r++) {
                    if (board[r][c] != 0) {
                        int targetRow = r;
                        while (targetRow > 0 && board[targetRow - 1][c] == 0) {
                            board[targetRow - 1][c] = board[targetRow][c];
                            board[targetRow][c] = 0;
                            changed = true;
                            targetRow--;
                        }
                        if (targetRow > 0 && targetRow - 1 != lastMergedPos && board[targetRow - 1][c] == board[targetRow][c]) {
                            board[targetRow - 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow - 1][c];
                            changed = true;
                            lastMergedPos = targetRow - 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveDown() {
            boolean changed = false;
            for (int c = 0; c < 4; c++) {
                int lastMergedPos = -1;
                for (int r = 3; r >= 0; r--) {
                    if (board[r][c] != 0) {
                        int targetRow = r;
                        while (targetRow < 3 && board[targetRow + 1][c] == 0) {
                            board[targetRow + 1][c] = board[targetRow][c];
                            board[targetRow][c] = 0;
                            changed = true;
                            targetRow++;
                        }
                        if (targetRow < 3 && targetRow + 1 != lastMergedPos && board[targetRow + 1][c] == board[targetRow][c]) {
                            board[targetRow + 1][c] *= 2;
                            board[targetRow][c] = 0;
                            score += board[targetRow + 1][c];
                            changed = true;
                            lastMergedPos = targetRow + 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveLeft() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = -1;
                for (int c = 0; c < 4; c++) {
                    if (board[r][c] != 0) {
                        int targetCol = c;
                        while (targetCol > 0 && board[r][targetCol - 1] == 0) {
                            board[r][targetCol - 1] = board[r][targetCol];
                            board[r][targetCol] = 0;
                            changed = true;
                            targetCol--;
                        }
                        if (targetCol > 0 && targetCol - 1 != lastMergedPos && board[r][targetCol - 1] == board[r][targetCol]) {
                            board[r][targetCol - 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol - 1];
                            changed = true;
                            lastMergedPos = targetCol - 1;
                        }
                    }
                }
            }
            return changed;
        }

        private boolean moveRight() {
            boolean changed = false;
            for (int r = 0; r < 4; r++) {
                int lastMergedPos = -1;
                for (int c = 3; c >= 0; c--) {
                    if (board[r][c] != 0) {
                        int targetCol = c;
                        while (targetCol < 3 && board[r][targetCol + 1] == 0) {
                            board[r][targetCol + 1] = board[r][targetCol];
                            board[r][targetCol] = 0;
                            changed = true;
                            targetCol++;
                        }
                        if (targetCol < 3 && targetCol + 1 != lastMergedPos && board[r][targetCol + 1] == board[r][targetCol]) {
                            board[r][targetCol + 1] *= 2;
                            board[r][targetCol] = 0;
                            score += board[r][targetCol + 1];
                            changed = true;
                            lastMergedPos = targetCol + 1;
                        }
                    }
                }
            }
            return changed;
        }
    }

    public static enum Direction {
        UP,
        DOWN,
        LEFT,
        RIGHT
    }
}